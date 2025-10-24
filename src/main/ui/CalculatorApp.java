package ui;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// A calculator application that allows the user to input assignment/
// course information to calculate course and overall grades
public class CalculatorApp {
    private CourseList courseList;

    private Scanner scanner;
    private boolean isProgramRunning;

    private Course selectedCourse;
    private boolean assignmentsIsRunning;

    private static final String JSON_STORE = "./data/workroom.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // MODIFIES: this
    // EFFECT: creates an instance of the CalculatorApp console ui application
    public CalculatorApp() {
        this.courseList = new CourseList(new ArrayList<>());
        this.scanner = new Scanner(System.in);
        this.isProgramRunning = true;
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        printDivider();
        System.out.println("Welcome to the Grade Calculator App!");
        printDivider();

        while (isProgramRunning) {
            handleMenu();
        }
    }

    // EFFECTS: displays and processes inputs for the main menu
    public void handleMenu() {
        displayMenu();
        String input = this.scanner.nextLine();
        processMenuCommands(input);
    }

    // EFFECTS: a display of commands that can be used in the main menu
    public void displayMenu() {
        System.out.println("Select an option");
        System.out.println("\ta: Add a course");
        System.out.println("\tr: Remove a course");
        System.out.println("\tl: List all courses");
        System.out.println("\tm: Manage assignments for a course");
        System.out.println("\tv: View grade for a single course (%)");
        System.out.println("\tp: Calculate overall percentage");
        System.out.println("\tg: Calculate overall GPA");
        System.out.println("\ts -> save course list to file");
        System.out.println("\tL -> load course list from file");
        System.out.println("\tq: Quit the application");
        printDivider();
    }

    @SuppressWarnings("methodlength")
    // EFFECTS: processes the user's input in the main menu
    public void processMenuCommands(String input) {
        printDivider();
        if (input.equals("a")) {
            addCourse();
        } else if (input.equals("r")) {
            removeCourse();
        } else if (input.equals("l")) {
            listCourses();
        } else if (input.equals("m")) {
            manageAssignments();
        } else if (input.equals("v")) {
            viewCourseGrade();
        } else if (input.equals("p")) {
            displayPercentage();
        } else if (input.equals("g")) {
            displayGPA();
        } else if (input.equals("s")) {
            saveCourseList();
        } else if (input.equals("L")) {
            loadCourseList();
        } else if (input.equals("q")) {
            quitApplication();
        } else {
            System.out.println("Invalid option inputted. Please try again.");
        }
        printDivider();
    }

    // MODIFIES: this
    // EFFECTS: prompts user to add a new course
    public void addCourse() {
        System.out.println("Enter course name:");
        String name = this.scanner.nextLine();

        System.out.println("Enter number of credits:");
        int credits = this.scanner.nextInt();
        this.scanner.nextLine();

        List<Assignment> assignments = new ArrayList<>();
        Course course = new Course(name, assignments, credits);

        this.courseList.addCourse(course);
        System.out.println("\nNew course successfully added!");
    }

    // MODIFIES: this
    // EFFECTS: prompts user to remove a course, if the course exists
    public void removeCourse() {
        System.out.println("Enter course name to remove");
        String name = this.scanner.nextLine();

        Course courseToRemove = null;
        for (Course c : courseList.getCourses()) {
            if (c.getName().equals(name)) {
                courseToRemove = c;
                break;
            }
        }

        if (courseToRemove != null) {
            courseList.removeCourse(courseToRemove);
            System.out.println("Removed " + name);
        } else {
            System.out.println("Course not found");
        }
    }

    // EFFECTS: lists all courses in the user's course list
    public void listCourses() {
        if (courseList.getCourses().isEmpty()) {
            System.out.println("No courses added yet");
        } else {
            System.out.println("Your courses:");
            for (Course c : courseList.getCourses()) {
                System.out.println(c.getName() + " (" + c.getCredits() + " credits)");
            }
        }
    }

    // EFFECTS: displays percentage grade for a given course
    public void viewCourseGrade() {
        System.out.println("Enter course name to view grade");
        String name = this.scanner.nextLine();

        Course courseToViewGrade = null;
        for (Course c : courseList.getCourses()) {
            if (c.getName().equals(name)) {
                courseToViewGrade = c;
                break;
            }
        }

        if (courseToViewGrade != null) {
            System.out.println(name + ": " + courseToViewGrade.getPercentage() + "%");
        } else {
            System.out.println("Course not found");
        }
    }

