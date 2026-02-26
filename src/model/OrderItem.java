package model;

public class OrderItem {
    private final Long productId;
    private Integer quantity;
    private Double unitPrice;
    private Double subtotal = 0.0;

    public OrderItem(Long productId) {
        this.productId = productId;
    }

    public OrderItem(Long productId, Integer quantity, Double unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "productId=" + productId +
                ", quantity=" + quantity +
                ", price=" + unitPrice +
                '}';
    }

    public Long getProductId() {
        return productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public void setSubtotal(){
        subtotal += getUnitPrice() * getQuantity();
    }

    public Double getSubtotal(){
        return subtotal;
    }
}
