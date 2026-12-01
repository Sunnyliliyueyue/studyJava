package class07.xiaobaiDog;

public class Dog {
    public String name;
    public int age;
    public void setName(String value){
        name = value;
    }
    public void setAge(int value){
        age = value;
    }

    public void getName(){
        System.out.println(name);
    }
    public void getAge(){
        if(age > 0 && age <=20){
            System.out.println(age);
        } else {
            System.out.println("Invalid age");
        }
    }
    public void doing(){
        System.out.println(age + "岁的"+name + "正在吃骨头");
    }
}
