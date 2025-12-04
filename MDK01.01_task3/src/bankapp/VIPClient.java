// VIPClient.java
public class VIPClient extends Client {
    public VIPClient(String fullName, String accountNumber) throws BankingOperationException {
        super(fullName, accountNumber);
        this.clientType = "VIP";
    }

    @Override
    public void applyMonthlyFee() {
        // Бесплатно - ничего не списываем
    }

    @Override
    public double calculateCashback(double paymentAmount) {
        if (paymentAmount >= 100000) {
            return paymentAmount * 0.10;
        } else if (paymentAmount >= 10000) {
            return paymentAmount * 0.05;
        } else {
            return paymentAmount * 0.01;
        }
    }
}