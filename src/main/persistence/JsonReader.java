package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Assignment;
import model.Course;
import model.CourseList;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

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
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCourseList(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses CourseList from JSON object and returns it
    private CourseList parseCourseList(JSONObject jsonObject) {
        JSONArray jsonCourses = jsonObject.getJSONArray("courses");
        List<Course> courses = new ArrayList<>();

        for (Object obj : jsonCourses) {
            JSONObject courseJson = (JSONObject) obj;
            courses.add(parseCourse(courseJson));
        }

        return new CourseList(courses);
    }

    // EFFECTS: parses a Course from JSON object and returns it
    private Course parseCourse(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int credits = jsonObject.getInt("credits");
        JSONArray jsonAssignments = jsonObject.getJSONArray("assignments");
        List<Assignment> assignments = new ArrayList<>();

        for (Object obj : jsonAssignments) {
            JSONObject assignmentJson = (JSONObject) obj;
            assignments.add(parseAssignment(assignmentJson));
        }

        return new Course(name, assignments, credits);
    }

    // EFFECTS: parses an Assignment from JSON object and returns it
    private Assignment parseAssignment(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double grade = jsonObject.getDouble("grade");
        double weight = jsonObject.getDouble("weight");

        return new Assignment(name, grade, weight);
    }
}
