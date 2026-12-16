import org.example.Course;
import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void testIsAssignmentWeightValid_1() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment01", 30);
        course.addAssignment("Assignment02", 30);
        course.addAssignment("Exam01", 40);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testIsAssignmentWeightValid_2() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment01", 20);
        course.addAssignment("Assignment02", 30);
        course.addAssignment("Exam01", 40);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testIsAssignmentWeightValid_3() {
        Department department = new Department("Computer Science");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Assignment01", 300);
        course.addAssignment("Assignment02", 30);
        course.addAssignment("Exam01", 30);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

}
