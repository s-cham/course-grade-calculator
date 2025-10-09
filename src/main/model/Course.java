package model;

import java.util.List;

public class Course {

    private String courseName;
    private List<Assignment> assignments;
    private int credits;

    public Course(String name, List<Assignment> assignments, int credits) {
        this.courseName = name;
        this.assignments = assignments;
        this.credits = credits;
    }

    //MODIFIES: this
    //EFFECTS: adds given assignment to a course's list of assignments
    public void addAssignment() {
        //stub
    }

    //MODIFIES: this
    //EFFECTS: removes given assignment from a course's list of assignments
    public void removeAssignment() {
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

}
