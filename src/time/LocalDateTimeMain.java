package time;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

public class LocalDateTimeMain {
    public static void main(String[] args) {
        LocalDateTime nowDt = LocalDateTime.now();
        LocalDateTime ofDt = LocalDateTime.of(2026, 1, 29, 8, 43, 40);
        System.out.println("현재 시각: " + nowDt);
        System.out.println("지정 시각: " + ofDt);

        //날짜 시간 분리
        LocalDate nowDate = LocalDate.now();
        LocalTime nowTime = LocalTime.now();
        System.out.println("현재 날짜: " + nowDate);
        System.out.println("현재 시간: " + nowTime);

        //날짜 시간 합체
        LocalDateTime localDateTime = LocalDateTime.of(nowDate, nowTime);
        System.out.println("localDateTime = " + localDateTime);

        //계산(불변)
        LocalDateTime ofDtPlus = ofDt.plusDays(1000);
        System.out.println("지정 날짜 시간 +1000d = " + ofDtPlus);
        LocalDateTime ofDtPlus1Year = ofDt.plusYears(1);
        System.out.println("지정 날짜시간+1년 = " + ofDtPlus1Year);

        //비교
        System.out.println("현재 날짜시간이 지정 날짜시간보다 이전인가? " + nowDt.isBefore(ofDt));
        System.out.println("현재 날짜시간이 지정 날짜시간보다 이후인가? " + nowDt.isAfter(ofDt));
        System.out.println("현재 날짜시간이 지정 날짜시간과 같은가? " + nowDt.isEqual(ofDt));
    }
}
