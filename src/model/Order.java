package model;

import java.util.List;

public class Order {
    private final Long id;
    private List<OrderItem> items;

    public Order(Long id, List<OrderItem> items) {
        this.id = id;
        this.items = items;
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
