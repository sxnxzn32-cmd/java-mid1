package lang.wrapper.excercise2;

import java.util.Random;

public class LottoGenerator {
    private int[] number;
    private int count;
    private final Random randomNumber = new Random();

    public int[] generate(){
        number = new int[6];
        count = 0;

        while(count < 6) {
            int value = randomNumber.nextInt(45) + 1;
            if(isUnique(value)){
                number[count] = value;
                count++;
            }
        }
        return number;
    }

    public boolean isUnique(int value){
        for(int n : number){
            if(n == value) return false;
        }
        return true;
    }
}
