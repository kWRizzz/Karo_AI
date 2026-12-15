package com.karoai.task.service;

import com.karoai.task.dto.TimerResponse;
import com.karoai.task.entity.Task;
import com.karoai.task.entity.TaskTimeEntry;
import com.karoai.task.repository.TaskRepository;
import com.karoai.task.repository.TaskTimeEntryRepository;
import com.karoai.user.entity.User;
import com.karoai.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class TaskTimeTrackingService {
    private final TaskTimeEntryRepository timeEntryRepository;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    // public TaskTimeTrackingService(
    //     TaskTimeEntryRepository taskTimeEntryRepository,
    //     UserRepository userRepository,
    //     TaskRepository taskRepository
    // ){
    //     this.taskRepository=taskRepository;
    //     this.taskTimeEntryRepository=taskTimeEntryRepository;
    //     this.userRepository=userRepository;
    // }

    public TimerResponse start(
        Long userId,
        Long taskId
    ){
        Task task= taskRepository.findByIdAndUser_Id(taskId, userId)
            .orElseThrow(()->new IllegalArgumentException("No task Found"));
        
        if(timeEntryRepository.existsByTask_IdAndUser_IdAndEndedAtIsNull(userId, taskId)){
            throw new IllegalArgumentException("Timer is Already Running ");
        }
        User user= userRepository.findById(taskId)
            .orElseThrow(()->new IllegalArgumentException("User Not Found"));

        TaskTimeEntry entry=TaskTimeEntry.builder()
            .task(task)
            .user(user)
            .startedAt(null)
            .build();
        return toResponse(timeEntryRepository.save(entry));
    }

    public TimerResponse stop(
        Long userId,
        Long taskId
        ){
        Task task= taskRepository.findByIdAndUser_Id(taskId, userId)
            .orElseThrow(()->new IllegalArgumentException("no task found"));
        
        TaskTimeEntry entry= timeEntryRepository
            .findFirstByTask_IdAndUser_IdAndEndedAtIsNull(taskId, userId)
            .orElseThrow(()->new IllegalArgumentException("no active time nigga"));
        
        LocalDateTime now= LocalDateTime.now();
        entry.setEndedAt(now);

        long seconds= Duration.between(entry.getStartedAt(),now).getSeconds();
        int minutes= (int) Math.max(1,(seconds+59)/60);

        entry.setDurationMinutes(minutes);
        task.setActualMinutes(
            (task.getActualMinutes()==null ? 0 : task.getActualMinutes())
                + minutes
        );
        taskRepository.save(task);
        return toResponse(timeEntryRepository.save(entry));
    }

    @Transactional(readOnly = true)
    public List<TimerResponse> getEntries(
        Long userId,
        Long taskId
    ){
        taskRepository.findByIdAndUser_Id(taskId, userId)
            .orElseThrow(()-> new IllegalArgumentException("Task not fgound"));
        return timeEntryRepository
            .findAllByTask_IdAndUser_IdOrderByStartedAtDesc(taskId, userId)
            .stream()
            .map(this::toResponse)
            .toList();
    }

    private TimerResponse toResponse(
        TaskTimeEntry entry
    ){
        return new TimerResponse(
            entry.getId(),
            entry.getTask().getId(),
            entry.getStartedAt(),
            entry.getEndedAt(),
            entry.getDurationMinutes(),
            entry.getEndedAt() == null
        );
    }
}
