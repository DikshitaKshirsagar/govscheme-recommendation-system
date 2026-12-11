const accountsStorageKey = 'govscheme.demoAccounts'
const sessionStorageKey = 'govscheme.demoSession'
const passwordIterations = 120_000

interface DemoAccount {
  name: string
  email: string
  salt: string
  passwordHash: string
}

export interface DemoSession {
  name: string
  email: string
}

function isDemoAccount(value: unknown): value is DemoAccount {
  if (typeof value !== 'object' || value === null) return false
  const account = value as Record<string, unknown>
  return typeof account.name === 'string'
    && typeof account.email === 'string'
    && typeof account.salt === 'string'
    && typeof account.passwordHash === 'string'
}

function isDemoSession(value: unknown): value is DemoSession {
  if (typeof value !== 'object' || value === null) return false
  const session = value as Record<string, unknown>
  return typeof session.name === 'string' && typeof session.email === 'string'
}

function loadAccounts(): DemoAccount[] {
  const storedAccounts = localStorage.getItem(accountsStorageKey)
  if (storedAccounts === null) return []

  let parsedAccounts: unknown
  try {
    parsedAccounts = JSON.parse(storedAccounts)
  } catch {
    throw new Error('Saved demo accounts could not be read. Clear this site’s storage and try again.')
  }

  if (!Array.isArray(parsedAccounts) || !parsedAccounts.every(isDemoAccount)) {
    throw new Error('Saved demo accounts have an invalid format. Clear this site’s storage and try again.')
  }

  return parsedAccounts
}

export function readDemoSession(): DemoSession | null {
  const storedSession = localStorage.getItem(sessionStorageKey)
  if (storedSession === null) return null

  let parsedSession: unknown
  try {
    parsedSession = JSON.parse(storedSession)
  } catch {
    throw new Error('Your saved demo session could not be read. Clear this site’s storage and try again.')
  }

  if (!isDemoSession(parsedSession)) {
    throw new Error('Your saved demo session has an invalid format. Clear this site’s storage and try again.')
  }

  return parsedSession
}

function saveSession(account: DemoAccount): void {
  localStorage.setItem(sessionStorageKey, JSON.stringify({ name: account.name, email: account.email }))
}

function toHex(bytes: Uint8Array): string {
  return Array.from(bytes, (byte) => byte.toString(16).padStart(2, '0')).join('')
}

async function hashPassword(password: string, salt: Uint8Array<ArrayBuffer>): Promise<string> {
  const key = await crypto.subtle.importKey(
    'raw',
    new TextEncoder().encode(password),
    'PBKDF2',
    false,
    ['deriveBits'],
  )
  const hash = await crypto.subtle.deriveBits(
    { name: 'PBKDF2', hash: 'SHA-256', salt, iterations: passwordIterations },
    key,
    256,
  )
  return toHex(new Uint8Array(hash))
}

function fromHex(value: string): Uint8Array<ArrayBuffer> {
  const bytes = new Uint8Array<ArrayBuffer>(new ArrayBuffer(value.length / 2))
  for (let index = 0; index < bytes.length; index += 1) {
    bytes[index] = Number.parseInt(value.slice(index * 2, index * 2 + 2), 16)
  }
  return bytes
}

export async function registerDemoAccount(name: string, email: string, password: string): Promise<DemoAccount> {
  const accounts = loadAccounts()
  const normalizedEmail = email.trim().toLowerCase()
  if (accounts.some((account) => account.email === normalizedEmail)) {
    throw new Error('An account with this email already exists. Sign in instead.')
  }

  const salt = crypto.getRandomValues(new Uint8Array(16))
  const account = {
    name: name.trim(),
    email: normalizedEmail,
    salt: toHex(salt),
    passwordHash: await hashPassword(password, salt),
  }
  localStorage.setItem(accountsStorageKey, JSON.stringify([...accounts, account]))
  saveSession(account)
  return account
}

export async function signInDemoAccount(email: string, password: string): Promise<DemoAccount> {
  const normalizedEmail = email.trim().toLowerCase()
  const account = loadAccounts().find((savedAccount) => savedAccount.email === normalizedEmail)
  if (!account) {
    throw new Error('No account found for this email. Create an account first.')
  }

  const actualHash = await hashPassword(password, fromHex(account.salt))
  if (actualHash !== account.passwordHash) {
    throw new Error('Incorrect password. Please try again.')
  }

  saveSession(account)
  return account
}

export function signOutDemoAccount(): void {
  localStorage.removeItem(sessionStorageKey)
}
