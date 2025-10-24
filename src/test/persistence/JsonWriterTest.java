package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Assignment;
import model.Course;
import model.CourseList;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyCourselist() {
        try {
            CourseList cl = new CourseList(new ArrayList<>());
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCourselist.json");
            writer.open();
            writer.write(cl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCourselist.json");
            cl = reader.read();
            assertEquals(0, cl.getCourses().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @SuppressWarnings("methodlength")
    @Test
    void testWriterGeneralCourseList() {
        try {

            List<Assignment> assignmentsMath = new ArrayList<>();
            assignmentsMath.add(new Assignment("Midterm 1", 90.0, 0.5));
            Course course1 = new Course("MATH 200", assignmentsMath, 3);

            List<Assignment> assignmentsCS = new ArrayList<>();
            assignmentsCS.add(new Assignment("Final", 90.0, 0.4));
            Course course2 = new Course("CPSC 210", assignmentsCS, 4);

            List<Course> courses = new ArrayList<>();
            courses.add(course1);
            courses.add(course2);
            CourseList cl = new CourseList(courses);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCourseList.json");
            writer.open();
            writer.write(cl);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCourseList.json");
            cl = reader.read();
            
            List<Course> checkCourses = cl.getCourses();
            assertEquals(2, checkCourses.size());

            Course checkCourse1 = checkCourses.get(0);
            checkCourse("MATH 200", 3, checkCourse1);
            checkAssignment("Midterm 1", 90.0, 0.5, checkCourse1.getAssignments().get(0));

            Course checkCourse2 = checkCourses.get(1);
            checkCourse("CPSC 210", 4, checkCourse2);
            checkAssignment("Final", 90.0, 0.4, checkCourse2.getAssignments().get(0));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
