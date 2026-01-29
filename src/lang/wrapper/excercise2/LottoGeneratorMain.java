package lang.wrapper.excercise2;

public class LottoGeneratorMain {
    public static void main(String[] args) {
        LottoGenerator lotto = new LottoGenerator();
        int[] lottoNum = lotto.generate();
        System.out.print("로또 번호: ");
        for(int num : lottoNum){
            System.out.print(num + " ");
        }
    }
}
