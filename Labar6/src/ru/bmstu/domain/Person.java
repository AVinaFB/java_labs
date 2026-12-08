package ru.bmstu.domain;

public class Person {
    private String firstName;
    private String secondName;
    private int age;
    private String phone;

    public Person(String firstName, String secondName, int age){
        this.age = age;
        this.firstName = firstName;
        this.secondName = secondName;
        this.phone = "";
    }

    public Person(String firstName, String secondName, int age, String phone)
            throws InvalidPhoneNumberException {
        this(firstName, secondName, age);
        setPhone(phone);
    }

    public String getFirstName() { return firstName; }
    public String getSecondName() { return secondName; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }

    public void setAge(int age) { this.age = age; }

    public void setPhone(String phone) throws InvalidPhoneNumberException {
        if (phone == null) {
            throw new InvalidPhoneNumberException("Телефон не может быть null");
        }

        // Исправлено: replaceAll для работы с регулярным выражением
        String cleaned = phone.replaceAll("[\\s\\-()+.]", "");

        if (!cleaned.matches("\\d+")) {
            throw new InvalidPhoneNumberException("Телефон содержит недопустимые символы: " + phone);
        }

        // Исправлено: length() вместо lenght()
        if (cleaned.length() < 5 || cleaned.length() > 15) {
            throw new InvalidPhoneNumberException("Некорректная длина телефонного номера: " + phone);
        }

        // Лучше сохранять очищенный номер
        this.phone = cleaned;
    }
}