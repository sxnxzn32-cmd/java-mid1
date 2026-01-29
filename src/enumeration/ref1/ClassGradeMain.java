package enumeration.ref1;

public class ClassGradeMain {

    public static void main(String[] args) {
        DiscountService discountService = new DiscountService();

        System.out.println(discountService.discount(ClassGrade.BASIC, 10000));
        System.out.println(discountService.discount(ClassGrade.GOLD, 10000));
        System.out.println(discountService.discount(ClassGrade.DIAMOND, 10000));
    }
}
