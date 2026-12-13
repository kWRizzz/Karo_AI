package com.karoai.task.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import com.karoai.task.dto.CreateTaskRequest;
import com.karoai.task.dto.UpdateTaskRequest;

import java.time.LocalDateTime;

public class TaskDatesValidator
        implements ConstraintValidator<ValidTaskDates, Object> {

    @Override
    public boolean isValid(
        Object value,
        ConstraintValidatorContext context
    ) {

        LocalDateTime start = null;
        LocalDateTime deadline = null;

        if (value instanceof CreateTaskRequest request) {
            start = request.startAt();
            deadline = request.deadLine();
        }

        if (value instanceof UpdateTaskRequest request) {
            start = request.startAt();
            deadline = request.deadline();
        }

        return start == null || deadline == null
            || !deadline.isBefore(start);
    }
}