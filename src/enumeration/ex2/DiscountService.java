package enumeration.ex2;

public class DiscountService {

    public int discount(ClassGrade grade, int price){
        int discount = 0;

        if(grade == ClassGrade.BASIC){
            discount = 10;
        } else if(grade == ClassGrade.GOLD){
            discount = 20;
        } else if(grade == ClassGrade.DIAMOND){
            discount = 30;
        } else {
            System.out.println("할인 X");
        }

        return price * discount / 100;
    }
}
