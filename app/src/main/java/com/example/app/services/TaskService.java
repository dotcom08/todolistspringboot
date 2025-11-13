package com.example.app.services;


import com.example.app.dtos.TaskDto;
import com.example.app.dtos.TaskRequest;
import com.example.app.entity.Task;
import com.example.app.entity.TaskStatus;
import com.example.app.exceptions.ResourceNotFoundException;
import com.example.app.mappers.TaskMapper;
import com.example.app.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService implements ITask{

    private final TaskRepository taskRepository;

    @Override
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll().stream().map(TaskMapper::taskToTaskDto).toList();
    }

    @Override
    public Optional<Task> getTask(Long taskID) {
        var task = taskRepository.findById(taskID);
        if(task.isEmpty()){
            throw new ResourceNotFoundException("Task not found with ID:" + taskID);
        }
        return task;
    }

    @Override
    public TaskDto addTask(TaskRequest task) {

        if (task.title() == null || task.description() == null || task.title().trim().isEmpty()) {
            throw new IllegalArgumentException("Task title and description cannot be empty");
        }
        var newTask = new Task();
        newTask.setTitle(task.title());
        newTask.setDescription(task.description());
        newTask.setStatus(TaskStatus.ON_GOING);

        Task savedTask = taskRepository.save(newTask);
        return TaskMapper.taskToTaskDto(savedTask);
    }

    @Override
    public TaskDto updateTaskStatus(Long taskID) {
        Task task = taskRepository.findById(taskID)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with ID:" + taskID
                ));
        task.setStatus(TaskStatus.DONE);
        Task savecTask = taskRepository.save(task);
        return TaskMapper.taskToTaskDto(savecTask);

    }

    @Override
    public void deleteTask(Long taskID) {
        taskRepository.deleteById(taskID);
    }
}
