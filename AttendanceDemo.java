
abstract class Attendance {

    String employeeName;

    Attendance(String employeeName) {
        this.employeeName = employeeName;
    }

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Working Hours: " + calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {

    double loginTime;
    double logoutTime;

    OfficeAttendance(String name, double login, double logout) {
        super(name);
        this.loginTime = login;
        this.logoutTime = logout;
    }

    double calculateWorkingHours() {
        return logoutTime - loginTime;
    }
}

class RemoteAttendance extends Attendance {

    double morningHours;
    double eveningHours;

    RemoteAttendance(String name, double morning, double evening) {
        super(name);
        this.morningHours = morning;
        this.eveningHours = evening;
    }

    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

public class AttendanceDemo {

    public static void main(String[] args) {

        Attendance a1 = new OfficeAttendance(
            "Shalini", 9, 17
        );

        Attendance a2 = new RemoteAttendance(
            "Ravi", 4, 3.5
        );

        System.out.println("Office Attendance");
        a1.displayAttendance();

        System.out.println("\nRemote Attendance");
        a2.displayAttendance();
    }
}