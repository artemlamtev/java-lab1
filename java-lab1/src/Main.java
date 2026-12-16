// Головний клас програми
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота №1. Варіант 7 ===");
        System.out.println();

        // Створення викладача та групи
        Teacher teacher = new Teacher("Ірина", "Коваленко", 45, "Програмування");
        Group group = new Group("ПІ-21", teacher);

        // Створення студентів і старости
        GroupLeader leader = new GroupLeader("Андрій", "Шевченко", 19, "веде журнал відвідування");
        Student student1 = new Student("Марія", "Бондаренко", 18);
        Student student2 = new Student("Олег", "Мельник", 20);
        Student student3 = new Student("Анна", "Ткаченко", 19);

        // Додавання студентів до групи
        group.addStudent(leader);
        group.addStudent(student1);
        group.addStudent(student2);
        group.addStudent(student3);
        System.out.println();

        // Додавання оцінок
        leader.addGrade(4);
        leader.addGrade(5);
        student1.addGrade(5);
        student1.addGrade(5);
        student2.addGrade(3);
        student2.addGrade(4);
        student3.addGrade(4);

        // Додавання навчальних робіт
        leader.addWork(new StudyWork("Лабораторна робота №1", "Програмування", 5));
        student1.addWork(new StudyWork("Лабораторна робота №1", "Програмування", 5));
        student1.addWork(new StudyWork("Курсова робота", "Бази даних", 4));
        student2.addWork(new StudyWork("Реферат", "Філософія", 4));

        // Видалення студента
        group.removeStudent("Ткаченко");
        group.removeStudent("Іванов");
        System.out.println();

        // Виведення інформації про всіх студентів
        group.printInfo();
        System.out.println();

        // Середній бал кожного студента
        group.printAverageGrades();
        System.out.println();

        // Найкращий студент
        Student best = group.findBestStudent();
        if (best != null) {
            System.out.printf("Найкращий студент: %s, середній бал: %.2f%n",
                    best.getFullName(), best.calculateAverage());
        }
        System.out.println();

        // Математична задача №1: сума елементів масиву цілих чисел
        System.out.println("=== Математична задача №1 ===");
        int[] numbers = {5, 12, -3, 8, 20, 7};
        System.out.print("Масив: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        int sum = student1.calculateSum(numbers);
        System.out.println("Сума елементів масиву: " + sum);
    }
}
