import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void testIsDepartmentNameValid_1() {
        String departmentName = "Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testIsDepartmentNameValid_2() {
        String departmentName = "Science01";
        boolean expected = false;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expected, result);
    }
    @Test
    void testIsDepartmentNameValid_3() {
        String departmentName = "Computer Science";
        boolean expected = true;
        boolean result = Department.isDepartmentNameValid(departmentName);

        Assertions.assertEquals(expected, result);
    }
}
