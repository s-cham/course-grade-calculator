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

    // REQUIRES: sum of all assignment weights <= 1
    //           the assignment is not already in the list of assignments
    // MODIFIES: this
    // EFFECTS: adds given assignment to a course's list of assignments
    public void addAssignment(Assignment a) {
        assignments.add(a);
    }

    // MODIFIES: this
    // EFFECTS: removes given assignment from a course's list of assignments
    public void removeAssignment(Assignment a) {
        assignments.remove(a);
    }

    // EFFECTS: returns a percentage which is weighted by the course's
    // assignment weights
    public double calculatePercentage() {
        double total = 0.0;
        for (Assignment a : assignments) {
            total += a.getGrade() * a.getWeight();
        }
        return total;
    }

    // getters
    public String getName() {
        return this.courseName;
    }

    public List<Assignment> getAssignments() {
        return this.assignments;
    }

    public int getCredits() {
        return this.credits;
    }

    public double getPercentage() {
        return this.calculatePercentage();
    }

}
