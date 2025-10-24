package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Course;
import model.CourseList;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            CourseList cl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCourseList() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCourseList.json");
        try {
            CourseList cl = reader.read();
            assertEquals(0, cl.getCourses().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralCourseList() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCourseList.json");
        try {
            CourseList cl = reader.read();
            List<Course> courses = cl.getCourses();
            assertEquals(2, courses.size());
            
            Course course1 = courses.get(0);
            checkCourse("MATH 200", 3, course1);
            assertEquals(1, course1.getAssignments().size());
            checkAssignment("Midterm 1", 90.0, 0.5, course1.getAssignments().get(0));

            Course course2 = courses.get(1);
            checkCourse("CPSC 210", 4, course2);
            assertEquals(2, course2.getAssignments().size());
            checkAssignment("Final", 90.0, 0.4, course2.getAssignments().get(0));

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
