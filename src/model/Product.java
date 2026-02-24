package model;

public class Product {
    private final Long id;
    private String name;
    private Double price = 0.0;
    private Integer stock = 0;

    public Product(Long id, String name, Double price, Integer stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        setStock(stock);
    }

    public Product(Long id, String name){
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Id: " + getId() + " | Nome: " + getName() + " | Preço atual: " + getPrice() + " | Quantidade em estoque: " + getStock();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(int quantity) {
        stock += quantity;
    }

    public void decreaseStock(int quantity){
        stock -= quantity;
    }

    public boolean hasStock() {
        return stock >= 0;
    }
}
