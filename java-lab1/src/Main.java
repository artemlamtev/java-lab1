// Главный класс программы
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Лабораторная работа. Вариант 7 ===");
        System.out.println();

        // Создание преподавателя и группы
        Teacher teacher = new Teacher("Ирина", "Коваленко", 45, "Программирование");
        Group group = new Group("ПИ-21", teacher);

        // Создание студентов и старосты
        GroupLeader leader = new GroupLeader("Андрей", "Шевченко", 19, "ведёт журнал посещаемости");
        Student student1 = new Student("Мария", "Бондаренко", 18);
        Student student2 = new Student("Олег", "Мельник", 20);
        Student student3 = new Student("Анна", "Ткаченко", 19);

        // Добавление студентов в группу
        group.addStudent(leader);
        group.addStudent(student1);
        group.addStudent(student2);
        group.addStudent(student3);
        System.out.println();

        // Добавление оценок
        leader.addGrade(4);
        leader.addGrade(5);
        student1.addGrade(5);
        student1.addGrade(5);
        student2.addGrade(3);
        student2.addGrade(4);
        student3.addGrade(4);

        // Добавление учебных работ
        leader.addWork(new StudyWork("Лабораторная работа №1", "Программирование", 5));
        student1.addWork(new StudyWork("Лабораторная работа №1", "Программирование", 5));
        student1.addWork(new StudyWork("Курсовая работа", "Базы данных", 4));
        student2.addWork(new StudyWork("Реферат", "Философия", 4));

        // Удаление студента
        group.removeStudent("Ткаченко");
        group.removeStudent("Иванов");
        System.out.println();

        // Вывод информации обо всех студентах
        group.printInfo();
        System.out.println();

        // Средний балл каждого студента
        group.printAverageGrades();
        System.out.println();

        // Лучший студент
        Student best = group.findBestStudent();
        if (best != null) {
            System.out.printf("Лучший студент: %s, средний балл: %.2f%n",
                    best.getFullName(), best.calculateAverage());
        }
        System.out.println();

        // Математическая задача №1: сумма элементов массива целых чисел
        System.out.println("=== Математическая задача №1 ===");
        int[] numbers = {5, 12, -3, 8, 20, 7};
        System.out.print("Массив: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();
        int sum = student1.calculateSum(numbers);
        System.out.println("Сумма элементов массива: " + sum);
    }
}
