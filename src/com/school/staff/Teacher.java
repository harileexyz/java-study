package com.school.staff;

public class Teacher {
    public String publicName = "Mr. Sharma";
    protected String protectedSubject = "Computer Science";
    String defaultLockerId = "STAFF-LOCKER-101";
    private double privateSalary = 75000.0;

    public void displayInternalInfo() {
        System.out.println("--- Teacher's Internal View ---");
        System.out.println("Name: " + this.publicName);
        System.out.println("Subject: " + this.protectedSubject);
        System.out.println("Locker ID: " + this.defaultLockerId);
        System.out.println("Salary: " + this.privateSalary);
    }
}
