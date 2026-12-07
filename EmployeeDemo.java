
class Employee {

    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {

    String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String dept,
                  String subject, int teachingHours) {

        super(id, name, dept);
        this.subject = subject;
        this.teachingHours = teachingHours;
    }

    double calculateSalary() {
        return teachingHours * 500;
    }

    void display() {
        displayDetails();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {

    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String dept,
                     String jobRole, int workingHours) {

        super(id, name, dept);
        this.jobRole = jobRole;
        this.workingHours = workingHours;
    }

    double calculateSalary() {
        return workingHours * 300;
    }

    void display() {
        displayDetails();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class EmployeeDemo {

    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(
            101, "Shalini", "ECE", "Java", 40
        );

        NonTeachingStaff n = new NonTeachingStaff(
            102, "Ravi", "Administration", "Clerk", 40
        );

        System.out.println("Teaching Staff Details");
        t.display();

        System.out.println("\nNon Teaching Staff Details");
        n.display();
    }
}