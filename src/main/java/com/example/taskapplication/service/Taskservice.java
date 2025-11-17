package com.example.taskapplication.service;

import com.example.taskapplication.model.Task;
import com.example.taskapplication.repository.Taskrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Taskservice {

    @Autowired
    private Taskrepository repo;

    public List<Task> getAllTasks(){
        return repo.findAll();
    }

    public Task saveTask(Task t)
    {
        return repo.save(t);
    }

    public void deleteTask(Long id)
    {
        repo.deleteById(id);

    }


}
