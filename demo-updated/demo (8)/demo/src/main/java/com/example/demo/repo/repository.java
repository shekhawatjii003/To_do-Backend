package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.list;

public interface repository extends JpaRepository<list, Integer> {

    @Query(value = "SELECT * FROM list WHERE completed = true", nativeQuery = true)
    List<list> findCompleted();

    @Query(value = "SELECT * FROM list WHERE completed = false", nativeQuery = true)
    List<list> findPending();

    @Query(value = "SELECT * FROM list WHERE date = CURDATE()", nativeQuery = true)
    List<list> getTodayTasks();
}