// BasicClient.java
public class BasicClient extends Client {
    public BasicClient(String fullName, String accountNumber) throws BankingOperationException {
        super(fullName, accountNumber);
        this.clientType = "Базовый";
    }

    @Override
    public void applyMonthlyFee() throws BankingOperationException {
        account.withdraw(100);
        System.out.println("Списана ежемесячная плата: 100 рублей");
    }

    @Override
    public double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 10000) {
            return paymentAmount * 0.01;
        }
        return 0;
    }
}