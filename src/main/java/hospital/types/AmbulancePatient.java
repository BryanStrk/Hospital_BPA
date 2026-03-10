package hospital.types;

import hospital.model.Patient;

public class AmbulancePatient extends Patient {
    private String rehabilitationType;

    public AmbulancePatient() {
    }

    public AmbulancePatient(String id, String name, int age, String diagnosis, String rehabilitationType) {
        super(id, name, age, diagnosis);
        this.rehabilitationType = rehabilitationType;
    }

    @Override
    public void admission() {
        System.out.println(getName() + " has been admitted by ambulance.");
    }

    public void operation() {
        System.out.println(getName() + " is undergoing surgery.");
    }

    @Override
    public void room() {
        System.out.println(getName() + " has been assigned an emergency recovery room.");
    }

    @Override
    public void treatment() {
        System.out.println(getName() + " is receiving intensive treatment.");
    }

    public void rehabilitation() {
        System.out.println(getName() + " starts rehabilitation: " + rehabilitationType);
    }

    @Override
    public void discharge() {
        System.out.println(getName() + " has been discharged after emergency care.");
    }

    @Override
    public void showInfo() {
        System.out.println("Ambulance Patient -> " + toString());
    }

    public String getRehabilitationType() {
        return rehabilitationType;
    }

    public void setRehabilitationType(String rehabilitationType) {
        this.rehabilitationType = rehabilitationType;
    }

    @Override
    public String toString() {
        return super.toString() + ", rehabilitationType='" + rehabilitationType + "'";
    }
}