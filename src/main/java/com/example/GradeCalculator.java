package com.example;

public class GradeCalculator {

    public String calculate(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("คะแนนต้องอยู่ระหว่าง 0 ถึง 100: " + score);
        }
        if (score >= 80) {
            return "A";
        }
        if (score >= 70) {
            return "B";
        }
        if (score >= 60) {
            return "C";
        }
        if (score >= 50) {
            return "D";
        }
        return "F";
    }
}