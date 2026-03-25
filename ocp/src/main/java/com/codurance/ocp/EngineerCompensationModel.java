package com.codurance.ocp;

public class EngineerCompensationModel implements CompensationModel {
    @Override
    public int payAmount(int salary, int bonus) {
        return salary;
    }
}