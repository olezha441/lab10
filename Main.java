import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("Course name: ");
        Course course = new Course();
        course.name = new Scanner(System.in).nextLine();
        course.id = 101;
        course.weeklyHours = 4;
        Institute department = new Institute();
        department.name = "Software Engineering";
        department.address = "Room 301";
        Administrator dean = new Administrator();
        dean.name = "Anna";
        dean.socialId = "A01";
        dean.email = "a@example.org";
        dean.position = "Dean";
        Faculty faculty = new Faculty();
        faculty.name = "Computer Science";
        faculty.dean = dean;
        faculty.institutes.add(department);
        Researcher teacher = new Researcher();
        teacher.name = "Ivan";
        teacher.socialId = "R02";
        teacher.email = "i@example.org";
        teacher.area = "UML";
        teacher.institutes.add(department);
        teacher.courses.add(course);
        Project project = new Project();
        project.name = "Atlas";
        project.start = LocalDate.of(2026, 1, 1);
        project.end = LocalDate.of(2026, 12, 31);
        teacher.projectHours.put(project, 32);
        University university = new University();
        university.name = "VSU";
        university.faculties.add(faculty);
        university.employees.add(dean);
        university.employees.add(teacher);
        if (university.employeeCount() != 2 || !university.employees.contains(faculty.dean)
                || !teacher.institutes.contains(faculty.institutes.get(0))
                || teacher.projectHours.get(project) != 32 || !teacher.courses.contains(course))
            throw new IllegalStateException("Broken association");
        System.out.println(university.name + " / " + faculty.name + " / " + department.name);
        System.out.println("Employees: " + university.employeeCount() + ", dean: " + dean.name);
        System.out.println("Lecturer: " + teacher.name + ", course: " + course.name);
        System.out.println("Hours per week: " + course.weeklyHours);
        System.out.println("Project: " + project.name + ", hours: " + teacher.projectHours.get(project));
        System.out.println("OK");
    }
}
