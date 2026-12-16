import java.util.ArrayList;

// Класс учебной группы
public class Group implements Printable {

    private String name;
    private Teacher curator;
    private ArrayList<Student> students = new ArrayList<>();

    public Group(String name, Teacher curator) {
        this.name = name;
        this.curator = curator;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Добавлен студент: " + student.getFullName());
    }

    // Удаление студента по фамилии
    public void removeStudent(String lastName) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getLastName().equals(lastName)) {
                System.out.println("Удалён студент: " + students.get(i).getFullName());
                students.remove(i);
                return;
            }
        }
        System.out.println("Студент с фамилией " + lastName + " не найден");
    }

    public Student findStudent(String lastName) {
        for (Student student : students) {
            if (student.getLastName().equals(lastName)) {
                return student;
            }
        }
        return null;
    }

    // Поиск студента с самым высоким средним баллом
    public Student findBestStudent() {
        if (students.isEmpty()) {
            return null;
        }
        Student best = students.get(0);
        for (Student student : students) {
            if (student.calculateAverage() > best.calculateAverage()) {
                best = student;
            }
        }
        return best;
    }

    public void printAverageGrades() {
        System.out.println("Средний балл каждого студента:");
        for (Student student : students) {
            System.out.printf("  %s: %.2f%n", student.getFullName(), student.calculateAverage());
        }
    }

    @Override
    public void printInfo() {
        System.out.println("Группа: " + name);
        curator.printInfo();
        System.out.println("Количество студентов: " + students.size());
        System.out.println("--------------------------------------------");
        for (Student student : students) {
            student.printInfo();
            System.out.println("--------------------------------------------");
        }
    }
}
