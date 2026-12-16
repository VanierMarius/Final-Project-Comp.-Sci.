import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {

    @Test
    void testStudentId_1() {
        Department department = new Department("Computer Science");
        Student student = new Student("Marius Morosan", Student.Gender.MALE, null, department);

        String id = student.getStudentId();

        Assertions.assertEquals(7, id.length());
        Assertions.assertEquals('S', id.charAt(0));
    }
}
