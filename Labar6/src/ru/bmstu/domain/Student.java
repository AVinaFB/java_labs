package ru.bmstu.domain;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class Student extends Person {
    public String group;
    public int course;

    private final SortedMap<String, Integer> subjects =
            new TreeMap<>(Comparator.reverseOrder());

    public Student(String firstName, String secondName, int age, String phone,
                   String group, int course) throws InvalidPhoneNumberException {
        super(firstName, secondName, age, phone);
        this.course = course;
        this.group = group;
    }

    public String getGroup() { return group; }
    public int getCourse()   { return course; }

    public void setGroup(String group)  { this.group = group; }
    public void setCourse(int course)   { this.course = course; }

    /** Только для чтения, чтобы снаружи нельзя было сломать порядок. */
    public SortedMap<String, Integer> getSubjects() {
        return Collections.unmodifiableSortedMap(subjects);
    }

    /** Добавить/обновить дисциплину. Порядок восстанавливается автоматически. */
    public void addSubject(String name, int grade) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название дисциплины не может быть пустым");
        if (grade < 0 || grade > 100)
            throw new IllegalArgumentException("Оценка должна быть от 0 до 100");
        subjects.put(name, grade);
    }

    public void removeSubject(String name) {
        subjects.remove(name);
    }
    public double getAverageGrade() {
        if (subjects.isEmpty()) return 0.0;
        int sum = 0;
        for (int grade : subjects.values()) sum += grade;
        return (double) sum / subjects.size();
    }

    @Override
    public String toString() {
        return "Student{" + getFirstName() + " " + getSecondName()
                + ", group='" + group + '\''
                + ", course=" + course
                + ", subjects=" + subjects + "}";
    }
}
