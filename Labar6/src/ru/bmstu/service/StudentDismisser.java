package ru.bmstu.service;
import ru.bmstu.domain.Person;
import ru.bmstu.domain.Student;

public class StudentDismisser implements Dismissable {
    @Override
    public void dismiss(Person p){
        System.out.println("Отчислен студент: ");
        System.out.println("Имя: "+ p.getFirstName());
        System.out.println("Фамилия: "+p.getSecondName());
        if(p instanceof Student s){
            System.out.println("Группа: "+s.getGroup());
            System.out.println("Курс: "+s.getCourse());
        } else {
            System.out.println("Это не студент!");
        }
    }
}
