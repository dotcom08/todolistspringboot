package com.example.app.services;

import com.example.app.dtos.TaskDto;
import com.example.app.dtos.TaskRequest;
import com.example.app.entity.Task;

import java.util.List;
import java.util.Optional;

public interface ITask {

    List<TaskDto> getAllTasks();
    Optional<Task> getTask(Long taskID);
    TaskDto addTask(TaskRequest task);
    TaskDto updateTaskStatus(Long taskID);
    void deleteTask(Long taskID);
}
