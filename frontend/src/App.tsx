
import { useMemo, useState, type FormEvent } from 'react'
import './App.css'
import { readDemoSession, registerDemoAccount, signInDemoAccount, signOutDemoAccount } from './demoAuth'

type Page = 'Dashboard' | 'Schemes' | 'Recommendations' | 'Applications' | 'My Profile'
type AuthMode = 'login' | 'register'

const schemes = [
  {
    name: 'PM Scholarship Scheme',
    category: 'Education',
    description: 'Financial assistance for eligible students pursuing higher education.',
    benefit: 'Scholarship assistance',
    eligibility: 'Eligible students meeting the scheme criteria',
    icon: '🎓',
  },
  {
    name: 'PM Mudra Yojana',
    category: 'Business',
    description: 'Financial support for eligible small businesses and entrepreneurs.',
    benefit: 'Business loan support',
    eligibility: 'Eligible non-corporate small businesses',
    icon: '💼',
  },
  {
    name: 'Ayushman Bharat',
    category: 'Healthcare',
    description: 'Health coverage for eligible beneficiaries under applicable guidelines.',
    benefit: 'Health coverage',
    eligibility: 'Eligible beneficiaries as per scheme rules',
    icon: '🏥',
  },
  {
    name: 'PM Awas Yojana',
    category: 'Housing',
    description: 'Housing assistance for households meeting the relevant eligibility rules.',
    benefit: 'Housing assistance',
    eligibility: 'Eligible households under scheme guidelines',
    icon: '🏠',
  },
]

const initialApplications = [
  { id: 'APP-1001', name: 'PM Scholarship Scheme', status: 'Under Review', date: '12 Oct 2026' },
  { id: 'APP-1002', name: 'PM Awas Yojana', status: 'Submitted', date: '10 Oct 2026' },
  { id: 'APP-1003', name: 'Ayushman Bharat', status: 'Approved', date: '05 Oct 2026' },
]

const navigation: { name: Page; icon: string }[] = [
  { name: 'Dashboard', icon: '▦' },
  { name: 'Schemes', icon: '▤' },
  { name: 'Recommendations', icon: '✧' },
  { name: 'Applications', icon: '▣' },
  { name: 'My Profile', icon: '◉' },
]

