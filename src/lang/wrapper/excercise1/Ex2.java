package lang.wrapper.excercise1;

public class Ex2 {
    public static void main(String[] args) {
        String[] array = {"1.5", "2.5", "3.0"};

        double sum = 0;
        for(String d : array){
            sum += Double.parseDouble(d);
        }
        System.out.println(sum);
    }
}
