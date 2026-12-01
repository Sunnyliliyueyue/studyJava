package class07.worker;

public class newWorking {
    public static void main() {
        Worker person = new Worker();
        person.name = "John";
        person.age = 30;
        person.workAge = 10;
        System.out.println(person.name);
        System.out.println(person.age);
        System.out.println(person.workAge);
        person.working();
    }

}
