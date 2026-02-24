# 🛒 Order Processor

Sistema de processamento de pedidos via CLI desenvolvido em **Java puro**, sem nenhum framework externo. O projeto foi construído com foco total em **exception handling**, explorando na prática como estruturar e tratar erros de forma robusta, previsível e profissional em uma aplicação em camadas.

---

## 🎯 Sobre o projeto

Este é um projeto de estudo intencional. A ideia foi simular um cenário realista — leitura de CSVs, validações de negócio, atualização de estoque em memória e geração de relatórios — mas com o objetivo principal de **exercitar o tratamento de exceções em Java de ponta a ponta**.

A estrutura do desafio (quais domínios criar, qual o fluxo esperado da aplicação, quais exceções fazer sentido em cada camada) e este README foram planejados com auxílio de IA. Toda a parte de **implementação foi feita por mim**, com pesquisas pontuais e conhecimento prévio — sem geração de código automática.

---

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas com responsabilidades bem definidas:

```
com.orderprocessor/
├── model/          → entidades de domínio (Product, Order, OrderItem)
├── exception/      → hierarquia de exceções customizadas
├── repository/     → leitura de CSV e armazenamento em memória
├── service/        → regras de negócio e validações
├── ui/             → interação CLI e tratamento final das exceções
└── util/           → utilitário de log em arquivo
```

A regra entre camadas é simples: **nenhuma camada conhece a camada acima dela**. Repository não sabe que existe um Service, Service não sabe que existe uma UI.

---

## 🚨 Hierarquia de Exceções

Essa é a parte central do projeto. As exceções foram divididas em dois grupos com propósitos distintos:

```
Throwable
├── Exception (checked)
│   └── FileProcessingException        → erros técnicos: I/O, parsing de CSV
└── RuntimeException (unchecked)
    └── BusinessException              → base de todos os erros de negócio
        ├── ProductNotFoundException
        ├── InvalidOrderException
        ├── InvalidOrderItemException
        ├── InsufficientStockException
        └── InvalidProductException
```

**Por que essa separação?**

- `FileProcessingException` é *checked* porque o compilador deve te forçar a pensar sobre o que acontece quando um arquivo não existe ou está malformado — é uma falha técnica que pode (e deve) ser antecipada.
- As exceções de negócio são *unchecked* porque representam violações de regras da aplicação. Não faz sentido poluir cada método da cadeia com `throws`, mas ainda é possível capturá-las seletivamente onde for necessário.

---

## ⚙️ Funcionalidades

- Carregamento de produtos a partir de arquivo CSV
- Processamento de pedidos com múltiplos itens
- Validação completa antes de qualquer alteração de estado (desconto de estoque é atômico)
- Dois modos de operação:
    - **Modo normal:** erros são logados e o processamento continua nos próximos pedidos
    - **Modo estrito:** qualquer erro interrompe todo o processamento imediatamente
- Listagem do estoque atual em memória
- Relatório final com total de pedidos, sucessos, falhas e receita acumulada
- Log de erros em arquivo (`app.log`) — falhas no logger nunca derrubam a aplicação

---

## 🖥️ Interface CLI

```
----------------------------------
ORDER PROCESSOR SYSTEM
----------------------------------
1 - Process Orders
2 - List Stock
3 - Enable Strict Mode
4 - Disable Strict Mode
0 - Exit
```

Exemplo de relatório gerado ao final do processamento:

```
----------------------------------
Orders Processed: 5
Success: 3
Failed: 2
Total Revenue: $4250.00
----------------------------------
```

---

## 📂 Formato dos CSVs

**products.csv**
```
id,name,price,stock
1,Notebook,2999.90,10
2,Mouse,89.90,50
3,Teclado,199.90,30
```

**orders.csv**
```
orderId,productId,quantity
1,1,2
1,2,1
2,3,5
3,99,1
```

> O `unitPrice` de cada item **não está no CSV de pedidos** — ele é capturado no momento do processamento a partir do preço atual do produto, funcionando como um snapshot da compra.

---

## ✅ Regras de Negócio

| # | Regra | Exceção |
|---|-------|---------|
| 1 | Produto deve existir no catálogo | `ProductNotFoundException` |
| 2 | Pedido deve ter ao menos um item | `InvalidOrderException` |
| 3 | Quantidade do item deve ser > 0 | `InvalidOrderItemException` |
| 4 | Estoque deve cobrir a quantidade solicitada | `InsufficientStockException` |
| 5 | `price` e `stock` não podem ser negativos no CSV | `InvalidProductException` |
| 6 | Falha de leitura/parsing no CSV | `FileProcessingException` |

---

## 🧪 Cenários de Erro Cobertos

- Arquivo CSV inexistente ou ilegível
- Campos não-numéricos no CSV (ex: `id` ou `price` com valor inválido)
- Produto com preço ou estoque negativos
- Pedido referenciando produto que não existe
- Quantity igual a zero ou negativa
- Estoque insuficiente para atender o pedido
- Pedido sem nenhum item
- Múltiplos pedidos com falhas parciais em modo normal
- Modo estrito interrompendo no primeiro erro
- Falha de escrita no arquivo de log (tratada silenciosamente)

---

## 🛠️ Como executar

**Pré-requisitos:** JDK 11 ou superior, sem dependências externas.

```bash
# Compilar
javac -d out src/main/java/com/orderprocessor/**/*.java

# Executar
java -cp out com.orderprocessor.Main
```

---

## 💡 O que esse projeto demonstra

- Criação e uso de **checked vs unchecked exceptions** de forma consciente
- **Wrapping de exceções técnicas** em exceções de domínio (ex: `IOException` → `FileProcessingException`)
- Isolamento de responsabilidade por camada no tratamento de erros
- **Hierarquia customizada** de exceções de negócio com mensagens descritivas
- Fluxo de exceção que percorre Repository → Service → UI de forma previsível
- Resiliência: falhas em subsistemas auxiliares (logger) nunca afetam o fluxo principal
- Consistência de estado: nenhuma alteração é aplicada se uma validação falhar

---

## 📌 Contexto

Projeto desenvolvido como exercício prático durante meus estudos de Java. A motivação foi sair do tutorial de `try-catch` básico e entender como exception handling funciona de verdade em uma aplicação com múltiplas camadas e cenários de falha distintos.