// Account.java
public class Account {
    private String fullName;
    private String accountNumber;
    private double balance;
    private boolean welcomeBonusReceived;

    public Account(String fullName, String accountNumber) throws BankingOperationException {
        setFullName(fullName);
        setAccountNumber(accountNumber);
        this.balance = 0.0;
        this.welcomeBonusReceived = false;
    }

    // Геттеры и сеттеры с проверками
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) throws BankingOperationException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new BankingOperationException("ФИО не может быть пустым");
        }
        this.fullName = fullName.trim();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) throws BankingOperationException {
        if (accountNumber == null || !accountNumber.matches("\\d{20}")) {
            throw new BankingOperationException("Номер счета должен содержать ровно 20 цифр");
        }
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Основные методы
    public void deposit(double amount) throws BankingOperationException {
        if (amount <= 0) {
            throw new BankingOperationException("Сумма пополнения должна быть положительной");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) throws BankingOperationException {
        if (amount <= 0) {
            throw new BankingOperationException("Сумма снятия должна быть положительной");
        }
        if (balance < amount) {
            throw new BankingOperationException("Недостаточно средств на счете");
        }
        this.balance -= amount;
    }

    public void transfer(Account targetAccount, double amount) throws BankingOperationException {
        if (targetAccount == null) {
            throw new BankingOperationException("Целевой счет не может быть null");
        }
        if (this == targetAccount) {
            throw new BankingOperationException("Нельзя переводить на тот же счет");
        }

        withdraw(amount);
        targetAccount.deposit(amount);
    }

    public void payForService(double amount) throws BankingOperationException {
        withdraw(amount);

        // Начисление приветственного бонуса после первой оплаты
        if (!welcomeBonusReceived) {
            this.balance += 1000;
            this.welcomeBonusReceived = true;
            System.out.println("Начислен приветственный бонус: 1000 рублей");
        }
    }

    public void displayBalance() {
        System.out.printf("Баланс счета %s: %.2f рублей%n", accountNumber, balance);
    }

    public boolean isWelcomeBonusReceived() {
        return welcomeBonusReceived;
    }
}