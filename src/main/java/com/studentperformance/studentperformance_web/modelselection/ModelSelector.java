package com.studentperformance.studentperformance_web.modelselection;

import weka.classifiers.Classifier;
import weka.classifiers.Evaluation;

import weka.classifiers.trees.J48;
import weka.classifiers.trees.RandomForest;
import weka.classifiers.bayes.NaiveBayes;

import weka.core.Instances;

import java.util.Random;

public class ModelSelector {

    public static Classifier selectBestModel(Instances data) throws Exception {

        Classifier[] models = {
                new J48(),
                new RandomForest(),
                new NaiveBayes()
        };

        String[] names = {
                "J48 Decision Tree",
                "Random Forest",
                "Naive Bayes"
        };

        double bestAccuracy = 0;
        Classifier bestModel = null;
        String bestName = "";

        System.out.println("\nModel Comparison");
        System.out.println("----------------");

        for (int i = 0; i < models.length; i++) {

            Classifier model = models[i];

            Evaluation eval = new Evaluation(data);

            int folds = Math.min(10, data.numInstances());

            eval.crossValidateModel(model, data, folds, new Random(1));

            double accuracy = eval.pctCorrect();

            System.out.println(names[i] + " Accuracy: " +
                    String.format("%.2f", accuracy) + "%");

            if (accuracy > bestAccuracy) {

                bestAccuracy = accuracy;
                bestModel = model;
                bestName = names[i];

            }
        }

        if (bestModel != null) {
            bestModel.buildClassifier(data);
            System.out.println("\nBest Model Selected: " + bestName);
        } else {
            System.out.println("\nNo suitable model found.");
        }

        return bestModel;
    }
}