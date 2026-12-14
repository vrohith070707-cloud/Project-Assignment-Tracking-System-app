package com.fsd33.assignment.repository;
import org.springframework.data.mongodb.repository.MongoRepository; import com.fsd33.assignment.model.Project;
public interface ProjectRepository extends MongoRepository<Project,String>{}
