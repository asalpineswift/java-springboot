package org.alpine.records;

import java.time.LocalDate;

public record Transaction(String customerId, double amount, String status, LocalDate date) {}

