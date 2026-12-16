// Класс учебной работы (лабораторная, курсовая и т.д.)
public class StudyWork implements Printable {

    private String title;
    private String subject;
    private int grade;

    public StudyWork(String title, String subject, int grade) {
        this.title = title;
        this.subject = subject;
        this.grade = grade;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public void printInfo() {
        System.out.println("    Работа: \"" + title + "\" (" + subject + "), оценка: " + grade);
    }
}
