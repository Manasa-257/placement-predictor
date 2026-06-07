package com.placement.predictor.repository;

import com.placement.predictor.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByEmail(String email);

    @Modifying
    @Query("DELETE FROM Skill s WHERE s.email = :email")
    void deleteByEmail(String email);
}