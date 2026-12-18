package com.govscheme.eligibility.dto;

/** The outcome of checking one eligibility rule against a user's profile. */
public enum RuleResult {

    /** The profile satisfies the rule. */
    MATCH,

    /** The profile has a value for the field, but it does not satisfy the rule. */
    NO_MATCH,

    /** The profile has no value for the field, so the rule cannot be decided. */
    MISSING_DATA
}