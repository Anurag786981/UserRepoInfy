package org.example.dto.Annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.dto.dtos.UserType;

import java.util.Arrays;
import java.util.List;

public class UserTypeAnno implements ConstraintValidator<MyAnnotation,String> {
    @Override
    public boolean isValid(String userType, ConstraintValidatorContext constraintValidatorContext) {

       /* List<String> users = List.of("Permanent", "Temporary");

        return users.contains(userType);*/

        //Trough Enum we have used two Methods of Enum
        //Values,name.

        if (userType ==null) return false;

        return Arrays.stream(UserType.values())
                .anyMatch(type->type.name()
                        .equalsIgnoreCase(userType));
    }
}
