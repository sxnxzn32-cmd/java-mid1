package time;

import java.sql.SQLOutput;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class ChronoUnitMain {

    public static void main(String[] args) {
        ChronoUnit[] values = ChronoUnit.values();
        for (ChronoUnit value : values) {
            System.out.println("value = " + value);
        }

        System.out.println("HOURS = " + ChronoUnit.HOURS);
        System.out.println("HOURS.duration = " +
                ChronoUnit.HOURS.getDuration().getSeconds());

        //차이 구하기
        LocalTime localTime = LocalTime.of(1, 10, 0);
        LocalTime localTime1 = LocalTime.of(1, 20, 0);

        long secondsBetween = ChronoUnit.SECONDS.between(localTime, localTime1);
        System.out.println("secondsBetween = " + secondsBetween);

        long between = ChronoUnit.MINUTES.between(localTime, localTime1);
        System.out.println("minutesBetween = " + between);
    }
}
