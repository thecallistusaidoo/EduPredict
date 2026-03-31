package com.studentperformance.studentperformance_web.export;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Map;

public class PredictionExporter {

    // Export prediction results to CSV
    @SuppressWarnings("ConvertToTryWithResources")
    public static void export(Map<String, String> predictions, String path) throws Exception {

        BufferedWriter writer = new BufferedWriter(new FileWriter(path));

        // CSV header
        writer.write("studentId,prediction");
        writer.newLine();

        // Write each prediction
        for (Map.Entry<String, String> entry : predictions.entrySet()) {

            writer.write(entry.getKey() + "," + entry.getValue());
            writer.newLine();
        }

        writer.close();

        System.out.println("\nPrediction results saved to: " + path);
    }
}