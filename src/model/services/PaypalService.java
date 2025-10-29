package model.services;

public class PaypalService implements OnlinePaymentService {

    @Override
    public double paymentFee(double amount) {
        return amount * 0.02; // taxa fixa de 2% sobre o valor
    }

    @Override
    public double interest(double amount, int months) {
        return amount * 0.01 * months; // juros simples de 1% ao mês
    }
}
