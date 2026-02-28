package ui;

import exception.Exceptions.FileProcessingException;
import exception.RuntimeExceptions.BusinessException;
import model.Order;
import model.Product;
import service.OrderService;
import service.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class ConsoleUI {
    public static void start() throws BusinessException {
        try {
            boolean running = true;
            boolean ordersAlreadyProcessed = false;
            Scanner sc = new Scanner(System.in);

            List<Order> processedOrders = new ArrayList<>();

            String ordersCsvFilePath = "src/resources/orders.csv";
            String productsCsvFilePath = "src/resources/products.csv";

            OrderService orderService = new OrderService(ordersCsvFilePath, productsCsvFilePath);
            ProductService productService = new ProductService(productsCsvFilePath);


            while (running) {
                System.out.println("-----------------------------------");
                System.out.println("SISTEMA DE PROCESSAMENTO DE PEDIDOS");
                System.out.println("-----------------------------------");
                showOptions();

                System.out.print("Opção escolhida: ");
                int option = sc.nextInt();
                sc.nextLine();
                System.out.println();

                switch (option) {
                    case 1: {
                        if (!ordersAlreadyProcessed) {
                            List<Order> process = orderService.processOrders();

                            processedOrders.addAll(process);
                        }

                        System.out.println("-----------------------------------");
                        System.out.println("Pedidos processados: " + processedOrders.size());
                        System.out.println("Sucessos: " + orderService.getSuccessCount());
                        System.out.println("Falhas: " + orderService.getFailureCount());
                        System.out.println("Montante total: R$" + String.format("%.2f",
                                orderService.getTotalRevenue()));
                        System.out.println();

                        ordersAlreadyProcessed = true;
                        break;
                    }
                    case 2: {
                        List<Product> allProducts = productService.getAllProductsInStock();

                        for(Product product : allProducts){
                            System.out.println(product);
                        }
                        break;
                    }
                    case 3: {
                        System.out.println("Habilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação quebra)");
                        break;
                    }
                    case 4: {
                        System.out.println("Desabilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação logará " +
                                "o erro)");
                        break;
                    }
                    case 0: {
                        System.out.println("Desligando o sistema...");
                        running = false;
                        break;
                    }
                }
            }
        } catch (BusinessException be) {
            System.out.println("Erro capturado no MODO ESTRITO: " + be.getMessage());
            System.out.println("Desligando sistema...");
        } catch (FileProcessingException fpe) {
            System.out.println("Erro crítico na leitura do arquivo: " + fpe.getMessage());
        }
    }

    private static void showOptions() {
        System.out.println("1 - Processar pedidos");
        System.out.println("2 - Listar produtos em estoque");
        System.out.println("3 - Habilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação quebra)");
        System.out.println("4 - Desabilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação logará o erro)");
        System.out.println("0 - Fechar");
        System.out.println("-----------------------------------");

        System.out.println();
    }

}
