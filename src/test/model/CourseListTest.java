package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CourseListTest {
    private CourseList testCourseList;
    private Course course1;
    private Course course2;
    private Course course3;
    private List<Assignment> assignments;

    @BeforeEach
    void runBefore() {
        assignments = new ArrayList<>();
        assignments.add(new Assignment("Final", 100, 0.5));
        assignments.add(new Assignment("Midterm 1", 90, 0.5));
        course1 = new Course("CPSC 210", assignments, 4);
        course2 = new Course("MATH 200", assignments, 3);
        course3 = new Course("STAT 200", assignments, 3);
        testCourseList = new CourseList(new ArrayList<>());
    }

    @Test
    void testConstructor() {
        assertEquals(0, testCourseList.getCourses().size());
    }

    @Test
    void testAddCourse() {
        testCourseList.addCourse(course1);
        assertTrue(testCourseList.getCourses().contains(course1));
        assertEquals(1, testCourseList.getCourses().size());
        testCourseList.addCourse(course2);
        testCourseList.addCourse(course3);
        assertTrue(testCourseList.getCourses().contains(course2));
        assertTrue(testCourseList.getCourses().contains(course3));
        assertEquals(3, testCourseList.getCourses().size());        
    }

    @Test
    void testRemoveCourse() {
        testCourseList.addCourse(course1);
        testCourseList.addCourse(course2);
        testCourseList.addCourse(course3);
        testCourseList.removeCourse(course1);
        assertFalse(testCourseList.getCourses().contains(course1));
        assertEquals(2, testCourseList.getCourses().size());
        testCourseList.removeCourse(course2);
        testCourseList.removeCourse(course3);
        assertFalse(testCourseList.getCourses().contains(course2));
        assertFalse(testCourseList.getCourses().contains(course3));
        assertEquals(0, testCourseList.getCourses().size());
        
    }

    @Test
    void testCalculatePercentageSingleCourse() {
        assertEquals(0, testCourseList.calculatePercentage());
        testCourseList.addCourse(course1);
        assertEquals(95, testCourseList.calculatePercentage());
    }

    @Test
    void testCalculatePercentageMultipleCourses() {
        testCourseList.addCourse(course1);
        testCourseList.addCourse(course2);
        assertEquals(95, testCourseList.calculatePercentage());
    }

    @Test
    void testConvertTogpaSingleCourse() {
        assertEquals(0, testCourseList.converttoGPA());
        testCourseList.addCourse(course1);
        assertEquals(4.33, testCourseList.converttoGPA());
    }

    @Test
    void testConvertTogpaMultipleCourses() {
        testCourseList.addCourse(course1);
        testCourseList.addCourse(course2);
        assertEquals(4.33, testCourseList.converttoGPA());
    }

    @Test
    void testGetPercentage() {
        assertEquals(0, testCourseList.getPercentage());
        testCourseList.addCourse(course1);
        assertEquals(95, testCourseList.getPercentage());
    }

    @Test
    void testGetgpa() {
        assertEquals(0, testCourseList.getGPA());
        testCourseList.addCourse(course1);
        assertEquals(4.33, testCourseList.getGPA());
    }
}
