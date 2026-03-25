package com.codurance.ocp;

public class ManagerCompensationModel implements CompensationModel {
    @Override
    public int payAmount(int salary, int bonus) {
        return salary + bonus;
    }
}