package com.uninter.caique.crudproject.modules.task.controllers;

import com.uninter.caique.crudproject.modules.task.entities.TaskEntity;
import com.uninter.caique.crudproject.modules.task.usecases.TaskUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskUseCase taskUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<TaskEntity> getTaskById(@PathVariable Long id) {
        TaskEntity task = taskUseCase.findTaskById(id);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(task);
    }

    @PostMapping("/")
    public ResponseEntity<TaskEntity> createTask(@RequestBody TaskEntity task) {
        TaskEntity createdTask = taskUseCase.createTask(task);
        return ResponseEntity.ok(createdTask);
    }

    @GetMapping("/all-tasks")
    public ResponseEntity<List<TaskEntity>> getAllTasks() {
        List<TaskEntity> createdTask = taskUseCase.getAll();
        return ResponseEntity.ok(createdTask);
    }

    @PutMapping("/")
    public ResponseEntity<Object> updateTask(@RequestBody TaskEntity task) {
        try {
            TaskEntity updatedTask = taskUseCase.updateTask(task);
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTask(@PathVariable Long id) {
        try {
            taskUseCase.deleteTask(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
