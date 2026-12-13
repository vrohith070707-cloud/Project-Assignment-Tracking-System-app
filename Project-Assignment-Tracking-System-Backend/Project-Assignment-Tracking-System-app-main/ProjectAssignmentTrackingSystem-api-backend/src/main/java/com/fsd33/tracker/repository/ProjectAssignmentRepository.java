package com.fsd33.tracker.repository;

import com.fsd33.tracker.enums.AssignmentStatus;
import com.fsd33.tracker.model.ProjectAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ProjectAssignmentRepository extends JpaRepository<ProjectAssignment, Long> {

    @Query("""
        SELECT COUNT(a) > 0
        FROM ProjectAssignment a
        WHERE a.developer.id = :developerId
          AND a.status IN :activeStatuses
          AND a.project.startDate <= :newEndDate
          AND a.project.endDate >= :newStartDate
    """)
    boolean existsOverlappingAssignment(
        @Param("developerId") Long developerId,
        @Param("newStartDate") LocalDate newStartDate,
        @Param("newEndDate") LocalDate newEndDate,
        @Param("activeStatuses") List<AssignmentStatus> activeStatuses
    );

    List<ProjectAssignment> findByDeveloperId(Long developerId);
    List<ProjectAssignment> findByStatus(AssignmentStatus status);
}
