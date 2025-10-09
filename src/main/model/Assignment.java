package model;

public class Assignment {

    private String assignmentName;
    private double assignmentGrade;
    private double weight;

    public Assignment(String nm, double grade, double weight) {
        this.assignmentName = nm;
        this.assignmentGrade = grade;
        this.weight = weight;
    }

    // getters
    public String getName() {
        return ""; //this.assignmentName;
    }

    public double getGrade() {
        return 0.0; //this.assignmentGrade;
    }

    public double getWeight() {
        return 0.0; //this.weight;
    }

}
