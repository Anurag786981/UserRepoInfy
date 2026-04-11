package org.example.dto.Annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UserTypeAnno.class)
public @interface MyAnnotation {

    String message() default"invalid Usertype";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
