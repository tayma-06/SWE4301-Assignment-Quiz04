package com.codurance.dip;

import java.time.MonthDay;

public class Clock implements MonthDayProvider {
    @Override
    public MonthDay monthDay() {
        return MonthDay.now();
    }
}