package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents an assignment that has a name, grade, and weight
public class Assignment implements Writable {

    private String assignmentName;
    private double assignmentGrade;
    private double weight;

    // REQUIRES: 0 <= grade <= 100
    //           0 < weight <= 1
    // EFFECTS: constructs an assignment with given name, grade,
    // and weight
    public Assignment(String nm, double grade, double weight) {
        this.assignmentName = nm;
        this.assignmentGrade = grade;
        this.weight = weight;
    }

    // getters
    public String getName() {
        return this.assignmentName;
    }

    public double getGrade() {
        return this.assignmentGrade;
    }

    public double getWeight() {
        return this.weight;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", assignmentName);
        json.put("grade", assignmentGrade);
        json.put("weight", weight);
        return json;
    }
}
