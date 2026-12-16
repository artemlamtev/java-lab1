import java.util.ArrayList;

// Класс студента (2-й уровень иерархии: Person -> Student)
public class Student extends Person implements Calculatable {

    private ArrayList<Integer> grades = new ArrayList<>();
    private ArrayList<StudyWork> works = new ArrayList<>();

    public Student(String firstName, String lastName, int age) {
        super(firstName, lastName, age);
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    // При добавлении работы её оценка тоже попадает в список оценок
    public void addWork(StudyWork work) {
        works.add(work);
        grades.add(work.getGrade());
    }

    public ArrayList<Integer> getGrades() {
        return grades;
    }

    public ArrayList<StudyWork> getWorks() {
        return works;
    }

    // Математическая задача №1: сумма элементов массива
    @Override
    public int calculateSum(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }

    // Средний балл считается через сумму элементов массива оценок
    @Override
    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        int[] gradesArray = new int[grades.size()];
        for (int i = 0; i < grades.size(); i++) {
            gradesArray[i] = grades.get(i);
        }
        return (double) calculateSum(gradesArray) / gradesArray.length;
    }

    @Override
    public void printInfo() {
        System.out.println("Студент: " + getFullName() + ", возраст: " + age);
        System.out.println("  Оценки: " + grades);
        System.out.printf("  Средний балл: %.2f%n", calculateAverage());
        if (works.isEmpty()) {
            System.out.println("  Учебных работ нет");
        } else {
            System.out.println("  Учебные работы:");
            for (StudyWork work : works) {
                work.printInfo();
            }
        }
    }
}
