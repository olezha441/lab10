import java.util.*;
import java.time.LocalDate;

public class University {
    public String name;
    // uml "1" *-- "1..*"
    public List<Faculty> faculties = new ArrayList<>();
    // uml "1" o-- "0..*"
    public List<Employee> employees = new ArrayList<>();
    public int employeeCount() {
        return employees.size();
    }
}
