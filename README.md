# Course Grade Calculator

## Project Idea 

For students looking for a simple way to monitor their academic
progress across multiple classes, the course grade calculator allows 
users to create a list of courses, and in each course input assignments 
such as 
- midterms,
- finals, 
- homework, 
- and participation.  

Based on current assignment grades and weighted scores, **each course's 
percentage grade will be generated**. Students can then view all of
their courses together and generate an **overall percentage and GPA** from across 
all courses. With this application, students can see how individual 
assignments impact their course grade and how each course 
contributes to their overall grade.

I am interested in this project idea because it is both practical
and personally meaningful. As a student myself, I know how helpful 
course grade calculators can be for reducing stress and staying
organized. I am especially interested in creating a user-friendly
application that makes tracking grades fun and intuitive.

## User Stories
- As a user, I want to be able to add courses to my list of
courses and specify their course names and number of credits.
- As a user, I want to be able to add assignments to each course
and specify their assignment names, grades, and weights.
- As a user, I want to be able to remove a course from my
list of courses.
- As a user, I want to be able to remove an assignment from
a course.
- As a user, I want to be able to view my list of courses.
- As a user, I want to be able to view a list of assignments
in each course.
- As a user, I want to be able to see the overall course grade 
for an individual course, as a percentage.
- As a user, I want to be able to calculate my overall grade, 
as a percentage and GPA, across all courses.
- As a user, at any point in the main menu of the application,
I want to be able to save all of my courses with their
names, credits, and corresponding assignments (and their names,
grades, and weights) to a file, and have the option to do so or not.
- As a user, when I start the application, and at any point in 
the application's main menu, I want to be given the 
option to load my courses with their names, credits, and 
corresponding assignments (and their names, grades, and weights) 
from a file.

## Instructions for End User
- You can view the panel that displays the courses that have been
added to the course list by opening the application and viewing the large
list panel in the main window, titled "Your Courses". Each entry shows
the course name and numbers of credits.
- You can generate the first required action related to the user story 
"add courses to my list of courses and specify their course names and number of credits"
 by clicking the "Add Course" button in the bottom button panel, and 
 inputting the respective course information.
- You can generate the second required action related to the user story 
"add assignments to each course and specify their assignment names, grades, and weights"
 by clicking the "Add Assignment" button in the bottom button panel, selecting the
 course you want to add the assignment to, then inputting the respective 
 assignment information.
- You can also generate the action related to the user story 
"see the overall course grade for an individual course, as a percentage" by
looking at the rightmost column of a course in the "Your Courses" panel.
- You can also generate the action related to the user story 
"calculate my overall grade, as a percentage and GPA, across all courses" by
viewing the "My Statistics" panel at the bottom of the window.
- You can locate my visual component by looking under the application title
 "Course Grade Calculator".
- You can save the state of my application at any point by clicking the "Save Data" button
 in the bottom button panel.
- You can reload the state of my application upon start up or at any point
by clicking the "Load Data" button in the bottom button panel.

## Phase 4: Task 2
Wed Nov 26 23:15:24 PST 2025  
Course added: CPSC 210 (4 credits)  
Wed Nov 26 23:15:35 PST 2025  
Assignment added: Midterm to course CPSC 210  
Wed Nov 26 23:15:41 PST 2025  
Course added: COGS 200 (3 credits)  
Wed Nov 26 23:15:53 PST 2025  
Assignment added: Project to course COGS 200

## Phase 4: Task 3
If I had more time to work on my project, I would refactor the design so that code duplication
between the CalculatorApp and CalculatorAppGUI classes is reduced. Currently, both classes
contain a few duplicate methods, such as saveCourseList and loadCourseList. 

To refactor, I would create an abstract class (eg. CalculatorAppBase) that both the 
current UI classes would extend to. Then, CalculatorAppBase would contain the shared methods.
This would improve the design by allowing code updates to be made easier, because keeping
shared logic in one place reduces the chance of errors when modifying features.