package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Assignment;
import model.Course;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkAssignment(String name, Double grade, Double weight, Assignment assignment) {
        assertEquals(name, assignment.getName());
        assertEquals(grade, assignment.getGrade());
        assertEquals(weight, assignment.getWeight());
    }

    protected void checkCourse(String name, int credits, Course course) {
        assertEquals(name, course.getName());
        assertEquals(credits, course.getCredits());
    }
}
