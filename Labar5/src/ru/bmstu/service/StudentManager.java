package ru.bmstu.service;
import ru.bmstu.domain.Student;
import java.util.ArrayList;
import java.util.List;


public class StudentManager {

    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        if (student == null)
            throw new IllegalArgumentException("student не может быть null");
        students.add(student);
    }

    public Student findByName(String name) {
        if (name == null) return null;
        for (Student s : students) {
            if (s.getFirstName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public List<Student> findByAverageGrade(double minAverage) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getAverageGrade() > minAverage) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean removeStudent(String name) {
        if (name == null) return false;
        // удаляем всех с таким именем — или только первого, см. примечание
        return students.removeIf(s -> s.getFirstName().equalsIgnoreCase(name));
    }

    public List<Student> getStudents() {
        return List.copyOf(students);
    }
}
