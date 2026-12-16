// Класс преподавателя (наследник Person)
public class Teacher extends Person {

    private String subject;

    public Teacher(String firstName, String lastName, int age, String subject) {
        super(firstName, lastName, age);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void printInfo() {
        System.out.println("Преподаватель: " + getFullName() + ", возраст: " + age + ", предмет: " + subject);
    }
}
