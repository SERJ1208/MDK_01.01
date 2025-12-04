// PremiumClient.java
public class PremiumClient extends Client {
    public PremiumClient(String fullName, String accountNumber) throws BankingOperationException {
        super(fullName, accountNumber);
        this.clientType = "Премиум";
    }

    @Override
    public void applyMonthlyFee() {
        // Бесплатно - ничего не списываем
    }

    @Override
    public double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 10000) {
            return paymentAmount * 0.05;
        }
        return 0;
    }
}