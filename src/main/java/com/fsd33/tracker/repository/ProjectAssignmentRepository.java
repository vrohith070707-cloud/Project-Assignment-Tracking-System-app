package com.fsd33.tracker.repository;

import com.fsd33.tracker.enums.AssignmentStatus;
import com.fsd33.tracker.model.ProjectAssignment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.LocalDate;
import java.util.List;

public interface ProjectAssignmentRepository extends MongoRepository<ProjectAssignment, String> {
    boolean existsByDeveloperIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
        String developerId, List<AssignmentStatus> statuses, LocalDate newEndDate, LocalDate newStartDate);
    List<ProjectAssignment> findByDeveloperId(String developerId);
}