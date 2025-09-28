package com.school.staff;

public class Principal {
    public void checkTeacherStatus() {
        Teacher teacher = new Teacher();

        System.out.println("\n--- Principal's View (Same Package) ---");
        System.out.println("Teacher's Name: " + teacher.publicName);
        System.out.println("Teacher's Subject: " + teacher.protectedSubject);
        System.out.println("Teacher's Locker: " + teacher.defaultLockerId);
        // System.out.println("Teacher's Salary: " + teacher.privateSalary);
    }
}
