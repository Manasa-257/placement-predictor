package com.placement.predictor.repository;

import com.placement.predictor.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findBySkillNameIgnoreCase(String skillName);
}