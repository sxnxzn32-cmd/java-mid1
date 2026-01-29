package time;

import java.time.ZonedDateTime;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class ZonedDateTimeMain {
    public static void main(String[] args) {
        ZonedDateTime nowZdt = ZonedDateTime.now();
        System.out.println("현재 ZDT = " + nowZdt);

        LocalDateTime ldt = LocalDateTime.of(2026, 1, 29, 9, 11, 50);
        ZonedDateTime zdt = ZonedDateTime.of(ldt, ZoneId.of("Asia/Seoul"));
        System.out.println("현재 ZDT = " + zdt);

        ZonedDateTime zdt2 = ZonedDateTime.of(2026, 1, 29, 9, 13, 50, 0, ZoneId.of("Asia/Seoul"));
        System.out.println("zdt2 = " + zdt2);

        ZonedDateTime utcZdt = zdt2.withZoneSameInstant(ZoneId.of("UTC"));
        System.out.println("utcZdt = " + utcZdt);
    }
}
