package persistence;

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
            assertEquals("MATH 200", checkCourse1.getName());
            assertEquals(3, checkCourse1.getCredits());
            assertEquals(1, checkCourse1.getAssignments().size());
            Assignment assignment1 = checkCourse1.getAssignments().get(0);
            assertEquals("Midterm 1", assignment1.getName());
            assertEquals(90.0, assignment1.getGrade());
            assertEquals(0.5, assignment1.getWeight());

            Course checkCourse2 = checkCourses.get(1);
            assertEquals("CPSC 210", checkCourse2.getName());
            assertEquals(4, checkCourse2.getCredits());
            assertEquals(1, checkCourse2.getAssignments().size()); 
            Assignment assignment2 = checkCourse2.getAssignments().get(0);
            assertEquals("Final", assignment2.getName());
            assertEquals(90.0, assignment2.getGrade());
            assertEquals(0.4, assignment2.getWeight());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

}
