package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
@Getter
@Setter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
        nextId++;
    }

    /**
     * calculates the average score for the assignment
     * @return returns the average score
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }
        if ( count == 0) {
            return 0;
        }
        return (double) sum/count;
    }

    /** generates random scores for all students in an assignment
     * following a certain number of rules
     *
     */
    public void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int n = random.nextInt(11);
            int score;
            if (n == 0) {
                score = random.nextInt(60);
            } else if (n <= 2) {
                score = 60 + random.nextInt(10);
            } else if (n <= 4) {
                score = 70 + random.nextInt(10);
            } else if (n <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}

