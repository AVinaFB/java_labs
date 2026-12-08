package ru.bmstu.service;

import ru.bmstu.domain.Person;

public class PersonPrinter {
    public static void printFI(Person p){
        System.out.println(p.getFirstName()+ " "+ p.getSecondName());
    }
    public static void printInfo(Person p){
        System.out.println("Имя: "+ p.getFirstName()+'\n'+"Фамилия: "+p.getSecondName()+'\n'+"Возраст: "+p.getAge()+'\n'+"Номер телефона: "+p.getPhone());
    }
}
