package com.fsd33.assignment.repository;
import java.time.LocalDate; import java.util.List; import org.springframework.data.mongodb.repository.MongoRepository; import com.fsd33.assignment.model.Assignment;
public interface AssignmentRepository extends MongoRepository<Assignment,String>{
 List<Assignment> findByDeveloperId(String developerId);
 List<Assignment> findByDeveloperIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(String developerId,LocalDate proposedEnd,LocalDate proposedStart);
}
