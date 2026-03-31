package com.studentperformance.studentperformance_web.modelio;

import weka.classifiers.Classifier;
import weka.core.SerializationHelper;

public class ModelManager {

    public static void saveModel(Classifier model, String path) throws Exception {

        SerializationHelper.write(path, model);

        System.out.println("Model saved to: " + path);
    }

    public static Classifier loadModel(String path) throws Exception {

        return (Classifier) SerializationHelper.read(path);

    }

}