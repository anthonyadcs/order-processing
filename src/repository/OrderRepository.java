package repository;

import exception.Exceptions.FileProcessingException;
import model.Order;
import model.OrderItem;

import java.io.*;
import java.util.*;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public void loadFromCsv(String filePath) throws FileProcessingException {
        orders.clear();

        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));){
            String nextLine = bufferedReader.readLine();

            Map<Long, List<OrderItem>> itemsGroupedByOrder = new HashMap<>();
            while(nextLine != null){
                String[] line = nextLine.split(",");

                long orderId = Long.parseLong(line[0]);

                long productId = Long.parseLong(line[1]);
                int quantity = Integer.parseInt(line[2]);

                OrderItem orderItem = new OrderItem(productId, quantity, 0.0);

                if(itemsGroupedByOrder.containsKey(orderId)){
                    itemsGroupedByOrder.get(orderId).add(orderItem);
                } else {
                    List<OrderItem> orderItemList = new ArrayList<>();
                    orderItemList.add(orderItem);

                    itemsGroupedByOrder.put(orderId, orderItemList);
                }

                nextLine = bufferedReader.readLine();
            }

            for(Map.Entry<Long, List<OrderItem>> entry : itemsGroupedByOrder.entrySet()) {
                Order newOrder = new Order(entry.getKey(), entry.getValue());

                orders.add(newOrder);
            }
        }
        catch(FileNotFoundException fnfe){
            throw new FileProcessingException("Arquivo não encontrado no caminho" + filePath, fnfe);
        }
        catch(IOException ioe) {
            throw new FileProcessingException("Erro ao ler o arquivo CSV.");
        }
        catch(NumberFormatException | ArrayIndexOutOfBoundsException e){
            throw new FileProcessingException("Erro inesperado ao ler o arquivo CSV.");
        }
    }

    public List<Order> getOrders() {
        return orders;
    }
}
