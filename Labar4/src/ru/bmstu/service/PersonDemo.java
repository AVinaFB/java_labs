package ru.bmstu.service;

import ru.bmstu.domain.Person;
import ru.bmstu.domain.InvalidPhoneNumberException;

public class PersonDemo {
    private Person person;

    public PersonDemo(Person person){
        this.person = person;
    }

    // Добавляем throws, так как внутри вызывается setPhone()
    public void demo() throws InvalidPhoneNumberException {
        System.out.println("Демонстрирую PersonPrinter: ");
        System.out.println("printFI");
        PersonPrinter.printFI(person); // Убрали лишний src.

        System.out.println("printInfo");
        PersonPrinter.printInfo(person); // Убрали лишний src.

        System.out.println("Демонстрирую StudentDismisser: ");
        StudentDismisser dismiser = new StudentDismisser(); // Убрали лишний src.
        dismiser.dismiss(person);

        System.out.println();
        System.out.println("Сеттеры: ");
        person.setAge(person.getAge() + 1);

        // Этот вызов может выбросить исключение
        person.setPhone("+7-902-396-93-21");

        PersonPrinter.printInfo(person);
    }
}