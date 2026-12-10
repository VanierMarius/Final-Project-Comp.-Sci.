package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
public class Department {
    private final String departmentId;
    @Setter
    private String departmentName;
    private static int nextId = 1;

    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            this.departmentName = departmentName;
            nextId++;
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * checks if the department name is valid
     * @param departmentName the department name inputted
     * @return true or false
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }
        for (char c : departmentName.toCharArray()) {
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }
}
