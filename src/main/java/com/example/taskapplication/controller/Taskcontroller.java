package com.example.taskapplication.controller;

import com.example.taskapplication.model.Task;
import com.example.taskapplication.service.Taskservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/tasks")
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class Taskcontroller {

    @Autowired
    private Taskservice tservice;

    @GetMapping
    public List<Task> all()
    {
        return tservice.getAllTasks();
    }


    @PostMapping
    public Task addTask(@RequestBody Task task)
    {
return tservice.saveTask(task);
    }

    @PutMapping("/update/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody Task task)
    {
        task.setId(id);
        return tservice.saveTask(task);

    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id)
    {
        tservice.deleteTask(id);
    }
}
