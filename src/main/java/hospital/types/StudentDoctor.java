package hospital.types;

import hospital.model.Doctor;

public class StudentDoctor extends Doctor {
    private int workHoursPerWeek;
    private int studyHoursPerWeek;
    private String currentCourse;

    public StudentDoctor() {
    }

    public StudentDoctor(String id, String name, int age, String department,
                         int workHoursPerWeek, int studyHoursPerWeek, String currentCourse) {
        super(id, name, age, department);
        this.workHoursPerWeek = workHoursPerWeek;
        this.studyHoursPerWeek = studyHoursPerWeek;
        this.currentCourse = currentCourse;
    }

    @Override
    public void workHoursPerWeek() {
        System.out.println(getName() + " works " + workHoursPerWeek + " hours per week.");
    }

    public void studyHoursPerWeek() {
        System.out.println(getName() + " studies " + studyHoursPerWeek + " hours per week.");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " is eating during a break.");
    }

    public void currentCourse() {
        System.out.println(getName() + " current course: " + currentCourse);
    }

    @Override
    public void showInfo() {
        System.out.println("Student Doctor -> " + toString());
    }

    public int getWorkHoursPerWeekValue() {
        return workHoursPerWeek;
    }

    public void setWorkHoursPerWeekValue(int workHoursPerWeek) {
        this.workHoursPerWeek = workHoursPerWeek;
    }

    public int getStudyHoursPerWeek() {
        return studyHoursPerWeek;
    }

    public void setStudyHoursPerWeek(int studyHoursPerWeek) {
        this.studyHoursPerWeek = studyHoursPerWeek;
    }

    public String getCurrentCourse() {
        return currentCourse;
    }

    public void setCurrentCourse(String currentCourse) {
        this.currentCourse = currentCourse;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", workHoursPerWeek=" + workHoursPerWeek +
                ", studyHoursPerWeek=" + studyHoursPerWeek +
                ", currentCourse='" + currentCourse + "'";
    }
}