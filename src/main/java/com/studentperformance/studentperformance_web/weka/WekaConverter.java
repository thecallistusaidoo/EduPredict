package com.studentperformance.studentperformance_web.weka;

import com.studentperformance.studentperformance_web.model.Student;

import weka.core.*;

import java.util.ArrayList;
import java.util.List;

public class WekaConverter {

    public static Instances convert(List<Student> students) {

        ArrayList<Attribute> attributes = new ArrayList<>();

        attributes.add(new Attribute("attendance"));
        attributes.add(new Attribute("grade"));
        attributes.add(new Attribute("testScore"));

        List<String> classValues = new ArrayList<>();
        classValues.add("Pass");
        classValues.add("Fail");

        attributes.add(new Attribute("result", classValues));

        Instances dataset = new Instances("students", attributes, students.size());

        dataset.setClassIndex(dataset.numAttributes() - 1);

        for (Student s : students) {

            double[] vals = new double[dataset.numAttributes()];

            vals[0] = s.attendance;
            vals[1] = s.grade;
            vals[2] = s.testScore;

            switch (s.result) {
                case "Pass":
                    vals[3] = dataset.attribute(3).indexOfValue("Pass");
                    break;
                case "Fail":
                    vals[3] = dataset.attribute(3).indexOfValue("Fail");
                    break;
                default:
                    vals[3] = Utils.missingValue(); // VERY IMPORTANT
                    break;
            }

            dataset.add(new DenseInstance(1.0, vals));
        }

        return dataset;
    }
}