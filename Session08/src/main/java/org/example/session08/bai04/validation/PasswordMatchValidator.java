package org.example.session08.bai04.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.session08.bai04.dto.RegisterDto;

public class PasswordMatchesValidator
        implements ConstraintValidator<PasswordMatches, RegisterDto> {

    @Override
    public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {

        if (dto == null) {
            return true;
        }

        String password = dto.getPassword();
        String confirm = dto.getConfirmPassword();

        if (password == null || confirm == null) {
            return false;
        }

        return password.equals(confirm);
    }
}