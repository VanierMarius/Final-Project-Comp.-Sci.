import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class AssignmentTest {
    // CalcAssignmentAvg
    @Test
    void testCalcAssignmentAvg_1() {
        Assignment assignment = new Assignment("Exam 1", 30);
        assignment.setScores(new ArrayList<>(Arrays.asList(80, 90, 70)));
        double expected = 80;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }
    @Test
    void testCalcAssignmentAvg_2() {
        Assignment assignment = new Assignment("Exam 1", 30);
        assignment.setScores(new ArrayList<>(Arrays.asList(80, null, 100)));
        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }
    @Test
    void testCalcAssignmentAvg_3() {
        Assignment assignment = new Assignment("Exam 1", 30);
        assignment.setScores(new ArrayList<>(Arrays.asList(null, null, null)));
        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result, 0.001);
    }

}
