package com.fundspark.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fundspark.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {}
