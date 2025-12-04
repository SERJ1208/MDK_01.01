// Client.java
public abstract class Client {
    protected Account account;
    protected String clientType;

    public Client(String fullName, String accountNumber) throws BankingOperationException {
        this.account = new Account(fullName, accountNumber);
    }

    public abstract void applyMonthlyFee() throws BankingOperationException;
    public abstract double calculateCashback(double paymentAmount);

    public void payForService(double amount) throws BankingOperationException {
        account.payForService(amount);

        double cashback = calculateCashback(amount);
        if (cashback > 0) {
            account.deposit(cashback);
            System.out.printf("Начислен кешбек: %.2f рублей%n", cashback);
        }
    }

    // Геттеры
    public Account getAccount() {
        return account;
    }

    public String getClientType() {
        return clientType;
    }

    public void displayInfo() {
        System.out.printf("Клиент: %s (%s)%n", account.getFullName(), clientType);
        account.displayBalance();
    }
}