package ui;

import model.*;
import persistence.*;

import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// CalculatorAppGUI represents a graphical user interface for
// calculator application.
public class CalculatorAppGUI extends JFrame implements ActionListener {
    private CourseList courseList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/workroom.json";

    public static final int WIDTH = 600;
    public static final int HEIGHT = 500;

    private JPanel mainPanel;
    private DefaultListModel<String> courseListModel;
    private JList<String> courseJList;
    private JLabel gpaLabel;
    private JLabel percentageLabel;
    private JLabel imageLabel;

    // EFFECTS: constructs Calculator App GUI
    public CalculatorAppGUI() {
        super("CalculatorApp");
        courseList = new CourseList(new ArrayList<>());
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initializeGraphics();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                printEventLog();
            }
        });

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                loadOnStart();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: draws the JFrame window where this CalculatorApp will operate, and
    // populates the tools to be used
    // to manipulate this drawing
    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));

        createMainPanel();
        createButtonPanel();

        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void printEventLog() {
        for (model.Event ev : EventLog.getInstance()) {
            System.out.println(ev.toString());
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: creates the main panel with course list and corresponding info
    private void createMainPanel() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        JLabel titleLabel = new JLabel("Course Grade Calculator");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        ImageIcon icon = new ImageIcon("data/frog2.png");
        Image originalImage = icon.getImage();
        Image scaledImage = originalImage.getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        imageLabel = new JLabel(scaledIcon);
        imageLabel.setAlignmentX(CENTER_ALIGNMENT);

        titlePanel.add(titleLabel);
        titlePanel.add(imageLabel);
        titlePanel.setBackground(Color.decode("#d9e5cb"));

        JPanel courseListPanel = new JPanel();
        courseListPanel.setLayout(new BorderLayout());
        courseListPanel.setBorder(BorderFactory.createTitledBorder("Your Courses"));
        courseListModel = new DefaultListModel<>();
        courseJList = new JList<>(courseListModel);
        courseJList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        courseJList.setBackground(Color.decode("#fbfcf1"));
        JScrollPane scrollPane = new JScrollPane(courseJList);
        scrollPane.setPreferredSize(new Dimension(700, 300));

        courseListPanel.add(scrollPane, BorderLayout.CENTER);
        courseListPanel.setBackground(Color.decode("#d9e5cb"));

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new GridLayout(2, 1, 5, 5));
        infoPanel.setBorder(BorderFactory.createTitledBorder("Your Statistics"));
        percentageLabel = new JLabel("Overall Percentage: 0.0%");
        percentageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        gpaLabel = new JLabel("Overall GPA: 0.0");
        percentageLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        infoPanel.add(percentageLabel);
        infoPanel.add(gpaLabel);
        infoPanel.setBackground(Color.decode("#d9e5cb"));

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(courseListPanel, BorderLayout.CENTER);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: creates a button panel with the action related buttons
    private void createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton addCourseButton = new JButton("Add Course");
        addCourseButton.setActionCommand("addCourse");
        addCourseButton.addActionListener(this);

        JButton addAssignmentButton = new JButton("Add Assignment");
        addAssignmentButton.setActionCommand("addAssignment");
        addAssignmentButton.addActionListener(this);

        JButton saveButton = new JButton("Save Data");
        saveButton.setActionCommand("saveData");
        saveButton.addActionListener(this);

        JButton loadButton = new JButton("Load Data");
        loadButton.setActionCommand("loadData");
        loadButton.addActionListener(this);

        buttonPanel.add(addCourseButton);
        buttonPanel.add(addAssignmentButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.setBackground(Color.decode("#d9e5cb"));

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: prompts user to load in data upon start up
    private void loadOnStart() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "Would you like to load saved data?",
                "Load Data",
                JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            loadCourseList();
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: prompts user to add a new course to the course list
    private void addCourse() {
        JTextField nameField = new JTextField();
        JTextField creditsField = new JTextField();
        JPanel coursePanel = new JPanel(new GridLayout(2, 2, 5, 5));

        coursePanel.add(new JLabel("Course Name:"));
        coursePanel.add(nameField);
        coursePanel.add(new JLabel("Credits:"));
        coursePanel.add(creditsField);

        int response = JOptionPane.showConfirmDialog(
                this,
                coursePanel,
                "Add Course",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (response == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            int credits = Integer.parseInt(creditsField.getText());
            if (name.isEmpty() || credits <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid input, please try again.");
                return;
            }

            Course course = new Course(name, new ArrayList<>(), credits);
            courseList.addCourse(course);
            updateCourseListDisplay();
            JOptionPane.showMessageDialog(this, "Course added successfully!");
        }
    }

    @SuppressWarnings("methodlength")
    // MODIFIES: this
    // EFFECTS: prompts user to add a new assignment to a course
    private void addAssignment() {
        if (courseList.getCourses().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No courses available, add a course first.");
            return;
        }

        String[] courseNames = courseList.getCourses().stream()
                .map(Course::getName)
                .toArray(String[]::new);
        String selectedCourseName = (String) JOptionPane.showInputDialog(
                this,
                "Select a course:",
                "Add assignment",
                JOptionPane.QUESTION_MESSAGE,
                null,
                courseNames,
                courseNames[0]);
        if (selectedCourseName == null) {
            return;
        }

        Course selectedCourse = null;
        for (Course c : courseList.getCourses()) {
            if (c.getName().equals(selectedCourseName)) {
                selectedCourse = c;
                break;
            }
        }

        JTextField nameField = new JTextField();
        JTextField gradeField = new JTextField();
        JTextField weightField = new JTextField();
        JPanel assignmentPanel = new JPanel(new GridLayout(3, 2, 5, 5));

        assignmentPanel.add(new JLabel("Assignment Name:"));
        assignmentPanel.add(nameField);
        assignmentPanel.add(new JLabel("Grade (0-100)"));
        assignmentPanel.add(gradeField);
        assignmentPanel.add(new JLabel("Weight (0 < w ≤ 1):"));
        assignmentPanel.add(weightField);

        int response = JOptionPane.showConfirmDialog(
                this,
                assignmentPanel,
                "Add Assignment to: " + selectedCourseName,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (response == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            double grade = Double.parseDouble(gradeField.getText());
            double weight = Double.parseDouble(weightField.getText());
            if (name.isEmpty() || grade < 0 || grade > 100 || weight <= 0 || weight > 1) {
                JOptionPane.showMessageDialog(this, "Invalid input, please try again.");
                return;
            }

            Assignment assignment = new Assignment(name, grade, weight);
            selectedCourse.addAssignment(assignment);
            updateCourseListDisplay();
            JOptionPane.showMessageDialog(this, "Course added successfully!");
        }
    }

    // MODIIFES: this
    // EFFECTS: adds new data to course list
    private void updateCourseListDisplay() {
        courseListModel.clear();

        for (Course c : courseList.getCourses()) {
            courseListModel.addElement(String.format("%-30s   |   %d credits   |   %.2f%%",
                    c.getName(), c.getCredits(), c.getPercentage()));
        }

        percentageLabel.setText(String.format("Overall Percentage: %.2f%%", courseList.getPercentage()));
        gpaLabel.setText(String.format("Overall GPA: %.2f", courseList.getGPA()));
    }

    // EFFECTS: saves the course list to stored data
    private void saveCourseList() {
        try {
            jsonWriter.open();
            jsonWriter.write(courseList);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Data successfully saved");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Unable to save file");
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the course list from stored data
    private void loadCourseList() {
        try {
            courseList = jsonReader.read();
            updateCourseListDisplay();
            JOptionPane.showMessageDialog(this, "Data successfully loaded");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Unable to load file");
        }
    }

    @Override
    // EFFECTS: handles different button click events
    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();

        switch (actionCommand) {
            case "addCourse":
                addCourse();
                break;
            case "addAssignment":
                addAssignment();
                break;
            case "saveData":
                saveCourseList();
                break;
            case "loadData":
                loadCourseList();
                break;
        }
    }

    // starts the application
    public static void main(String[] args) {
        new CalculatorAppGUI();
    }
}