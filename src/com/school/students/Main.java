package com.school.students;

import com.school.staff.Principal;
import com.school.staff.Teacher;

public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.displayInternalInfo();

        Principal principal = new Principal();
        principal.checkTeacherStatus();

        Student student = new Student();
        student.viewPublicTeacherInfo();
    }
}
