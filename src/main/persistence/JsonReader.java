package persistence;

import model.Assignment;
import model.Course;
import model.CourseList;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;
import org.junit.platform.engine.support.filter.ClasspathScanningSupport;

// Represents a reader that reads a CourseList from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads CourseList from file and returns it;
    // throws IOException if an error occurs reading data from file
    public CourseList read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null;
    }

    // EFFECTS: parses CourseList from JSON object and returns it
    private CourseList parseCourseList(JSONObject jsonObject) {
        return null;
    }

    // EFFECTS: parses a Course from JSON object and returns it
    private Course parseCourse(JSONObject jsonObject) {
        return null;
    }

    // EFFECTS: parses an Assignment from JSON object and returns it
    private Assignment parseAssignment(JSONObject jsonObject) {
        return null;
    }
}
