package com.portfolio.portfolio_backend.repository;

import com.portfolio.portfolio_backend.model.Projects;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Projects, Long>
{

}

