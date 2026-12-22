import java.util.*;
import java.time.LocalDate;

public class Faculty {
    public String name;
    // uml "0..*" --> "1"
    public Employee dean;
    // uml "1" *-- "1..*"
    public List<Institute> institutes = new ArrayList<>();
}
