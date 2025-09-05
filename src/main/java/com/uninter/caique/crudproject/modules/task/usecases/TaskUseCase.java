package com.uninter.caique.crudproject.modules.task.usecases;

import com.uninter.caique.crudproject.modules.task.entities.TaskEntity;
import com.uninter.caique.crudproject.modules.task.repository.ITaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskUseCase {

    @Autowired
    private ITaskRepository repository;

    public TaskEntity findTaskById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public TaskEntity createTask(TaskEntity task) {

        return repository.save(task);
    }

    public List<TaskEntity> getAll(){
        return repository.findAll();
    }

    public TaskEntity updateTask(TaskEntity task){
        TaskEntity existingTask = repository.findById(task.getId())
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existingTask.setName(task.getName());
        existingTask.setDelivery_date(task.getDelivery_date());
        existingTask.setOwner(task.getOwner());

        return repository.save(existingTask);
    }

    public void deleteTask(Long id) {
        TaskEntity task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        repository.delete(task);
    }

}
