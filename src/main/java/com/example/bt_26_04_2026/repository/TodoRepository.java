package com.example.bt_26_04_2026.repository;


import com.example.bt_26_04_2026.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    // JpaRepository cung cấp sẵn: findAll, findById, save, deleteById
}