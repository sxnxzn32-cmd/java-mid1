package enumeration.ref3;

public class refMain3_2 {

    public static void main(String[] args) {
        System.out.println(Grade.BASIC.discount(10000));
        System.out.println(Grade.GOLD.discount(10000));
        System.out.println(Grade.DIAMOND.discount(10000));
    }
}
