import java.util.*;
import java.time.LocalDate;

public class Researcher extends Employee {
    public String area;
    // uml "0..*" --> "1..*"
    public List<Institute> institutes = new ArrayList<>();
    // uml "0..*" --> "0..*"
    public Map<Project, Integer> projectHours = new HashMap<>();
    // uml "0..*" --> "0..*"
    public List<Course> courses = new ArrayList<>();
    public boolean assignCourse(Course course) {
        throw new UnsupportedOperationException();
    }
}
