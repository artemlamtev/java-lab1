import java.util.ArrayList;

// Клас студента (2-й рівень ієрархії: Person -> Student)
public class Student extends Person implements Calculatable {

    private ArrayList<Integer> grades = new ArrayList<>();
    private ArrayList<StudyWork> works = new ArrayList<>();

    public Student(String firstName, String lastName, int age) {
        super(firstName, lastName, age);
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    // Під час додавання роботи її оцінка теж потрапляє до списку оцінок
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

    // Математична задача №1: сума елементів масиву
    @Override
    public int calculateSum(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }

    // Середній бал рахується через суму елементів масиву оцінок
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
        System.out.println("Студент: " + getFullName() + ", вік: " + age);
        System.out.println("  Оцінки: " + grades);
        System.out.printf("  Середній бал: %.2f%n", calculateAverage());
        if (works.isEmpty()) {
            System.out.println("  Навчальних робіт немає");
        } else {
            System.out.println("  Навчальні роботи:");
            for (StudyWork work : works) {
                work.printInfo();
            }
        }
    }
}
