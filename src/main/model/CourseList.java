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

    // REQUIRES: the course is not already in the list of courses
    // MODIFIES: this
    // EFFECTS: adds given course to a list of courses
    public void addCourse(Course c) {
        courses.add(c);
        totalCredits += c.getCredits();
    }

    // MODIFIES: this
    // EFFECTS: removes given course from a list of courses
    public void removeCourse(Course c) {
        courses.remove(c);
        totalCredits -= c.getCredits();
    }

    // EFFECTS: returns a percentage which is weighted by credits and each course's
    // overall percentage
    public double calculatePercentage() {
        if (totalCredits == 0) {
            return 0.0;
        } else {
            double total = 0.0;
        for (Course c : courses) {
            total += c.getPercentage() * c.getCredits();
        }
        return (total / totalCredits);
        }
    }

    // EFFECTS: converts the student's overall percentage to a GPA on a 4.33 scale
    public double converttoGPA() {
        double percentage = calculatePercentage();
        if (percentage >= 90) {
            return 4.33;
        } else if (percentage >= 89) {
            return 4.30;
        } else if (percentage >= 88) {
            return 4.20;
        } else if (percentage >= 87) {
            return 4.10;
        } else if (percentage >= 86) {
            return 4.00;
        } else if (percentage >= 85) {
            return 3.95;
        } else if (percentage >= 84) {
            return 3.90;
        } else if (percentage >= 83) {
            return 3.85;
        } else if (percentage >= 82) {
            return 3.80;
        } else if (percentage >= 81) {
            return 3.75;
        } else if (percentage >= 80) {
            return 3.70;
        } else if (percentage >= 79) {
            return 3.60;
        } else if (percentage >= 78) {
            return 3.50;
        } else if (percentage >= 77) {
            return 3.40;
        } else if (percentage >= 76) {
            return 3.30;
        } else if (percentage >= 75) {
            return 3.20;
        } else if (percentage >= 74) {
            return 3.10;
        } else if (percentage >= 73) {
            return 3.00;
        } else if (percentage >= 72) {
            return 2.95;
        } else if (percentage >= 71) {
            return 2.90;
        } else if (percentage >= 70) {
            return 2.80;
        } else if (percentage >= 69) {
            return 2.70;
        } else if (percentage >= 68) {
            return 2.65;
        } else if (percentage >= 67) {
            return 2.60;
        } else if (percentage >= 66) {
            return 2.55;
        } else if (percentage >= 65) {
            return 2.50;
        } else if (percentage >= 64) {
            return 2.40;
        } else if (percentage >= 63) {
            return 2.30;
        } else if (percentage >= 62) {
            return 2.20;
        } else if (percentage >= 61) {
            return 2.10;
        } else if (percentage >= 60) {
            return 2.00;
        } else if (percentage >= 59) {
            return 1.90;
        } else if (percentage >= 58) {
            return 1.80;
        } else if (percentage >= 57) {
            return 1.70;
        } else if (percentage >= 56) {
            return 1.60;
        } else if (percentage >= 55) {
            return 1.50;
        } else if (percentage >= 54) {
            return 1.40;
        } else if (percentage >= 53) {
            return 1.30;
        } else if (percentage >= 52) {
            return 1.20;
        } else if (percentage >= 51) {
            return 1.10;
        } else if (percentage >= 50) {
            return 1.00;
        } else return 0.0;
    }

     // getters
    public List<Course> getCourses() {
        return this.courses;
    }

    public double getPercentage() {
        return this.calculatePercentage();
    }

    public double getGPA() {
        return this.converttoGPA();
    }
}