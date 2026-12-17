# Final-Project-Comp.-Sci.
A Java console project that manages departments, students, courses, and assignments. Students can register in courses, get random scores, and have their weighted averages calculated.
 
## Classes
 
- **Gender**: enum with `MALE` and `FEMALE`.
- **Address**: street, city, and postal code. The postal code must follow the format `CDCDCD` (letter, digit, letter, digit, letter, digit), like `A1B2C3`. If it is invalid, all fields are set to `null`.
- **Department**: has an automatic ID (`D01`, `D02`, ...) and a name that only contains letters and spaces.
- **Assignment**: has an automatic ID (`01`, `02`, ...), a name, a weight, and a list of scores. It can calculate its average and generate random scores.
- **Student**: has an automatic ID (`S000001`, `S000002`, ...). A student can register in and drop courses.
- **Course**: has an automatic ID (like `C-D01-01`), credits, assignments, and registered students. It checks that the assignment weights add up to 100, calculates each student's weighted average, generates random scores, and prints a score table.
- **Util**: contains `toTitleCase`, which turns text like `yi wang` into `Yi Wang`.

## Setup
 
1. Install JDK 21 and open the project in IntelliJ IDEA.
2. Install the Lombok plugin and enable annotation processing.
3. Let Maven download the dependencies.

## How to Use
 
1. Download or clone the project from GitHub.
2. Open it in IntelliJ IDEA and wait for Maven to finish loading.
3. Install the Lombok plugin and turn on annotation processing.
4. Create a `Main` class and paste this:
   ```java
   public class Main {
       public static void main(String[] args) {
           Department cs = new Department("Computer Science");
           Course course = new Course("Programming 1", 3, cs);
           course.addAssignment("Assignment01", 50);
           course.addAssignment("Exam01", 50);
 
           Student ethan = new Student("Marius Morosan", Gender.MALE, null, cs);
           ethan.registerCourse(course);
 
           course.generateScores();
           course.displayScores();
       }
   }
   ```
5. Click the green arrow next to `main` to run it.