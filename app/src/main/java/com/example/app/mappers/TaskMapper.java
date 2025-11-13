package com.example.app.mappers;

import com.example.app.dtos.TaskDto;
import com.example.app.entity.Task;

public class TaskMapper {

    public static TaskDto taskToTaskDto(Task task){
        return new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getStatus());
    }


}
