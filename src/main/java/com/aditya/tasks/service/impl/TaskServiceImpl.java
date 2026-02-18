package com.aditya.tasks.service.impl;

import com.aditya.tasks.domain.entities.Task;
import com.aditya.tasks.domain.entities.TaskList;
import com.aditya.tasks.domain.entities.TaskPriority;
import com.aditya.tasks.domain.entities.TaskStatus;
import com.aditya.tasks.repository.TaskListRepository;
import com.aditya.tasks.repository.TaskRepository;
import com.aditya.tasks.service.TaskService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskListRepository taskListRepository;

    @Override
    public List<Task> listTasks(UUID taskListId) {
        return taskRepository.findByTaskListId(taskListId);
    }

    @Transactional
    @Override
    public Task createTask(UUID taskListId, Task task) {
        if(task.getId()!=null){
            throw new IllegalArgumentException("Task ID is already exists!");
        }
        if(task.getTitle() == null || task.getTitle().isEmpty()){
            throw new IllegalArgumentException("Task Title is empty!");
        }
        if(task.getDueDate() == null){
            throw  new IllegalArgumentException("Task Due Date is empty!");
        }

        TaskPriority taskPriority = Optional.ofNullable(task.getPriority())
                .orElse(TaskPriority.MEDIUM);

        TaskStatus taskStatus = TaskStatus.OPEN;

        TaskList taskList = taskListRepository.findById(taskListId)
                .orElseThrow(() -> new IllegalArgumentException("Task list id not found!"));

        LocalDateTime now = LocalDateTime.now();

        Task taskToSave = new Task(
                null,
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                taskStatus,
                taskPriority,
                taskList,
                now,
                now
        );

        return taskRepository.save(taskToSave);

    }

    @Override
    public Optional<Task> getTask(UUID taskListId, UUID taskId) {
        return taskRepository.findByTaskListIdAndId(taskListId, taskId);
    }

    @Transactional
    @Override
    public Task updateTask(UUID taskListId, UUID taskId, Task task) {
        if(taskId == null){
            throw new IllegalArgumentException("Task ID is empty!");
        }
        if(!Objects.equals(task.getId(), taskId)){
            throw new IllegalArgumentException("Task ID does not match!");
        }
        if(task.getPriority() == null){
            throw new IllegalArgumentException("Task priority is empty!");
        }
        if(task.getStatus() == null){
            throw new IllegalArgumentException("Task status is empty!");
        }

        Task existingTask = taskRepository.findByTaskListIdAndId(taskListId, taskId)
                .orElseThrow(() -> new IllegalArgumentException("Task list id not found!"));

        existingTask.setTitle(task.getTitle());
        existingTask.setDescription(task.getDescription());
        existingTask.setDueDate(task.getDueDate());
        existingTask.setPriority(task.getPriority());
        existingTask.setStatus(task.getStatus());
        existingTask.setUpdated(LocalDateTime.now());

        return taskRepository.save(existingTask);
    }

    @Transactional
    @Override
    public void deleteTask(UUID taskListId, UUID taskId) {
        taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
    }
}
