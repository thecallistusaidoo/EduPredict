package com.studentperformance.studentperformance_web.predictor;

import weka.classifiers.Classifier;
import weka.core.*;

public class StudentPredictor {

    private final Classifier model;
    private final Instances structure;

    public StudentPredictor(Classifier model, Instances structure) {
        this.model = model;
        this.structure = structure;
    }

    public String predict(double attendance, double grade, double testScore) throws Exception {

        DenseInstance instance = new DenseInstance(structure.numAttributes());
        instance.setDataset(structure);

        instance.setValue(0, attendance);
        instance.setValue(1, grade);
        instance.setValue(2, testScore);

        double prediction = model.classifyInstance(instance);

        return structure.classAttribute().value((int) prediction);
    }
}