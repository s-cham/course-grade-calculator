package ui;

import model.*;
import persistence.*;

import javax.swing.*;

import org.json.JSONWriter;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CalculatorAppGUI extends JFrame implements ActionListener {
    private CourseList courseList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/workroom.json";

    public static final int WIDTH = 800;
	public static final int HEIGHT = 600;

    private JPanel mainPanel;
    private DefaultListModel<String> courseListModel;
    private JList<String> courseJList;
    private JLabel gpaLabel;
    private JLabel percentageLabel;
    private JLabel imageLabel;

    //EFFECTS: constructs Calculator App GUI
    public CalculatorAppGUI() {
        super("CalculatorApp");
        courseList = new CourseList(new ArrayList<>());
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        initializeGraphics();
        loadOnStart();
	}

    //MODIFIES: this
    // EFFECTS:  draws the JFrame window where this CalculatorApp will operate, and populates the tools to be used
    //           to manipulate this drawing
    private void initializeGraphics() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        pack();
        createMainPanel();
        createButtonPanel();
    }

    //MODIFIES:
    //EFFECTS: ** find an example of something like this method*
    private void createMainPanel() {
        //
    }

    private void createButtonPanel() {
        //
    }

    private void loadOnStart() {
        //
    }

    private void addCourse() {
        //
    }

    private void addAssignment() {
        //
    }

    private void updateCourseListDisplay() {
        //
    }

    private void saveCourseList() {
        //
    }

    private void loadCourseList() {
        //
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

    // starts the application
	public static void main(String[] args) {
		new CalculatorAppGUI();
	}
}
