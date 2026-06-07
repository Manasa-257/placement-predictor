package com.placement.predictor.service;

import com.placement.predictor.dto.StudentRequest;
import com.placement.predictor.model.Skill;
import com.placement.predictor.model.Student;
import com.placement.predictor.repository.SkillRepository;
import com.placement.predictor.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Transactional
    public String saveStudentData(StudentRequest request) {
        // Delete existing records first
        Optional<Student> existing = studentRepository.findByEmail(request.getEmail());
        existing.ifPresent(s -> studentRepository.delete(s));
        skillRepository.deleteByEmail(request.getEmail());

        // Save fresh student record
        Student student = new Student();
        student.setEmail(request.getEmail());
        student.setCgpa(request.getCgpa());
        student.setInternships(request.getInternships());
        student.setProjects(request.getProjects());
        student.setBacklogs(request.getBacklogs());
        studentRepository.save(student);

        // Save fresh skills
        if (request.getSkills() != null) {
            for (String skillName : request.getSkills()) {
                Skill skill = new Skill();
                skill.setEmail(request.getEmail());
                skill.setSkillName(skillName.trim());
                skill.setProficiency("Intermediate");
                skillRepository.save(skill);
            }
        }
        return "Student data updated successfully!";
    }

    public Object getStudentData(String email) {
        return studentRepository.findByEmail(email);
    }
}