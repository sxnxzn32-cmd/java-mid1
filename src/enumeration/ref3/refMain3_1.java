package enumeration.ref3;

public class refMain3_1 {

    public static void main(String[] args) {
        DiscountService discountService = new DiscountService();

        System.out.println(discountService.discount(Grade.BASIC, 10000));
        System.out.println(discountService.discount(Grade.GOLD, 10000));
        System.out.println(discountService.discount(Grade.DIAMOND, 10000));
    }
}
