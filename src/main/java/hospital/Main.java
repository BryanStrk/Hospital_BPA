package hospital;

import hospital.model.Doctor;
import hospital.model.Patient;
import hospital.types.AmbulancePatient;
import hospital.types.ConsultationPatient;
import hospital.types.SpecialistDoctor;
import hospital.types.StudentDoctor;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        ConsultationPatient cp1 = new ConsultationPatient("P001", "Laura", 28, "Flu", "2026-03-20");
        ConsultationPatient cp2 = new ConsultationPatient("P002", "Carlos", 35, "Back pain", "2026-03-25");

        AmbulancePatient ap1 = new AmbulancePatient("P003", "Marta", 41, "Fracture", "Physical therapy");
        AmbulancePatient ap2 = new AmbulancePatient("P004", "Jorge", 50, "Heart problem", "Cardiac rehabilitation");

        SpecialistDoctor sd1 = new SpecialistDoctor("D001", "Dr. Smith", 45, "Cardiology", 40, 30, "Cardiology");
        SpecialistDoctor sd2 = new SpecialistDoctor("D002", "Dr. Brown", 50, "Traumatology", 38, 25, "Traumatology");

        StudentDoctor st1 = new StudentDoctor("D003", "Anna", 26, "General Medicine", 20, 15, "Residency Year 1");
        StudentDoctor st2 = new StudentDoctor("D004", "David", 27, "Emergency", 22, 18, "Residency Year 2");

        List<Patient> patients = new ArrayList<>();
        patients.add(cp1);
        patients.add(cp2);
        patients.add(ap1);
        patients.add(ap2);

        List<Doctor> doctors = new ArrayList<>();
        doctors.add(sd1);
        doctors.add(sd2);
        doctors.add(st1);
        doctors.add(st2);

        System.out.println("=== PATIENTS ===");
        for (Patient patient : patients) {
            patient.showInfo();
        }

        System.out.println("\n=== DOCTORS ===");
        for (Doctor doctor : doctors) {
            doctor.showInfo();
        }

        System.out.println("\n=== CONSULTATION PATIENT PROCESS ===");
        cp1.admission();
        cp1.nurseControl();
        cp1.room();
        cp1.treatment();
        cp1.nextAppointment();
        cp1.discharge();

        System.out.println("\n=== AMBULANCE PATIENT PROCESS ===");
        ap1.admission();
        ap1.operation();
        ap1.room();
        ap1.treatment();
        ap1.rehabilitation();
        ap1.discharge();

        System.out.println("\n=== SPECIALIST DOCTOR TASKS ===");
        sd1.workHoursPerWeek();
        sd1.eat();
        sd1.vacation();
        sd1.specialty();

        System.out.println("\n=== STUDENT DOCTOR TASKS ===");
        st1.workHoursPerWeek();
        st1.studyHoursPerWeek();
        st1.eat();
        st1.currentCourse();
    }
}