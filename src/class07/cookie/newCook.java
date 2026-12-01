package class07.cookie;

public class newCook {
    public static void main(String[] args) {
        Cookie cookie = new Cookie();
        cookie.name = "Chocolate Chip";
        cookie.age = 1;
        cookie.cookLevel = 5;

        System.out.println(cookie.name);
        System.out.println(cookie.age);
        System.out.println(cookie.cookLevel);
        cookie.cook();
    }
}
