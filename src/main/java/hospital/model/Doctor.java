package hospital.model;

import hospital.interfaces.DoctorDuties;

public abstract class Doctor extends Character implements DoctorDuties {
    private String department;

    public Doctor() {
    }

    public Doctor(String id, String name, int age, String department) {
        super(id, name, age);
        this.department = department;
    }

    @Override
    public void showInfo() {
        System.out.println("Doctor -> " + toString());
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return super.toString() + ", department='" + department + "'";
    }
}