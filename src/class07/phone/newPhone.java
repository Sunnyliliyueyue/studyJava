package class07.phone;

public class newPhone {
    public static void main(String[] args) {
        Phone phone = new Phone();
        phone.brand = "Huawei";
        phone.color = "Black";
        phone.price = 999.99;

        System.out.println(phone.brand);
        System.out.println(phone.color);
        System.out.println(phone.price);
    }
}
