package com.fsd33.tracker.repository;

import com.fsd33.tracker.model.Project;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProjectRepository extends MongoRepository<Project, String> {
}