// Базовий клас людини (1-й рівень ієрархії)
public class Person implements Printable {

    protected String firstName;
    protected String lastName;
    protected int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public void printInfo() {
        System.out.println("Людина: " + getFullName() + ", вік: " + age);
    }
}
