package com.blumbit.market_service.validation.annotation;

import org.springframework.stereotype.Component;

import com.blumbit.market_service.validation.spec.IUniqueEmailChecker;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    private final IUniqueEmailChecker uniqueEmailChecker;
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null | value.isBlank()) {
            return true;
        }

        boolean isUnique = uniqueEmailChecker.isUniqueEmail(value);
        if(!isUnique){
            context.disableDefaultConstraintViolation();
            return false;
        }
        return true;
    }

}
