package com.school.students;

import com.school.staff.Teacher;

public class Student {
    public void viewPublicTeacherInfo() {
        Teacher teacher = new Teacher();

        System.out.println("\n--- Student's View (Different Package) ---");
        System.out.println("Teacher's Name: " + teacher.publicName);
        // System.out.println(teacher.protectedSubject);
        // System.out.println(teacher.defaultLockerId);
        // System.out.println(teacher.privateSalary);
    }
}
