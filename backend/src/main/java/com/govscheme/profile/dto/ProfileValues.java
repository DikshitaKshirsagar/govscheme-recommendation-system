package com.govscheme.profile.dto;

/**
 * Every allowed value of the profile fields that use a fixed list.
 * See docs/profile-fields-v2.md. Each constant is a regular expression used by validation,
 * so it must be a compile-time constant.
 */
public final class ProfileValues {

    public static final String GENDER = "MALE|FEMALE|OTHER";

    /** Social category. */
    public static final String CATEGORY = "GENERAL|EWS|SEBC|SC|ST|VJNT|OBC|SBC";

    public static final String MARITAL_STATUS = "SINGLE|MARRIED|WIDOWED|DIVORCED_OR_SEPARATED";

    public static final String RESIDENCE_AREA = "RURAL|URBAN";

    public static final String RATION_CARD_TYPE = "ANTYODAYA|BPL|APL|NONE";

    public static final String YES_NO = "YES|NO";

    public static final String EDUCATION_LEVEL =
            "CLASS_1_TO_7|CLASS_8|CLASS_9_TO_10|CLASS_11_TO_12|DIPLOMA_ITI|GRADUATE|POST_GRADUATE|DOCTORATE";

    public static final String OCCUPATION =
            "FARMER|FARM_LABOURER|UNORGANISED_WORKER|ARTISAN|STREET_VENDOR|FISHERMAN"
                    + "|SELF_EMPLOYED|SALARIED|HOMEMAKER|UNEMPLOYED|RETIRED|OTHER";

    /** Oldest date of birth accepted: nobody is older than this many years. */
    public static final int MAX_AGE_YEARS = 120;

    private ProfileValues() {
    }
}