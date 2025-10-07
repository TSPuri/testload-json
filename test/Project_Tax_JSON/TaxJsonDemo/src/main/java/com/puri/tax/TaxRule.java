package com.puri.tax;

public class TaxRule {
    private int year;
    private String description;
    private double expenseLimit;
    private double personalDeduction;

    public TaxRule(int year, String description, double expenseLimit, double personalDeduction) {
        this.year = year;
        this.description = description;
        this.expenseLimit = expenseLimit;
        this.personalDeduction = personalDeduction;
    }

    public int getYear() { return year; }
    public String getDescription() { return description; }
    public double getExpenseLimit() { return expenseLimit; }
    public double getPersonalDeduction() { return personalDeduction; }
}
