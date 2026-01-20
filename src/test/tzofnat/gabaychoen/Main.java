package test.tzofnat.gabaychoen;

import java.time.Month;

public class Main {
    public static void main(String[] args) {

        System.out.println(
                TransactionUtil.maxSchoolForMonth(Month.MARCH, 2023)
        );
    }
}