package com.production_backend_starter.annotation.validator;

import com.production_backend_starter.annotation.PhoneNumberValid;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumberValidator implements ConstraintValidator<PhoneNumberValid, String> {

    private Boolean isNull;

    private static final String PHONE_REGEX = "^\\+998\\d{9}$";

    @Override
    public boolean isValid(String phone, ConstraintValidatorContext context) {
        return isNull ? phone == null || phone.matches(PHONE_REGEX)
                : phone != null && phone.matches(PHONE_REGEX);
    }

    @Override
    public void initialize(PhoneNumberValid constraintAnnotation) {
        this.isNull = constraintAnnotation.isNull();
    }
}
