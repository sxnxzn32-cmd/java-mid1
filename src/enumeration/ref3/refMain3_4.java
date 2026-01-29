package enumeration.ref3;

public class refMain3_4 {
    public static void main(String[] args) {
        Grade[] grades = Grade.values();

        for(Grade grade : grades){
         printGrade(grade, 10000);
        }
    }

    public static void printGrade(Grade grade, int price){
        System.out.println(grade.name() + "의 할인 금액 = " + grade.discount(10000));
    }
}
