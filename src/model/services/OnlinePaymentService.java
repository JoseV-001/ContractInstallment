package model.services;

public interface OnlinePaymentService {

    // Calcula a taxa do serviço (ex: taxa do PayPal)
    double paymentFee(double amount);

    // Calcula os juros aplicados conforme o número de meses
    double interest(double amount, int months);
}