function App() {
  const [initialAuth] = useState(() => {
    try {
      return { session: readDemoSession(), error: '' }
    } catch (error) {
      return {
        session: null,
        error: error instanceof Error ? error.message : 'The saved demo session could not be loaded.',
      }
    }
  })
  const [page, setPage] = useState<Page>('Dashboard')
  const [search, setSearch] = useState('')
  const [category, setCategory] = useState('All')
  const [profileComplete, setProfileComplete] = useState(false)
  const [applications, setApplications] = useState(initialApplications)
  const [savedSchemes, setSavedSchemes] = useState<string[]>([])
  const [showLogin, setShowLogin] = useState(false)
  const [authMode, setAuthMode] = useState<AuthMode>('login')
  const [authNotice, setAuthNotice] = useState('')
  const [authError, setAuthError] = useState(initialAuth.error)
  const [authSubmitting, setAuthSubmitting] = useState(false)
  const [currentUser, setCurrentUser] = useState(initialAuth.session?.name ?? 'Demo User')

  const filteredSchemes = useMemo(() => {
    return schemes.filter((scheme) => {
      const matchesSearch =
        scheme.name.toLowerCase().includes(search.toLowerCase()) ||
        scheme.description.toLowerCase().includes(search.toLowerCase())
      const matchesCategory = category === 'All' || scheme.category === category
      return matchesSearch && matchesCategory
    })
  }, [search, category])

  function applyForScheme(name: string) {
    const alreadyApplied = applications.some((application) => application.name === name)
    if (alreadyApplied) {
      alert('A demo application for this scheme already exists.')
      return
    }

    setApplications((current) => [
      {
        id: `APP-${1000 + current.length + 1}`,
        name,
        status: 'Submitted',
        date: new Date().toLocaleDateString('en-IN', {
          day: '2-digit',
          month: 'short',
          year: 'numeric',
        }),
      },
      ...current,
    ])
    setPage('Applications')
  }

  function toggleSaved(name: string) {
    setSavedSchemes((current) =>
      current.includes(name)
        ? current.filter((item) => item !== name)
        : [...current, name],
    )
  }

  function renderSchemeCard(scheme: (typeof schemes)[number], match?: number) {
    return (
      <article className="scheme-card" key={scheme.name}>
        <div className="scheme-card-top">
          <div className="scheme-icon">{scheme.icon}</div>
          <button
            className={`save-button ${savedSchemes.includes(scheme.name) ? 'is-saved' : ''}`}
            onClick={() => toggleSaved(scheme.name)}
            aria-label={`Save ${scheme.name}`}
          >
            {savedSchemes.includes(scheme.name) ? '♥' : '♡'}
          </button>
        </div>
        <span className="category-label">{scheme.category}</span>
        <h3>{scheme.name}</h3>
        <p>{scheme.description}</p>
        {match !== undefined && (
          <div className="match-row">
            <span>Demo match score</span>
            <strong>{match}%</strong>
          </div>
        )}
        {match !== undefined && (
          <div className="progress-track">
            <div className="progress-fill" style={{ width: `${match}%` }} />
          </div>
        )}
        <div className="scheme-benefit">
          <span>Potential benefit</span>
          <strong>{scheme.benefit}</strong>
        </div>
        <button className="button button-primary button-full" onClick={() => applyForScheme(scheme.name)}>
          Apply / Track
          <span>→</span>
        </button>
      </article>
    )
  }

  function renderDashboard() {
    return (
      <>
        <section className="welcome-banner">
          <div>
            <span className="eyebrow light-eyebrow">YOUR BENEFITS, SIMPLIFIED</span>
            <h2>Find the support you deserve.</h2>
            <p>Discover government schemes that may fit your needs, all in one place.</p>
            <button className="button button-light" onClick={() => setPage('Recommendations')}>
              Explore recommendations <span>→</span>
            </button>
          </div>
          <div className="welcome-art" aria-hidden="true">
            <div className="art-circle">🇮🇳</div>
            <div className="art-caption">One platform.<br />More opportunities.</div>
          </div>
        </section>

        <div className="section-heading">
          <div>
            <span className="eyebrow">OVERVIEW</span>
            <h2>Your dashboard</h2>
            <p>Here is a quick view of your demo account.</p>
          </div>
          <button className="button button-outline" onClick={() => setPage('My Profile')}>
            Complete profile →
          </button>
        </div>

        <section className="stats-grid">
          <div className="stat-card">
            <div className="stat-icon green-icon">▤</div>
            <span>Available schemes</span>
            <strong>1,200+</strong>
            <small>Illustrative platform statistic</small>
          </div>
          <div className="stat-card">
            <div className="stat-icon purple-icon">✧</div>
            <span>Recommendations</span>
            <strong>{schemes.length}</strong>
            <small>Sample recommendations shown</small>
          </div>
          <div className="stat-card">
            <div className="stat-icon orange-icon">▣</div>
            <span>My applications</span>
            <strong>{applications.length}</strong>
            <small>Demo application records</small>
          </div>
          <div className="stat-card">
            <div className="stat-icon blue-icon">◉</div>
            <span>Profile status</span>
            <strong>{profileComplete ? 'Complete' : 'Pending'}</strong>
            <small>{profileComplete ? 'Demo profile saved' : 'Add your details'}</small>
          </div>
        </section>

        <div className="content-grid">
          <section className="panel">
            <div className="panel-heading">
              <div>
                <h3>Recommended for you</h3>
                <p>Explore these sample scheme cards.</p>
              </div>
              <button className="text-button" onClick={() => setPage('Recommendations')}>View all →</button>
            </div>
            <div className="mini-scheme-list">
              {schemes.slice(0, 3).map((scheme) => (
                <div className="mini-scheme" key={scheme.name}>
                  <div className="scheme-icon small-scheme-icon">{scheme.icon}</div>
                  <div className="mini-scheme-text">
                    <strong>{scheme.name}</strong>
                    <span>{scheme.category}</span>
                  </div>
                  <button className="arrow-button" onClick={() => setPage('Recommendations')}>→</button>
                </div>
              ))}
            </div>
          </section>

          <section className="panel profile-panel">
            <div className="panel-heading">
              <div>
                <h3>Profile checklist</h3>
                <p>Help the system personalize results.</p>
              </div>
              <span className="checklist-icon">✓</span>
            </div>
            <div className="profile-progress-heading">
              <strong>{profileComplete ? '100%' : '40%'}</strong>
              <span>Profile completion</span>
            </div>
            <div className="progress-track">
              <div className="progress-fill" style={{ width: profileComplete ? '100%' : '40%' }} />
            </div>
            <p className="muted-copy">
              {profileComplete
                ? 'Your demo profile is marked complete.'
                : 'Add your basic details to demonstrate the profile flow.'}
            </p>
            <button className="button button-primary button-full" onClick={() => setPage('My Profile')}>
              Update my profile →
            </button>
          </section>
        </div>
      </>
    )
  }

  function renderSchemes() {
    return (
      <>
        <div className="section-heading">
          <div>
            <span className="eyebrow">DISCOVER</span>
            <h2>Government schemes</h2>
            <p>Browse sample schemes and explore their potential benefits.</p>
          </div>
          <span className="result-count">{filteredSchemes.length} shown</span>
        </div>
        <div className="filter-bar">
          <div className="search-box">
            <span>⌕</span>
            <input
              value={search}
              onChange={(event) => setSearch(event.target.value)}
              placeholder="Search schemes..."
              aria-label="Search schemes"
            />
          </div>
          <select value={category} onChange={(event) => setCategory(event.target.value)} aria-label="Filter by category">
            {['All', 'Education', 'Business', 'Healthcare', 'Housing'].map((item) => (
              <option key={item} value={item}>{item === 'All' ? 'All categories' : item}</option>
            ))}
          </select>
        </div>
        <div className="scheme-grid">
          {filteredSchemes.map((scheme) => renderSchemeCard(scheme))}
        </div>
        {filteredSchemes.length === 0 && (
          <div className="empty-state"><h3>No schemes found</h3><p>Try another search or category.</p></div>
        )}
        <p className="demo-note">Demo notice: the schemes above are illustrative examples. Confirm current scheme details and eligibility using official government sources.</p>
      </>
    )
  }

  function renderRecommendations() {
    const scores = [94, 87, 79, 72]
    return (
      <>
        <section className="recommendation-hero">
          <div className="recommendation-symbol">✧</div>
          <div>
            <span className="eyebrow light-eyebrow">PERSONALIZED DISCOVERY</span>
            <h2>Your scheme recommendations</h2>
            <p>Explore how a recommendation interface can rank schemes using profile information.</p>
          </div>
        </section>
        <div className="section-heading recommendation-heading">
          <div>
            <h2>Potential matches</h2>
            <p>Scores below are sample UI values, not live AI results.</p>
          </div>
          <span className="result-count">4 demo matches</span>
        </div>
        <div className="scheme-grid">
          {schemes.map((scheme, index) => renderSchemeCard(scheme, scores[index]))}
        </div>
        <section className="info-strip">
          <span className="info-symbol">ⓘ</span>
          <div>
            <strong>How recommendations can work</strong>
            <p>A completed profile can be compared with scheme eligibility rules. A backend recommendation service can then return ranked results for this page.</p>
          </div>
        </section>
      </>
    )
  }

  function renderApplications() {
    return (
      <>
        <div className="section-heading">
          <div>
            <span className="eyebrow">APPLICATION TRACKER</span>
            <h2>My applications</h2>
            <p>Track the example applications associated with your demo account.</p>
          </div>
          <button className="button button-primary" onClick={() => setPage('Schemes')}>+ Explore schemes</button>
        </div>
        <section className="stats-grid application-stats">
          <div className="stat-card"><span>All applications</span><strong>{applications.length}</strong></div>
          <div className="stat-card"><span>Submitted</span><strong>{applications.filter((item) => item.status === 'Submitted').length}</strong></div>
          <div className="stat-card"><span>Under review</span><strong>{applications.filter((item) => item.status === 'Under Review').length}</strong></div>
          <div className="stat-card"><span>Approved</span><strong>{applications.filter((item) => item.status === 'Approved').length}</strong></div>
        </section>
        <section className="panel applications-panel">
          <div className="panel-heading">
            <div><h3>Application history</h3><p>Sample records for presentation purposes</p></div>
          </div>
          <div className="table-wrap">
            <table>
              <thead><tr><th>Application ID</th><th>Scheme</th><th>Applied on</th><th>Status</th></tr></thead>
              <tbody>
                {applications.map((item) => (
                  <tr key={item.id}>
                    <td className="application-id">{item.id}</td>
                    <td>{item.name}</td>
                    <td>{item.date}</td>
                    <td>
                      <span className={`status-pill ${item.status.toLowerCase().replace(' ', '-')}`}>
                        <span className="status-dot" />{item.status}
                      </span>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
          {applications.length === 0 && <div className="empty-state">No applications yet. Browse schemes to get started.</div>}
        </section>
        <p className="demo-note">These statuses are sample data. Actual application tracking requires integration with a backend or the relevant official service.</p>
      </>
    )
  }

  function renderProfile() {
    return (
      <>
        <div className="section-heading">
          <div>
            <span className="eyebrow">USER DETAILS</span>
            <h2>My profile</h2>
            <p>Enter sample information to demonstrate the profile flow.</p>
          </div>
        </div>
        <section className="panel form-panel">
          <div className="profile-form-header">
            <div className="profile-avatar">U</div>
            <div><h3>User profile</h3><p>Demo account · Not connected to a real account</p></div>
          </div>
          <form
            onSubmit={(event) => {
              event.preventDefault()
              setProfileComplete(true)
              alert('Demo profile saved successfully!')
            }}
          >
            <div className="form-grid">
              <label>Full name<input name="fullName" placeholder="Enter your name" required /></label>
              <label>Age<input name="age" type="number" min="1" max="120" placeholder="Enter age" required /></label>
              <label>State / UT<select name="state" defaultValue="" required><option value="" disabled>Select state</option><option>Maharashtra</option><option>Karnataka</option><option>Gujarat</option><option>Other</option></select></label>
              <label>Area type<select name="area" defaultValue="" required><option value="" disabled>Select area</option><option>Urban</option><option>Rural</option></select></label>
              <label>Occupation<select name="occupation" defaultValue="" required><option value="" disabled>Select occupation</option><option>Student</option><option>Employed</option><option>Self-employed</option><option>Farmer</option><option>Other</option></select></label>
              <label>Annual household income<select name="income" defaultValue="" required><option value="" disabled>Select range</option><option>Below ₹1 lakh</option><option>₹1–3 lakh</option><option>₹3–5 lakh</option><option>Above ₹5 lakh</option><option>Prefer not to say</option></select></label>
            </div>
            <div className="form-actions">
              <p>For your presentation, use fictional details only.</p>
              <button className="button button-primary" type="submit">Save demo profile →</button>
            </div>
          </form>
        </section>
      </>
    )
  }

  async function handleLogin(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    const formData = new FormData(event.currentTarget)
    setAuthError('')
    setAuthNotice('')
    setAuthSubmitting(true)
    try {
      const account = await signInDemoAccount(
        String(formData.get('email') ?? ''),
        String(formData.get('password') ?? ''),
      )
      setCurrentUser(account.name)
      setAuthNotice('')
      setShowLogin(false)
      setPage('Dashboard')
    } catch (error) {
      setAuthError(error instanceof Error ? error.message : 'Sign-in failed. Please try again.')
    } finally {
      setAuthSubmitting(false)
    }
  }

  async function handleRegistration(event: FormEvent<HTMLFormElement>) {
    event.preventDefault()
    const formData = new FormData(event.currentTarget)
    if (formData.get('password') !== formData.get('confirmPassword')) {
      setAuthError('Your passwords do not match. Please check them and try again.')
      return
    }

    setAuthError('')
    setAuthNotice('')
    setAuthSubmitting(true)
    try {
      const account = await registerDemoAccount(
        String(formData.get('fullName') ?? ''),
        String(formData.get('email') ?? ''),
        String(formData.get('password') ?? ''),
      )
      setCurrentUser(account.name)
      setAuthNotice(`Account created for ${account.email}. You’re signed in.`)
      setShowLogin(false)
      setPage('Dashboard')
    } catch (error) {
      setAuthError(error instanceof Error ? error.message : 'Registration failed. Please try again.')
    } finally {
      setAuthSubmitting(false)
    }
  }

  function changeAuthMode(mode: AuthMode) {
    setAuthMode(mode)
    setAuthError('')
    setAuthNotice('')
  }

  function openDemoLogin() {
    changeAuthMode('login')
    setShowLogin(true)
  }

  function handleSignOut() {
    try {
      signOutDemoAccount()
      setCurrentUser('Demo User')
      setAuthNotice('')
      setAuthError('')
      setShowLogin(true)
    } catch (error) {
      setAuthError(error instanceof Error ? error.message : 'Could not sign out. Please try again.')
      setShowLogin(true)
    }
  }

  function renderLogin() {
    const isRegistering = authMode === 'register'

    return (
      <main className="login-screen">
        <div className="login-illustration">
          <button className="auth-brand" type="button" onClick={() => setShowLogin(false)} aria-label="Return to GovScheme dashboard">
            <span className="brand-mark">G</span>
            <span>GovScheme<small>SMART BENEFITS PORTAL</small></span>
          </button>
          <div className="auth-illustration-content">
            <span className="eyebrow light-eyebrow">SUPPORT THAT FITS YOUR LIFE</span>
            <h1>Government support, made easier to discover.</h1>
            <p>Explore schemes, understand eligibility, and keep useful information organized in one place.</p>
            <div className="auth-benefits">
              <div><span>✓</span> Discover relevant schemes</div>
              <div><span>✓</span> Keep applications organized</div>
              <div><span>✓</span> Find your next opportunity</div>
            </div>
            <div className="login-decoration"><span>🇮🇳</span> &nbsp; Digital access for everyone</div>
          </div>
          <div className="auth-decoration-circle auth-decoration-one" />
          <div className="auth-decoration-circle auth-decoration-two" />
        </div>
        <section className="auth-panel">
          <button className="auth-back-link" type="button" onClick={() => setShowLogin(false)}>← Back to dashboard</button>
          <form
            className={`login-form panel ${isRegistering ? 'register-form' : ''}`}
            onSubmit={isRegistering ? handleRegistration : handleLogin}
          >
            <div className="auth-form-heading">
              <span className="auth-form-icon">{isRegistering ? '✦' : '↗'}</span>
              <span className="eyebrow">{isRegistering ? 'JOIN GOVSCHEME' : 'WELCOME BACK'}</span>
              <h2>{isRegistering ? 'Create your account' : 'Sign in to continue'}</h2>
              <p>{isRegistering ? 'A simpler way to discover support that may be right for you.' : 'Your benefits and applications, all in one place.'}</p>
            </div>
            {authNotice && <div className="auth-message auth-message-success" role="status">{authNotice}</div>}
            {authError && <div className="auth-message auth-message-error" role="alert">{authError}</div>}
            {isRegistering && (
              <label>
                Full name
                <input name="fullName" type="text" placeholder="Enter your full name" autoComplete="name" required />
              </label>
            )}
            <label>
              Email address
              <input name="email" type="email" placeholder="you@example.com" autoComplete="email" required />
            </label>
            <label>
              Password
              <input
                name="password"
                type="password"
                placeholder={isRegistering ? 'At least 8 characters' : 'Enter your password'}
                autoComplete={isRegistering ? 'new-password' : 'current-password'}
                minLength={isRegistering ? 8 : undefined}
                required
              />
            </label>
            {isRegistering && (
              <label>
                Confirm password
                <input
                  name="confirmPassword"
                  type="password"
                  placeholder="Re-enter your password"
                  autoComplete="new-password"
                  minLength={8}
                  required
                />
              </label>
            )}
            {!isRegistering && (
              <div className="auth-form-options">
                <span className="auth-session-hint">Saved in this browser</span>
                <span className="auth-demo-tag">DEMO ACCESS</span>
              </div>
            )}
            {isRegistering && (
              <p className="auth-terms">By creating an account, you agree to use fictional details in this demonstration.</p>
            )}
            <button className="button button-primary button-full auth-submit" type="submit" disabled={authSubmitting}>
              {authSubmitting ? 'Please wait…' : isRegistering ? 'Create demo account' : 'Sign in'}
              <span>→</span>
            </button>
            <div className="auth-switch">
              <span>{isRegistering ? 'Already have an account?' : 'New to GovScheme?'}</span>
              <button
                type="button"
                onClick={() => changeAuthMode(isRegistering ? 'login' : 'register')}
              >
                {isRegistering ? 'Sign in' : 'Create an account'}
              </button>
            </div>
            <div className="auth-demo-note">
              <span>ⓘ</span>
              Demo accounts are stored in this browser only. Do not use a real password or sensitive personal details.
            </div>
          </form>
          <p className="auth-footer">© 2026 GovScheme Recommendation System</p>
        </section>
      </main>
    )
  }

  if (showLogin) return <>{renderLogin()}</>

  return (
    <div className="app-shell">
      <aside className="sidebar">
        <button className="brand" onClick={() => setPage('Dashboard')}>
          <span className="brand-mark">G</span>
          <span className="brand-text">GovScheme<span>SMART BENEFITS PORTAL</span></span>
        </button>
        <div className="nav-label">WORKSPACE</div>
        <nav>
          {navigation.map((item) => (
            <button
              key={item.name}
              className={`nav-item ${page === item.name ? 'active' : ''}`}
              onClick={() => setPage(item.name)}
            >
              <span className="nav-icon">{item.icon}</span>
              <span>{item.name}</span>
              {page === item.name && <span className="nav-active-dot" />}
            </button>
          ))}
        </nav>
        <div className="sidebar-bottom">
          <div className="help-card">
            <div className="help-icon">✦</div>
            <strong>Need guidance?</strong>
            <p>Explore schemes to learn about possible benefits.</p>
            <button onClick={() => setPage('Schemes')}>Browse schemes →</button>
          </div>
          <div className="sidebar-user">
            <div className="user-avatar">{currentUser.charAt(0).toUpperCase()}</div>
            <div className="sidebar-user-text"><strong>{currentUser}</strong><span>Citizen account</span></div>
            <button
              className="logout-button"
              title="Sign out"
              aria-label="Sign out"
              onClick={handleSignOut}
            >↗</button>
          </div>
        </div>
      </aside>

      <main className="main-area">
        <header className="topbar">
          <div className="breadcrumb"><span>Workspace</span><span>/</span><strong>{page}</strong></div>
          <div className="topbar-right">
            <span className="demo-indicator"><span /> Demo mode</span>
            <button
              className="topbar-avatar"
              type="button"
              title="Open demo sign-in"
              aria-label="Open demo sign-in"
              onClick={openDemoLogin}
            >
              {currentUser.charAt(0).toUpperCase()}
            </button>
          </div>
        </header>

        <div className="page-content">
          {page === 'Dashboard' && renderDashboard()}
          {page === 'Schemes' && renderSchemes()}
          {page === 'Recommendations' && renderRecommendations()}
          {page === 'Applications' && renderApplications()}
          {page === 'My Profile' && renderProfile()}
          <footer className="page-footer">
            <span>© 2026 GovScheme Recommendation System</span>
            <span>Academic project prototype · Sample data</span>
          </footer>
        </div>
      </main>
    </div>
  )
}

export default App
