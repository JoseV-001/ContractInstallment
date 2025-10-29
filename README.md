# 🏷️ Contract Installment Service: Processamento de Parcelas em Java

 Este repositório contém código que **não é um projeto em si**, mas sim um **código de prática** focado na aplicação e aprendizado de conceitos de design e arquitetura Java. Ele simula um sistema de processamento de contratos, calculando parcelas mensais e aplicando juros e taxas de pagamento online (simulação de um serviço externo).


## ✨ Destaques de Design e Arquitetura

Este código demonstra a aplicação de boas práticas de arquitetura em Java:

### 1. Injeção de Dependência (DI) e SOLID

* A classe **`ContractService`** (regra de negócio) não depende de uma classe de pagamento específica, mas sim de uma **Interface (`OnlinePaymentService`)**.
* A implementação (`PaypalService`) é "injetada" no construtor do serviço, permitindo que o método de pagamento seja trocado no futuro sem modificar a lógica do contrato. Isso segue o princípio da **Inversão de Dependência**.

### 2. API Moderna de Datas (`java.time`)

* Utilização das classes **`LocalDate`** e **`DateTimeFormatter`** para manipulação de datas. Essa API (introduzida no Java 8) é superior à antiga (`Date`/`Calendar`) por ser **imutável**, **thread-safe** e mais clara.

### 3. Separação de Responsabilidades (Camadas)

* O projeto é estruturado em pacotes (Application, Entities, Services) para garantir que cada classe tenha uma única responsabilidade.

## 🛠️ Estrutura do Projeto

| Pacote | Responsabilidade |
| :--- | :--- |
| `application` | Ponto de entrada (método main) e interação com o console (I/O). |
| `model.entities` | Entidades de Negócio (`Contract` e `Installment`). |
| `model.services` | Regras de Negócio (`ContractService`) e abstrações para serviços externos (`OnlinePaymentService`). |

## ▶️ Como Executar

1.  Clone o repositório.
2.  Abra o projeto em sua IDE.
3.  Execute a classe `application.Main`.
