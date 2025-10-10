package model;

import java.util.List;

// Represents a course that has a name, list of assignments, and
// number of credits
public class Course {

    private String courseName;
    private List<Assignment> assignments;
    private int credits;

    // REQUIRES: credits > 0
    // EFFECTS: constructs a course with given name, list of 
    // assignments, and credits
    public Course(String name, List<Assignment> assignments, int credits) {
        this.courseName = name;
        this.assignments = assignments;
        this.credits = credits;
    }

    //REQUIRES: sum of all assignment weights <= 1
    //MODIFIES: this
    //EFFECTS: adds given assignment to a course's list of assignments
    public void addAssignment(Assignment a) {
        //stub
    }

    //MODIFIES: this
    //EFFECTS: removes given assignment from a course's list of assignments
    public void removeAssignment(Assignment a) {
        //stub
    }

    //EFFECTS: returns a percentage which is weighted by the course's
    // assignment weights
    public double calculatePercentage() {
        return 0.0; //stub
    }

    // getters
    public String getName() {
        return "";
    }

    public List<Assignment> getAssignments() {
        return null;
    }

    public int getCredits() {
        return 0;
    }

    public double getPercentage() {
        return 0;
    }

}
