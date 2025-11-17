package com.example.taskapplication.repository;

import com.example.taskapplication.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Taskrepository extends JpaRepository<Task,Long> {
}
