package hospital.types;

import hospital.model.Patient;

public class ConsultationPatient extends Patient {
    private String nextAppointmentDate;

    public ConsultationPatient() {
    }

    public ConsultationPatient(String id, String name, int age, String diagnosis, String nextAppointmentDate) {
        super(id, name, age, diagnosis);
        this.nextAppointmentDate = nextAppointmentDate;
    }

    @Override
    public void admission() {
        System.out.println(getName() + " has been admitted through consultation.");
    }

    public void nurseControl() {
        System.out.println(getName() + " is under nurse control.");
    }

    @Override
    public void room() {
        System.out.println(getName() + " has been assigned a room.");
    }

    @Override
    public void treatment() {
        System.out.println(getName() + " is receiving treatment.");
    }

    public void nextAppointment() {
        System.out.println(getName() + " next appointment: " + nextAppointmentDate);
    }

    @Override
    public void discharge() {
        System.out.println(getName() + " has been discharged.");
    }

    @Override
    public void showInfo() {
        System.out.println("Consultation Patient -> " + toString());
    }

    public String getNextAppointmentDate() {
        return nextAppointmentDate;
    }

    public void setNextAppointmentDate(String nextAppointmentDate) {
        this.nextAppointmentDate = nextAppointmentDate;
    }

    @Override
    public String toString() {
        return super.toString() + ", nextAppointmentDate='" + nextAppointmentDate + "'";
    }
}