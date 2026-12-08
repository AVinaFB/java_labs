ЛР №6 — Spring Boot, REST, AOP, Swagger

1. Распакуйте ZIP и откройте Labar6/pom.xml как Maven-проект в IntelliJ IDEA.
2. Выберите JDK 17 или 21. Дождитесь загрузки зависимостей Maven (нужен интернет).
3. Запустите src/ru/bmstu/web/Lab6Application.java. Либо в терминале с Maven:
   mvn spring-boot:run
4. Откройте в браузере http://localhost:8080/swagger-ui/index.html
   Документация OpenAPI (JSON): http://localhost:8080/v3/api-docs
5. В Swagger нажмите нужный метод, Try it out, затем Execute.

Два контроллера: /api/products и /api/employees.
В каждом: GET — все объекты, GET /{id} — один, POST — создать,
PUT /{id} — заменить данные, DELETE /{id} — удалить.
Начальные демонстрационные объекты имеют id=1. POST сам назначает новый id.
При отсутствии id возвращается HTTP 404. Успешные POST/DELETE — 201/204.
PUT передаёт все поля объекта. Данные хранятся в ArrayList: после перезапуска сбрасываются.

Тело POST/PUT для товара:
{"name":"Мышь","price":75,"quantity":10}

Тело POST/PUT для сотрудника:
{"name":"Пётр","age":24,"department":"IT","salary":65000}

Пример проверки: GET /api/products -> POST -> GET с новым id -> PUT с тем же id
-> DELETE с тем же id -> GET с удалённым id (404). Аналогично для /api/employees.
Смотрите в консоли входные параметры, результат и время от LoggingAspect.
Для DELETE результат аспекта null, так как метод возвращает void.

Product: конструкторы, геттеры, сеттеры написаны вручную.
Employee: Lombok @Data, @NoArgsConstructor, @AllArgsConstructor.
Старый конструктор Employee оставлен для совместимости с ЛР4.
Если IDEA подсвечивает методы Lombok, проверьте поддержку Lombok и включите
Settings -> Build, Execution, Deployment -> Compiler -> Annotation Processors
-> Enable annotation processing.

Предыдущие лабораторные сохранены: Lab3Demo, Lab4Demo и Main (ЛР5).
Для Spring Boot запускайте именно Lab6Application, а не Main.
