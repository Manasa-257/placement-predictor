package com.placement.predictor.ml;

import weka.classifiers.trees.RandomForest;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.ConverterUtils.DataSource;

public class ModelTrainer {

    public static void main(String[] args) throws Exception {
        System.out.println("Loading training data...");

        DataSource source = new DataSource(
            "C:/Users/manas/OneDrive/Desktop/PROJECT/predictor/src/main/resources/placement_data.arff"
        );
        Instances data = source.getDataSet();

        data.setClassIndex(data.numAttributes() - 1);

        RandomForest rf = new RandomForest();
        rf.setNumIterations(100);

        System.out.println("Training model...");
        rf.buildClassifier(data);
        System.out.println("Model trained successfully!");

        SerializationHelper.write(
            "C:/Users/manas/OneDrive/Desktop/PROJECT/predictor/placement_model.model",
            rf
        );
        System.out.println("Model saved successfully!");
    }
}