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
public class CourseTest {
    private Course testCourse;
    private Assignment testAssignment1;
    private Assignment testAssignment2;
    private Assignment testAssignment3;
    private Assignment testAssignment4;
    private Assignment testAssignment5;
    private List<Assignment> assignments;

    @BeforeEach
    void runBefore() {
        testAssignment1 = new Assignment("Final", 100, 0.4);
        testAssignment2 = new Assignment("Midterm 1", 90, 0.2);
        testAssignment3 = new Assignment("Midterm 2", 90, 0.2);
        testAssignment4 = new Assignment("Homework", 90, 0.1);
        testAssignment5 = new Assignment("Labs", 90, 0.1);
        assignments = new ArrayList<>();
        assignments.add(testAssignment1);
        assignments.add(testAssignment2);
        testCourse = new Course("CPSC 210", assignments, 4);
    }

    @Test
    void testConstructor() {
        assertEquals("CPSC 210", testCourse.getName());
        assertEquals(4, testCourse.getCredits());
        assertEquals(2, testCourse.getAssignments().size());
        assertTrue(testCourse.getAssignments().contains(testAssignment1));
        assertTrue(testCourse.getAssignments().contains(testAssignment2));
    }

    @Test
    void testAddAssignment() {
        testCourse.addAssignment(testAssignment3);
        assertTrue(testCourse.getAssignments().contains(testAssignment3));
        assertEquals(3, testCourse.getAssignments().size());
        testCourse.addAssignment(testAssignment4);
        testCourse.addAssignment(testAssignment5);
        assertTrue(testCourse.getAssignments().contains(testAssignment4));
        assertTrue(testCourse.getAssignments().contains(testAssignment5));
        assertEquals(5, testCourse.getAssignments().size());
    }

    @Test
    void testRemoveAssignment() {
        testCourse.removeAssignment(testAssignment2);
        assertFalse(testCourse.getAssignments().contains(testAssignment2));
        assertEquals(1, testCourse.getAssignments().size());
        testCourse.removeAssignment(testAssignment3);
        testCourse.removeAssignment(testAssignment3);
        testCourse.removeAssignment(testAssignment1);
        assertFalse(testCourse.getAssignments().contains(testAssignment3));
        assertFalse(testCourse.getAssignments().contains(testAssignment1));
        assertEquals(0, testCourse.getAssignments().size());
    }
    

    @Test
    void testCalculatePercentage() {
        testCourse.addAssignment(testAssignment3);
        testCourse.addAssignment(testAssignment4);
        testCourse.addAssignment(testAssignment5);
        assertEquals(94.0, testCourse.getPercentage());
    }

    @Test
    void testNoAssignments() {
        Course emptyCourse = new Course("Empty course", new ArrayList<>(), 3);
        assertEquals(0, emptyCourse.calculatePercentage());
    }
}
