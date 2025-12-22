package project;

import java.io.Serializable;

public enum BankAccountType implements Serializable {
    SALARY_ACCOUNT ("Salary BankAccountType"),
    SAVING_ACCOUNT ("Saving BankAccountType"),
    DEBIT_ACCOUNT ("Debit BankAccountType");

    public final String account;

    BankAccountType(String s) {
        account = s;
    }
}