package ru.bmstu.service;
import java.util.Map;
import ru.bmstu.domain.Student;

public class StudentPrinter {
    public static void printFI(Student s){
        System.out.println(s.getFirstName()+ " "+ s.getSecondName());
    }
    public static void printInfo(Student s){
        System.out.println("Имя: "+ s.getFirstName()+'\n'+
                "Фамилия: "+s.getSecondName()+'\n'+
                "Возраст: "+s.getAge()+'\n'+
                "Номер телефона: "+s.getPhone()+'\n'+
                "Курс: "+s.getCourse()+'\n'+
                "Учебная группа: "+s.getGroup()+'\n'+
                "Дисциплина: "+formatSubjects(s));
    }
    private static String formatSubjects(Student s) {
        Map<String, Integer> subjects = s.getSubjects();
        if (subjects.isEmpty()) {
            return "нет";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : subjects.entrySet()) {
            sb.append('\n')
                    .append("  - ").append(e.getKey())
                    .append(": ").append(e.getValue());
        }
        return sb.toString();
    }
}
