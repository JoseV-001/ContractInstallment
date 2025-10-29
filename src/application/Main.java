package aplication;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Formato da data

        System.out.println("Entre os dados do contrato: ");
        System.out.print("Numero: ");
        int number = sc.nextInt();
        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate date = LocalDate.parse(sc.next(), fmt); // Converte String em data
        System.out.print("Valor do contrato: ");
        double totalValue = sc.nextDouble();

        Contract obj = new Contract(number, date, totalValue); // Instancia o contrato

        System.out.print("Entre com o numero de parcelas: ");
        int n = sc.nextInt();

        // Injeção de dependência: o serviço do PayPal é passado ao ContractService
        ContractService contractService = new ContractService(new PaypalService());

        contractService.processContract(obj, n); // Processa o contrato (gera parcelas)

        System.out.println("Parcelas:");
        for (Installment installment : obj.getInstalments()) { // Exibe cada parcela
            System.out.println(installment);
        }

        sc.close();
    }
}
