package lang.object.equals;

public class EqualsMain {
    public static void main(String[] args) {
        UserV1 userV1 = new UserV1("id-100");
        UserV1 userV2 = new UserV1("id-100");

        System.out.println("유저1, 유저2 비교");
        System.out.println("유저1: " + userV1 + ", 유저2: " + userV2 + " 유저 1 = 유저2?: " + userV1.equals(userV2));
    }
}
