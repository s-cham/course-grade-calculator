package model;

import java.util.ArrayList;
import java.util.List;

// Represents a course list that has a list of courses and 
// total number of credits
public class CourseList {

    private List<Course> courses;
    private int totalCredits;

    // EFFECTS: constructs a course list with no courses and
    // total credits set to 0
    public CourseList(List<Course> courses) {
        this.courses = new ArrayList<>();
        this.totalCredits = 0;
    }

    //MODIFIES: this
    //EFFECTS: adds given course to a list of courses
    public void addCourse(Course c) {
        //stub
    }

    //MODIFIES: this
    //EFFECTS: removes given course from a list of courses
    public void removeCourse(Course c) {
        //stub
    }

    //EFFECTS: returns a percentage which is weighted by credits and each course's
    // overall percentage
    public double calculatePercentage() {
        return 0.0; //sutb
    }

    //EFFECTS: converts the student's overall percentage to a GPA on a 4.33 scale
    public double converttoGPA() {
        return 0.0; //stub
    }

     // getters
    public List<Course> getCourses() {
        return this.courses;
    }


}