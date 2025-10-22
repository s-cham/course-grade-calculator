package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class AssignmentTest {
    private Assignment testAssignment;

    @BeforeEach
    void runBefore() {
        testAssignment = new Assignment("Final", 100, 0.5);
    }

    @Test
    void testConstructor() {
        assertEquals("Final", testAssignment.getName());
        assertEquals(100, testAssignment.getGrade());
        assertEquals(0.5, testAssignment.getWeight());
    }

}
