package persistence;

import model.Assignment;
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
            assertEquals("MATH 200", course1.getName());
            assertEquals(3, course1.getCredits());
            assertEquals(1, course1.getAssignments().size());

            Assignment asssignment1 = course1.getAssignments().get(0);
            assertEquals("Midterm 1", asssignment1.getName());
            assertEquals(90.0, asssignment1.getGrade());
            assertEquals(0.5, asssignment1.getWeight());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
