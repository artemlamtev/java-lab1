// Клас старости (3-й рівень ієрархії: Person -> Student -> GroupLeader)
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
        System.out.println("[Староста групи] Обов'язки: " + duties);
        super.printInfo();
    }
}
