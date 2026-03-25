package com.codurance.srp;

import java.util.List;

public interface StatementFormatter {
    List<String> format(List<Transaction> transactions);
}