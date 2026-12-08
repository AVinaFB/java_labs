package ru.bmstu.service;
import ru.bmstu.domain.Person;
import ru.bmstu.domain.Student;

public interface Dismissable {
    default void dismiss(Person p){
        System.out.println("Отчислен: "+p.getFirstName()+" "+p.getSecondName());
        if (p instanceof Student s){
            System.out.println(", группа: "+s.getGroup());
        } else {System.out.println();}
    }
}
