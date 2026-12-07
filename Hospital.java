
import java.util.ArrayList;

class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Doctor extends Person {

    String specialization;

    Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }
}

class Patient extends Person {

    int patientId;

    Patient(String name, int age, int patientId) {
        super(name, age);
        this.patientId = patientId;
    }
}

class Appointment {

    Doctor doctor;
    Patient patient;
    String date;
    double consultationFee;

    Appointment(Doctor doctor, Patient patient,
                String date, double fee) {

        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.consultationFee = fee;
    }

    void display() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Specialization: " + doctor.specialization);
        System.out.println("Patient: " + patient.name);
        System.out.println("Appointment Date: " + date);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

public class Hospital {

    public static void main(String[] args) {

        Doctor d1 = new Doctor("Dr. Kumar", 40, "Cardiology");

        Patient p1 = new Patient("Shalini", 21, 101);

        ArrayList<String> bookedSlots = new ArrayList<>();

        String slot = d1.name + "-10-12-2026";

        if (!bookedSlots.contains(slot)) {

            Appointment a1 = new Appointment(
                d1, p1, "10-12-2026", 500
            );

            bookedSlots.add(slot);

            a1.display();

        } else {
            System.out.println("Appointment slot unavailable");
        }

        Patient p2 = new Patient("Ravi", 25, 102);

        String secondSlot = d1.name + "-10-12-2026";

        if (!bookedSlots.contains(secondSlot)) {
            Appointment a2 = new Appointment(
                d1, p2, "10-12-2026", 500
            );
            bookedSlots.add(secondSlot);
            a2.display();
        } else {
            System.out.println("Appointment slot unavailable");
        }
    }
}