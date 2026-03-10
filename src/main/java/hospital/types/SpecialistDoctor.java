package hospital.types;

import hospital.model.Doctor;

public class SpecialistDoctor extends Doctor {
    private int workHoursPerWeek;
    private int vacationDays;
    private String specialty;

    public SpecialistDoctor() {
    }

    public SpecialistDoctor(String id, String name, int age, String department,
                            int workHoursPerWeek, int vacationDays, String specialty) {
        super(id, name, age, department);
        this.workHoursPerWeek = workHoursPerWeek;
        this.vacationDays = vacationDays;
        this.specialty = specialty;
    }

    @Override
    public void workHoursPerWeek() {
        System.out.println(getName() + " works " + workHoursPerWeek + " hours per week.");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is having a meal break.");
    }

    public void vacation() {
        System.out.println(getName() + " has " + vacationDays + " vacation days.");
    }

    public void specialty() {
        System.out.println(getName() + " specialty: " + specialty);
    }

    @Override
    public void showInfo() {
        System.out.println("Specialist Doctor -> " + toString());
    }

    public int getWorkHoursPerWeekValue() {
        return workHoursPerWeek;
    }

    public void setWorkHoursPerWeekValue(int workHoursPerWeek) {
        this.workHoursPerWeek = workHoursPerWeek;
    }

    public int getVacationDays() {
        return vacationDays;
    }

    public void setVacationDays(int vacationDays) {
        this.vacationDays = vacationDays;
    }

    public String getSpecialtyValue() {
        return specialty;
    }

    public void setSpecialtyValue(String specialty) {
        this.specialty = specialty;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", workHoursPerWeek=" + workHoursPerWeek +
                ", vacationDays=" + vacationDays +
                ", specialty='" + specialty + "'";
    }
}