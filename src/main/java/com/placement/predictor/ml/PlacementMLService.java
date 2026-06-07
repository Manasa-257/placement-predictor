package com.placement.predictor.ml;

import com.placement.predictor.dto.PredictionResult;
import com.placement.predictor.model.Student;
import com.placement.predictor.repository.SkillRepository;
import com.placement.predictor.repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import weka.classifiers.Classifier;
import weka.core.*;
import weka.core.SerializationHelper;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class PlacementMLService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SkillRepository skillRepository;

    private Classifier model;
    private Instances datasetStructure;

    @PostConstruct
    public void loadModel() {
        try {
            model = (Classifier) SerializationHelper.read("placement_model.model");

            // Build dataset structure
            ArrayList<Attribute> attributes = new ArrayList<>();
            attributes.add(new Attribute("cgpa"));
            attributes.add(new Attribute("internships"));
            attributes.add(new Attribute("projects"));
            attributes.add(new Attribute("backlogs"));
            attributes.add(new Attribute("skills_count"));

            ArrayList<String> classValues = new ArrayList<>();
            classValues.add("yes");
            classValues.add("no");
            attributes.add(new Attribute("placed", classValues));

            datasetStructure = new Instances("placement", attributes, 0);
            datasetStructure.setClassIndex(datasetStructure.numAttributes() - 1);

            System.out.println("ML Model loaded successfully!");
        } catch (Exception e) {
            System.out.println("Model not found — please train first!");
        }
    }

    public PredictionResult predict(String email) {
        try {
            // Get student data
            Optional<Student> studentOpt = studentRepository.findByEmail(email);
            if (studentOpt.isEmpty()) {
                return new PredictionResult("ERROR", 0, "Student not found!");
            }

            Student student = studentOpt.get();
            int skillsCount = skillRepository.findByEmail(email).size();

            // Build Weka instance
            Instance instance = new DenseInstance(6);
            instance.setDataset(datasetStructure);
            instance.setValue(0, student.getCgpa());
            instance.setValue(1, student.getInternships());
            instance.setValue(2, student.getProjects());
            instance.setValue(3, student.getBacklogs());
            instance.setValue(4, skillsCount);

            // Predict
            double predicted = model.classifyInstance(instance);
            double[] probabilities = model.distributionForInstance(instance);
            double chance = probabilities[0] * 100;

            String status = (predicted == 0.0) ? "PLACED" : "NOT PLACED";
            String message = (predicted == 0.0)
                ? "Congratulations! High chance of placement!"
                : "Keep improving your skills!";

            return new PredictionResult(status, chance, message);

        } catch (Exception e) {
            return new PredictionResult("ERROR", 0, "Prediction failed: " + e.getMessage());
        }
    }
}