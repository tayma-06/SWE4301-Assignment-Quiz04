package com.codurance.ocp;

public class Employee {

    private final int salary;
    private final int bonus;
    private final CompensationModel compensationModel;

    public Employee(int salary, int bonus, CompensationModel compensationModel) {
        this.salary = salary;
        this.bonus = bonus;
        this.compensationModel = compensationModel;
    }

    public int payAmount() {
        return compensationModel.payAmount(salary, bonus);
    }
}