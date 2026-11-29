package com.example.task_tracker.controller;

import com.example.task_tracker.entity.Task;
import com.example.task_tracker.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository){
        this.taskRepository= taskRepository;
    }
    @GetMapping
    public List<Task> getTask(Principal principal , @RequestParam(required = false) String priority){
         String username = principal.getName();

         if (priority == null){
             return taskRepository.findByUsername(username);
         }
        return taskRepository.findByUsernameAndPriority(username,priority);
    }
    @PostMapping
    public Task create(@Valid @RequestBody Task task , Principal principal){
        task.setUsername(principal.getName());
        return taskRepository.save(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask , Principal principal){
       Task task= taskRepository.findById(id).orElseThrow();

       if (!task.getUsername().equals(principal.getName())){
           throw new RuntimeException("This is not your task");
       }
       task.setTitle(updatedTask.getTitle());
       task.setCompleted(updatedTask.isCompleted());
       task.setDueDate(updatedTask.getDueDate());
       task.setPriority(updatedTask.getPriority());
       return taskRepository.save(task);
    }
    @DeleteMapping("/{id}")
    public void  delete(@PathVariable Long id, Principal principal){
   Task task = taskRepository.findById(id).orElseThrow();
        if (!task.getUsername().equals(principal.getName())) {
            throw new RuntimeException(" This is not your task.");
        }
            taskRepository.deleteById(id);
        }
    }

