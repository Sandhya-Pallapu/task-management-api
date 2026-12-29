package com.taskmangement.Project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmangement.Project.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByUsersId(Long userId);

    Optional<Task> findByIdAndUsersId(Long id, Long userId);
}