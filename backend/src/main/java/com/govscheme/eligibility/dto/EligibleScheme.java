package com.govscheme.eligibility.dto;

import java.util.List;

/**
 * An eligible scheme together with the details the AI service needs for ranking.
 * Only used inside the backend: the API returns just {@link #summary}.
 *
 * @param summary     what the user sees in the eligible schemes list
 * @param rules       the scheme's eligibility rules (empty if it has none)
 * @param stateIds    states the scheme is limited to (empty means available everywhere)
 * @param districtIds districts the scheme is limited to (empty means the whole state)
 */
public record EligibleScheme(EligibleSchemeResponse summary,
                             List<Rule> rules,
                             List<Long> stateIds,
                             List<Long> districtIds) {

    /** One eligibility rule. Rules with the same logicalGroup are AND, different groups are OR. */
    public record Rule(String field, String operator, String value, int logicalGroup) {
    }

    /** A scheme without rules or locations. */
    public static EligibleScheme withoutDetails(EligibleSchemeResponse summary) {
        return new EligibleScheme(summary, List.of(), List.of(), List.of());
    }
}