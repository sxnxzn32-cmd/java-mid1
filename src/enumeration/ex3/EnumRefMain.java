package enumeration.ex3;

import jdk.jfr.consumer.RecordedEvent;

public class EnumRefMain {
    public static void main(String[] args){
        DiscountService discountService = new DiscountService();

        System.out.println("class BASIC = " + Grade.BASIC.getClass());
        System.out.println("class GOLD = " + Grade.GOLD.getClass());
        System.out.println("class DIAMOND = " + Grade.DIAMOND.getClass());

        System.out.println("ref BASIC = " + refValue(Grade.BASIC));
        System.out.println("ref GOLD = " + refValue(Grade.GOLD));
        System.out.println("ref DIAMOND = " + refValue(Grade.DIAMOND));

        System.out.println(discountService.discount(Grade.BASIC, 10000));
        System.out.println(discountService.discount(Grade.GOLD, 10000));
        System.out.println(discountService.discount(Grade.DIAMOND, 10000));
    }

    public static String refValue(Object grade){
        return Integer.toHexString(System.identityHashCode(grade));
    }
}
