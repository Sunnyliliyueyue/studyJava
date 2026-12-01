package class07.teacher;

public class newTeacher {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.name = "张三";
        teacher.age = 30;

        System.out.println(teacher.name);
        System.out.println(teacher.age);
        teacher.teach();
        teacher.eat();
        teacher.sleep();
    }
}
