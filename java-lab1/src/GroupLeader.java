// Класс старосты (3-й уровень иерархии: Person -> Student -> GroupLeader)
public class GroupLeader extends Student {

    private String duties;

    public GroupLeader(String firstName, String lastName, int age, String duties) {
        super(firstName, lastName, age);
        this.duties = duties;
    }

    public String getDuties() {
        return duties;
    }

    @Override
    public void printInfo() {
        System.out.println("[Староста группы] Обязанности: " + duties);
        super.printInfo();
    }
}
