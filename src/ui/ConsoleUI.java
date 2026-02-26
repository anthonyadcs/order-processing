package ui;

import exception.Exceptions.FileProcessingException;
import exception.RuntimeExceptions.BusinessException;
import model.Order;
import repository.OrderRepository;
import repository.ProductRepository;
import service.OrderService;

import java.util.List;
import java.util.Scanner;

public abstract class ConsoleUI {
    public static void start() throws BusinessException {
        try{
            boolean running = true;
            Scanner sc = new Scanner(System.in);

            ProductRepository productRepository = new ProductRepository();
            OrderRepository orderRepository = new OrderRepository();

            productRepository.loadFromCsv("src/resources/products.csv");
            orderRepository.loadFromCsv("src/resources/orders.csv");

            while(running){
                System.out.println("-----------------------------------");
                System.out.println("SISTEMA DE PROCESSAMENTO DE PEDIDOS");
                System.out.println("-----------------------------------");
                showOptions();

                System.out.print("Opção escolhida: ");
                int option = sc.nextInt();
                sc.nextLine();
                System.out.println();

                switch(option){
                    case 1: {
                        List<Order> orders = orderRepository.getOrders();
                        OrderService orderService = new OrderService(productRepository);
                        List<Order> processedOrders = orderService.processOrders(orders);

                        System.out.println("-----------------------------------");
                        System.out.println("Pedidos processados: " + processedOrders.size());
                        System.out.println("Sucessos: " + orderService.getSuccessCount());
                        System.out.println("Falhas: " + orderService.getFailureCount());
                        System.out.println("Montante total: R$" + String.format("%.2f", orderService.getTotalRevenue()));
                        System.out.println();
                        break;
                    }
                    case 2: {
                        System.out.println("Listar produtos em estoque");
                        break;
                    }
                    case 3: {
                        System.out.println("Habilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação quebra)");
                        break;
                    }
                    case 4: {
                        System.out.println("Desabilitar MODO ESTRITO - (Em caso de qualquer erro, a aplicação logará o erro)");
                        break;
                    }
                    case 0: {
                        System.out.println("Desligando o sistema...");
                        running = false;
                        break;
                    }
                }
            }
        }
        catch(BusinessException be) {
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
