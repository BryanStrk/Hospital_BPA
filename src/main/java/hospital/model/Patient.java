package hospital.model;

import hospital.interfaces.HospitalProcess;

public abstract class Patient extends Character implements HospitalProcess {
    private String diagnosis;

    public Patient() {
    }

    public Patient(String id, String name, int age, String diagnosis) {
        super(id, name, age);
        this.diagnosis = diagnosis;
    }

    @Override
    public void showInfo() {
        System.out.println("Patient -> " + toString());
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return super.toString() + ", diagnosis='" + diagnosis + "'";
    }
}