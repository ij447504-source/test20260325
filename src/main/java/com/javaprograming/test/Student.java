package com.javaprograming.test;

import java.util.Arrays;

import org.aspectj.internal.lang.annotation.ajcPrivileged;

public class Student {
    String name;
    int[] scores;

    public Student(String name, int[] scores) { // 학생데이터 생성자
        // 학생 기본생성자
        this.name = name;
        this.scores = scores;
    }

    public double getAverage() {
        return Arrays.stream(scores).average().orElse(0.0);

    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";

        }
    }

}
