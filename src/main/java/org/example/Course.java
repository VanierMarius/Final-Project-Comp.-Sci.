package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = "C-" + department.getDepartmentId() + "-" + String.format("%02d", nextId);
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        nextId++;
    }

    /**
     * checks if the sum of weights of all assignments in the course equals
     * to 100%
     * @return true or false
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return Math.abs(sum - 100) < 0.001;
    }

    /**
     * adds a student to the student list of the course
     * adds a new null element to each assignment of this course
     * adds a new null element to the final score
     * @param student the student in question
     * @return adds a student based on the criteria
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        return true;
    }

    /**
     * calculates weighted average score of a student
     * @return the average
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) Math.round(total);
        }
        return averages;
    }

    /**
     * adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /** generates a random score for each assignment and student
     *
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
    }

    /** displays the scores of a course in a table
     *
     */
    public void displayScores() {
        int[] finalScores = calcStudentsAverage();

        System.out.println("Course: " + courseName + "(" + courseId + ")");

        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%14s", assignment.getAssignmentName());
        }
        System.out.printf("%14s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%14s", assignment.getScores().get(i));
            }
            System.out.printf("%14d%n", finalScores[i]);
        }

        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%14d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        return "Course{courseId='" + courseId + "', courseName='" + courseName
                + "', credits=" + credits
                + ", departmentName='" + department.getDepartmentName() + "'}";
    }
    @Override
    public String toString() {
        String students = "[";
        for (int i = 0; i < registeredStudents.size(); i++) {
            students += registeredStudents.get(i).toSimplifiedString();
            if (i < registeredStudents.size() - 1) {
                students += ", ";
            }
        }
        students += "]";
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department=" + department +
                ", assignments=" + assignments +
                ", registeredStudents=" + registeredStudents +
                "}\nAssignment weight valid: " + isAssignmentWeightValid();
    }
}
