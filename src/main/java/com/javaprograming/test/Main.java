package com.javaprograming.test;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> student = new ArrayList<>();

        int[] hongScores = { 85, 90, 70 }; // 홍길동 점수
        Student hong = new Student("홍길동", hongScores);
        student.add(hong);

        int[] jangScores = { 100, 80, 95 };
        Student jang = new Student("장보고", jangScores);
        student.add(jang);

        int[] limScores = { 60, 75, 80 };
        Student lim = new Student("임꺽정", limScores);
        student.add(lim);

        List<Student> newlist = student.stream()
                .filter(s -> s.getAverage() >= 80)
                .toList();

        for (Student s : newlist) {
            System.out.println("이름: " + s.name + String.format("%.1f", s.getAverage()) + s.getGrade());
        }
    }

}
