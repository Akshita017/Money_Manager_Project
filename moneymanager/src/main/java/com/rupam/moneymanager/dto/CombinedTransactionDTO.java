package com.rupam.moneymanager.dto;

import java.util.List;

public class CombinedTransactionDTO {
    private List<IncomeDTO> incomes;
    private List<ExpenseDTO> expenses;

    public CombinedTransactionDTO(List<IncomeDTO> incomes, List<ExpenseDTO> expenses) {
        this.incomes = incomes;
        this.expenses = expenses;
    }

    public List<IncomeDTO> getIncomes() {
        return incomes;
    }

    public List<ExpenseDTO> getExpenses() {
        return expenses;
    }
}