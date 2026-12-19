package com.karoai.task.service;

import com.karoai.task.entity.*;
import com.karoai.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
@RequiredArgsConstructor
public class RecurringTaskScheduler {

    private final TaskRepository taskRepository;

    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void generateRecurringTasks() {

        LocalDateTime now = LocalDateTime.now();

        List<Task> dueTasks =
            taskRepository.findAllByRecurrenceTypeIsNotNullAndNextOccurrenceAtLessThanEqual(
                now
            );

        for (Task previous : dueTasks) {

            if (previous.getRecurrenceEndDate() != null &&
                previous.getNextOccurrenceAt()
                    .isAfter(previous.getRecurrenceEndDate())) {
                continue;
            }

            Task next = Task.builder()
                .user(previous.getUser())
                .category(previous.getCategory())
                .title(previous.getTitle())
                .description(previous.getDescription())
                .priority(previous.getPriority())
                .status(TaskStatus.PENDING)
                .startAt(previous.getNextOccurrenceAt())
                .deadline(previous.getDeadline())
                .estimatedMinutes(previous.getEstimatedMinutes())
                .build();

            taskRepository.save(next);

            previous.setNextOccurrenceAt(
                calculateNext(previous.getNextOccurrenceAt(),
                    previous.getRecurrenceType())
            );

            taskRepository.save(previous);
        }
    }

    private LocalDateTime calculateNext(
        LocalDateTime date, RecurrenceType type
    ) {
        return switch (type) {
            case DAILY -> date.plusDays(1);
            case WEEKLY -> date.plusWeeks(1);
            case MONTHLY -> date.plusMonths(1);
        };
    }
}