package aud3.datesDifferentWay;

public class Date {
    int days;
    String date = null;
    private final static int START_YEAR = 1800;
    private final static int DAYS_IN_YEAR = 365;
    private final static int DAYS_IN_LEAP_YEAR = 366;
    private static final int[] DAYS_OF_MONTH = {
          0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };
    private static final int[] DAYS_OF_MONTH_IN_LEAP_YEAR = {
            0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    public Date(int days){
        this.days=days;
    }

    public Date(int day, int month, int year){
        this.date = String.format("%04d-%02d-%02d", year,month,day);

        days=0;
        int y = year;
        while (y>START_YEAR){
            if(isLeapYear(y)){
                days+=DAYS_IN_LEAP_YEAR;
            } else{
                days += DAYS_IN_YEAR;
            }
            --y;
        }
        if(isLeapYear(year)){
            for(int i=1;i<month;i++){
                days+=DAYS_OF_MONTH_IN_LEAP_YEAR[i];
            }
        } else {
            for(int i=1;i<month;i++){
                days+=DAYS_OF_MONTH[i];
            }
        }

        days +=(day-2);
    }

    public static boolean isLeapYear(int year){
        if(year%4==0){
            return year%100!=0 || year%400==0;
        }
        return false;
    }

    @Override
    public String toString() {
        if(date!=null){
            return date;
        }

        int d=days;
        int year=START_YEAR;

        while(true){
            if(isLeapYear(year)){
                if(d-DAYS_IN_LEAP_YEAR <0){
                    break;
                }
            }else{
                if(d-DAYS_IN_YEAR<0){
                    break;
                }
            }

            if(isLeapYear(year)){
                d-=DAYS_IN_LEAP_YEAR;
            }else{
                d-=DAYS_IN_YEAR;
            }
            ++year;
        }

        int month=1;
        while (true){
            if (isLeapYear(year)){
                if (d - DAYS_OF_MONTH_IN_LEAP_YEAR[month] < 0){
                    break;
                }
            } else {
                if (d - DAYS_OF_MONTH[month] < 0){
                    break;
                }
            }

            if (isLeapYear(year)){
                d -= DAYS_OF_MONTH_IN_LEAP_YEAR[month];
            } else {
                d -= DAYS_OF_MONTH[month];
            }
            ++month;
        }

        d++;

        return String.format("%04d-%02d-%02d", year, month, d);
    }
}
