package com.production_backend_starter.annotation;


import com.production_backend_starter.annotation.validator.FileTypeValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = FileTypeValidator.class)
public @interface FieldTypeFile {

    String message() default "This file is not contain type file or large file size.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    String extension() default "*";

    long size() default -1L;

    boolean notEmpty() default false;
}
