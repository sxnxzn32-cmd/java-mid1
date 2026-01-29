package enumeration.ref3;

public class refMain3_3 {
    public static void main(String[] args) {
        printGrade(Grade.BASIC, 10000);
        printGrade(Grade.GOLD, 10000);
        printGrade(Grade.DIAMOND, 10000);
    }

    public static void printGrade(Grade grade, int price){
        System.out.println(grade.name() + "의 할인 금액 = " + grade.discount(10000));
    }
}