    // EFFECTS: displays overall weighted percentage weighted by credits
    public void displayPercentage() {
        double percentage = courseList.getPercentage();
        System.out.println("Your overall grade is " + percentage + "%");
    }

    // EFFECTS: displays overall GPA coverted from percentage
    public void displayGPA() {
        double gpa = courseList.getGPA();
        System.out.println("Your overall GPA is " + gpa);
    }

    // MODIFIES: this
    // EFFECTS: prints a closing message and marks the application as not running
    public void quitApplication() {
        System.out.println("Thanks for using the Grade Calculator App!");
        this.isProgramRunning = false;
    }

    // MODIFIES: this
    // EFFECTS: allows user to manage assignments for a specified course
    public void manageAssignments() {
        System.out.println("Enter course name to manage assignments");
        String courseName = this.scanner.nextLine();

        this.selectedCourse = null;
        for (Course c : courseList.getCourses()) {
            if (c.getName().equals(courseName)) {
                selectedCourse = c;
                break;
            }
        }

        if (selectedCourse == null) {
            System.out.println("Course not found");
            return;
        }
        
        assignmentsIsRunning = true;
        while (assignmentsIsRunning) {
            handleAssignmentsMenu();
        }
    }
    
    // EFFECTS: displays and processes inputs for the assignments menu
    public void handleAssignmentsMenu() {
        displayAssignmentsMenu();
        String input = this.scanner.nextLine();
        processAssignmentCommands(input);
    }

    // EFFECTS: a display of commands that can be used in the assignments menu
    public void displayAssignmentsMenu() {
        System.out.println("Select an option");
        System.out.println("\ta: Add an assignment");
        System.out.println("\tr: Remove an assignment");
        System.out.println("\tl: List all assignments");
        System.out.println("\tq: Return to the courses");
        printDivider();
    }

    // EFFECTS: processes the user's input in the main menu
    public void processAssignmentCommands(String input) {
        printDivider();
        switch (input) {
            case "a":
                addAssignment();
                break;
            case "r":
                removeAssignment();
                break;
            case "l":
                listAssignments();
                break;
            case "q":
                quitAssignmentsMenu();
                break;
            default:
                System.out.println("Invalid option inputted. Please try again.");
        }
        printDivider();
    }
    
    // MODIFIES: selectedCourse
    // EFFECTS: prompts user to add an assignment to a the specified course
    public void addAssignment() {
        System.out.println("Enter assignment name:");
        String name = this.scanner.nextLine();

        System.out.println("Enter grade (0-100):");
        double grade = this.scanner.nextDouble();
        this.scanner.nextLine();

        System.out.println("Enter weight (0-1):");
        double weight = this.scanner.nextDouble();
        this.scanner.nextLine();

        Assignment assignment = new Assignment(name, grade, weight);

        this.selectedCourse.addAssignment(assignment);
        System.out.println("\nNew assignment successfully added!");
    }

    // MODIFIES: selectedCourse
    // EFFECTS: prompts user to remove an assignment to a the specified course
    public void removeAssignment() {
        System.out.println("Enter assignment name to remove");
        String name = this.scanner.nextLine();

        Assignment assignmentToRemove = null;
        for (Assignment a : selectedCourse.getAssignments()) {
            if (a.getName().equals(name)) {
                assignmentToRemove = a;
                break;
            }
        }

        if (assignmentToRemove != null) {
            selectedCourse.removeAssignment(assignmentToRemove);
            System.out.println("Removed " + name);
        } else {
            System.out.println("Assignment not found");
        }
    }

    // EFFECTS: lists all assignments in the user's specified course
    public void listAssignments() {
        if (selectedCourse.getAssignments().isEmpty()) {
            System.out.println("No assignments added yet");
        } else {
            System.out.println("Your assignments:");
            for (Assignment a : selectedCourse.getAssignments()) {
                System.out.println(a.getName() + " (" + a.getGrade() + "%, " + a.getWeight() + " weight factor)");
            }
        }
    }

    // EFFECTS: saves the courseList to file
    private void saveCourseList() {
        try {
            jsonWriter.open();
            jsonWriter.write(courseList);
            jsonWriter.close();
            System.out.println("Saved course list to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads courseList from file
    private void loadCourseList() {
        try {
            courseList = jsonReader.read();
            System.out.println("Loaded course list from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: prints a closing message and marks the assignments menu as not running
    public void quitAssignmentsMenu() {
        System.out.println("Returning to main menu...");
        this.assignmentsIsRunning = false;
    }

    // EFFECTS: prints out a line of dashes to act as a divier
    public void printDivider() {
        System.out.println("--------------------------------------------");
    }

}