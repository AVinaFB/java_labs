import ru.bmstu.domain.Person;
import ru.bmstu.domain.Student;
import ru.bmstu.domain.InvalidPhoneNumberException;
import ru.bmstu.service.PersonDemo;

public class Lab3Demo {
    public static void main(String[] args) throws InvalidPhoneNumberException {
        System.out.println("Корректные данные");
        try {
            // Создаем Person с корректным номером
            Person person = new Person("Иван", "Иванов", 20, "8800535353");
            PersonDemo demo1 = new PersonDemo(person);
            demo1.demo();

            System.out.println("\n-----------------------------");

            // Создаем Student с корректным номером
            Student student = new Student("Илья", "Фролов", 23, "87213_9293", "ИУК5-21М", 2);
            PersonDemo demo2 = new PersonDemo(student);
            demo2.demo();

        } catch (InvalidPhoneNumberException e) {
            System.err.println("ОШИБКА: " + e.getMessage());
        }

        // Проверка исключения при создании
        System.out.println("\nНекорректный номер при создании");
        try {
            Person badPerson = new Person("Петр", "Петров", 25, "123");
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Успешно поймано исключение: " + e.getMessage());
        }

        System.out.println("\n=== ТЕСТ 3: Некорректный номер в сеттере ===");
        try {
            Person personForTest = new Person("Анна", "Смирнова", 19);
            personForTest.setPhone("8-800-ABC-35-35");
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Успешно поймано исключение: " + e.getMessage());
        }
    }
}
