package com.karoai.task.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TaskDatesValidator.Class)
public @interface ValidTaskDates {

    String message() default "Deadline cannot be before start date";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}