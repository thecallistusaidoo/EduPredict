package com.studentperformance.studentperformance_web.trainer;

import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.Instances;
import weka.classifiers.Evaluation;

import java.util.Random;

public class ModelTrainer {

    public static Classifier train(Instances data) throws Exception {

        Classifier model = new J48();

        model.buildClassifier(data);

        int folds = Math.min(10, data.numInstances());
        Evaluation eval = new Evaluation(data);
        eval.crossValidateModel(model, data, folds, new Random(1));

        System.out.println(eval.toSummaryString());

        return model;
    }
}