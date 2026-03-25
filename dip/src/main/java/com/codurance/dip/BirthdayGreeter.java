package com.codurance.dip;

import java.time.MonthDay;

public class BirthdayGreeter {
    private final EmployeeRepository employeeRepository;
    private final MonthDayProvider monthDayProvider;
    private final EmailSender emailSender;

    public BirthdayGreeter(EmployeeRepository employeeRepository, MonthDayProvider monthDayProvider, EmailSender emailSender) {
        this.employeeRepository = employeeRepository;
        this.monthDayProvider = monthDayProvider;
        this.emailSender = emailSender;
    }

    public void sendGreetings() {
        MonthDay today = monthDayProvider.monthDay();
        employeeRepository.findEmployeesBornOn(today)
                .stream()
                .map(this::emailFor)
                .forEach(emailSender::send);
    }

    private Email emailFor(Employee employee) {
        String message = String.format("Happy birthday, dear %s!", employee.getFirstName());
        return new Email(employee.getEmail(), "Happy birthday!", message);
    }
}