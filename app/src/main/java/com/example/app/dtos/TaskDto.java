package com.example.app.dtos;


import com.example.app.entity.TaskStatus;



public record TaskDto (Long id, String title,String description, TaskStatus status) {
}
