package time;

import java.time.LocalTime;

public class LocalTImeMain {

    public static void main(String[] args) {
        LocalTime nowTime = LocalTime.now();
        LocalTime ofTime = LocalTime.of(8, 39, 40);
        System.out.println("지금 시간: " + nowTime);
        System.out.println("지정 시간: " + ofTime);

        LocalTime plusTime = ofTime.plusMinutes(5);
        System.out.println("지정 시간+5m: " + plusTime);
    }
}
