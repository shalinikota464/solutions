
import java.util.ArrayList;

class Employee {

    private int employeeId;
    private String employeeName;

    Employee(int id, String name) {
        this.employeeId = id;
        this.employeeName = name;
    }

    int getEmployeeId() {
        return employeeId;
    }

    String getEmployeeName() {
        return employeeName;
    }
}

class Project {

    String projectName;
    int duration;
    String status;

    Project(String name, int duration, String status) {
        this.projectName = name;
        this.duration = duration;
        this.status = status;
    }
}

class Team {

    ArrayList<Employee> members = new ArrayList<>();

    void addEmployee(Employee employee) {

        for (Employee e : members) {

            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee already allocated");
                return;
            }
        }

        members.add(employee);

        System.out.println(employee.getEmployeeName()
            + " allocated successfully");
    }

    void displayTeam() {

        System.out.println("\nTeam Members:");

        for (Employee e : members) {
            System.out.println(
                e.getEmployeeId() + " - " + e.getEmployeeName()
            );
        }
    }
}

class ProjectManager extends Employee {

    Project project;
    Team team;

    ProjectManager(int id, String name, Project project) {
        super(id, name);
        this.project = project;
        this.team = new Team();
    }

    void allocateEmployee(Employee employee) {
        team.addEmployee(employee);
    }

    void displayProjectReport() {

        System.out.println("\nProject Allocation Report");

        System.out.println("Manager: " + getEmployeeName());
        System.out.println("Project: " + project.projectName);
        System.out.println("Duration: " + project.duration + " months");
        System.out.println("Status: " + project.status);

        team.displayTeam();
    }
}

public class ProjectManagerDemo {

    public static void main(String[] args) {

        Project p1 = new Project(
            "Student Management System", 3, "In Progress"
        );

        ProjectManager manager = new ProjectManager(
            101, "Shalini", p1
        );

        Employee e1 = new Employee(102, "Ravi");
        Employee e2 = new Employee(103, "Kumar");
        Employee e3 = new Employee(104, "Priya");

        manager.allocateEmployee(e1);
        manager.allocateEmployee(e2);
        manager.allocateEmployee(e3);

        manager.allocateEmployee(e1);

        manager.displayProjectReport();
    }
}