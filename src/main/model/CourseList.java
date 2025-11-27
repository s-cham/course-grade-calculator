package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.List;

// Represents a course list that has a list of courses and 
// total number of credits
public class CourseList implements Writable {

    private List<Course> courses;
    private int totalCredits;

    // EFFECTS: constructs a course list with no courses and
    // total credits set to 0
    public CourseList(List<Course> courses) {
        this.courses = courses;
        this.totalCredits = 0;
        for (Course c : courses) {
            this.totalCredits += c.getCredits();
        }
    }

    // REQUIRES: the course is not already in the list of courses
    // MODIFIES: this
    // EFFECTS: adds given course to a list of courses
    // and logs the event
    public void addCourse(Course c) {
        courses.add(c);
        totalCredits += c.getCredits();
        EventLog.getInstance().logEvent(new Event("Course added: "
                + c.getName() + " (" + c.getCredits() + " credits)"));
    }

    // MODIFIES: this
    // EFFECTS: removes given course from a list of courses
    // and logs the event
    public void removeCourse(Course c) {
        courses.remove(c);
        totalCredits -= c.getCredits();
        EventLog.getInstance().logEvent(new Event("Course removed: "
                + c.getName()));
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
    public double convertToGPA() {
        double percentage = calculatePercentage();
        int[] thresholds = { 90, 89, 88, 87, 86, 85, 84, 83, 82, 81, 80, 79, 78, 77, 76, 75, 74, 73, 72, 71, 70,
                69, 68, 67, 66, 65, 64, 63, 62, 61, 60, 59, 58, 57, 56, 55, 54, 53, 52, 51, 50 };
        double[] gpas = { 4.33, 4.30, 4.20, 4.10, 4.00, 3.95, 3.90, 3.85, 3.80, 3.75, 3.70, 3.60, 3.50, 3.40,
                3.30, 3.20, 3.10, 3.00, 2.95, 2.90, 2.80, 2.70, 2.65, 2.60, 2.55, 2.50, 2.40, 2.30, 2.20, 2.10,
                2.00, 1.90, 1.80, 1.70, 1.60, 1.50, 1.40, 1.30, 1.20, 1.10, 1.00 };

        for (int i = 0; i < thresholds.length; i++) {
            if (percentage >= thresholds[i]) {
                return gpas[i];
            }
        }
        return 0.0;
    }

    // getters
    public List<Course> getCourses() {
        return this.courses;
    }

    public double getPercentage() {
        return this.calculatePercentage();
    }

    public double getGPA() {
        return this.convertToGPA();
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonCourses = new JSONArray();
        for (Course c : courses) {
            jsonCourses.put(c.toJson());
        }
        json.put("courses", jsonCourses);
        return json;
    }
}