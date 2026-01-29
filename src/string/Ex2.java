package string;

public class Ex2 {
    public static void main(String[] args) {
        String[] arr = {"hello", "java", "jvm", "spring", "jpa"};
        int sum = 0;

        for(String element : arr){
            System.out.println(element + " : " + element.length());
            sum += element.length();
        }

        System.out.println("모든 문자열 길이 합: " + sum);
    }
}
