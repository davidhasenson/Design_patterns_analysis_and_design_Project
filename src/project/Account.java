package project;

public enum Account {
    SALARY_ACCOUNT ("Salary Account"),
    SAVING_ACCOUNT ("Saving Account"),
    DEBIT_ACCOUNT ("Debit Account");

    public final String account;

    Account(String s) {
        account = s;
    }
}