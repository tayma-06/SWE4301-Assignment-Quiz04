package com.codurance.srp;

import java.util.List;

public class ConsoleStatementPrinter implements StatementPrinter {

    private final StatementFormatter statementFormatter;
    private final Console console;

    public ConsoleStatementPrinter(StatementFormatter statementFormatter, Console console) {
        this.statementFormatter = statementFormatter;
        this.console = console;
    }

    @Override
    public void print(List<Transaction> transactions) {
        statementFormatter.format(transactions)
                .forEach(console::printLine);
    }
}