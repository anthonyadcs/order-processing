package model;

import java.util.List;

public class Order {
    private final Long id;
    private List<OrderItem> items;

    public Order(Long id, List<OrderItem> items) {
        this.id = id;
        this.items = items;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Order nº" + getId() + ": ");

        for(int i = 0; i < items.size(); i++){
            OrderItem item = items.get(i);

            stringBuilder.append(String.format(" *** ITEM Nº%d: ", i + 1))
                    .append(String.format(" Product ID = %d | ", item.getProductId()))
                    .append(String.format("Quantity = %d | ", item.getQuantity()))
                    .append(String.format("Unit price = %.2f ", item.getUnitPrice()))
                    .append(" ***");
        }

        return stringBuilder.toString();
    }

    public Double getTotalValue() {
        double sum = 0;

        for(OrderItem item : items){
            sum += item.getSubtotal();
        }

        return sum;
    }

    public Long getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }
}
