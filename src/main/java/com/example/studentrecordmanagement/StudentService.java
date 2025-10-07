package com.example.studentrecordmanagement;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void calculateResult(Student student) {
        if (student == null) {
            return;
        }

        int totalMarks = student.getMarks1() + student.getMarks2() + student.getMarks3() + student.getMarks4() + student.getMarks5();
        double percentage = totalMarks / 5.0;
        student.setPercentage(percentage);

        if (percentage >= 60) {
            student.setDivision("First Division");
        } else if (percentage >= 50) {
            student.setDivision("Second Division");
        } else {
            student.setDivision("Fail");
        }
    }
}