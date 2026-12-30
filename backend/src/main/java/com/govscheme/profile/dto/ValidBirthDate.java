package com.govscheme.profile.dto;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** The date of birth must be a real one: today or earlier (Indian time), and not more than 120 years ago. */
@Documented
@Constraint(validatedBy = BirthDateValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE,
        ElementType.CONSTRUCTOR, ElementType.PARAMETER, ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBirthDate {

    String message() default "must be a real date of birth: not in the future and not more than 120 years ago";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}