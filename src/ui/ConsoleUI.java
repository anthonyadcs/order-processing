package ui;

import exception.RuntimeExceptions.BusinessException;

import java.util.Scanner;

public abstract class ConsoleUI {
    public static void start() throws BusinessException {
        try{
            boolean running = true;
            Scanner sc = new Scanner(System.in);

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
                        System.out.println("Process orders");
                        break;
                    }
                    case 2: {
                        System.out.println("List stock");
                        break;
                    }
                    case 3: {
                        System.out.println("Enable strict mode");
                        break;
                    }
                    case 4: {
                        System.out.println("Disable strict mode");
                        break;
                    }
                    case 0: {
                        running = false;
                        break;
                    }
                }
            }
        }
        catch(BusinessException be) {
            System.out.println("Erro capturado no modo STRICT: " + be.getMessage());
            System.out.println("Desligando sistema...");
        }
    }

    private static void showOptions() {
        System.out.println("1 - Process orders");
        System.out.println("2 - List stock");
        System.out.println("3 - Enable strict mode");
        System.out.println("4 - Disable strict mode");
        System.out.println("0 - Exit");
        System.out.println("-----------------------------------");

        System.out.println();
    }

}
