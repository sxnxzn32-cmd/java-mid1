package cote;

public class main1 {
    public static void main(String[] args) {
        System.out.println(solution(7,3));
    }

    public static int solution(int num1, int num2) {
        int answer = 0;
        if(num1 > 0 && num1 <= 100 && num2 > 0 && num2 <= 100){
            answer = (int)((double)num1/num2 * 1000);
        }
        return answer;
    }
}
