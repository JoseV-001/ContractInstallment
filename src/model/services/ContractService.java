package model.services;

import model.entities.Contract;
import model.entities.Installment;

import java.time.LocalDate;

public class ContractService {

    // Dependência para o serviço de pagamento (ex: PayPal)
    private OnlinePaymentService onlinePaymentService;

    // Injeção de dependência: o serviço é passado no construtor
    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }

    public void processContract(Contract contract, int months) {

        double basicQuota = contract.getTotalValue() / months; // valor base de cada parcela (sem juros/taxas)

        for (int i = 1; i <= months; i++) {
            LocalDate dueDate = contract.getDate().plusMonths(i); // adiciona i meses à data do contrato

            double interest = onlinePaymentService.interest(basicQuota, i); // calcula juros do mês atual

            double fee = onlinePaymentService.paymentFee(basicQuota + interest); // aplica taxa do serviço (ex: 2%)

            double quota = basicQuota + interest + fee; // soma tudo (valor final da parcela)

            // adiciona a parcela calculada à lista do contrato
            contract.getInstalments().add(new Installment(dueDate, quota));
        }
    }
}
