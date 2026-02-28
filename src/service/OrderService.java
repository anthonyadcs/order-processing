package service;

import exception.Exceptions.FileProcessingException;
import exception.RuntimeExceptions.*;
import model.Order;
import model.OrderItem;
import model.Product;
import repository.OrderRepository;
import repository.ProductRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final List<Order> processedOrders = new ArrayList<>();

    private Boolean strictMode = false;
    private Integer successCount = 0;
    private Integer failureCount = 0;
    private Double totalRevenue = 0.0;

    public OrderService(
            String ordersCsvFilePath,
            String productsCsvFilePath
    ) throws FileProcessingException {
        this.orderRepository = new OrderRepository();
        this.productRepository = ProductRepository.getInstance();

        orderRepository.loadFromCsv(ordersCsvFilePath);
        if(productRepository.findAll().isEmpty()){
            productRepository.loadFromCsv(productsCsvFilePath);
        }
    }

    public List<Order> processOrders() throws BusinessException {
        List<Order> orders = orderRepository.getOrders();

        if(processedOrders.isEmpty()){
            for (Order order : orders) {
                if (processOrder(order)) {
                    processedOrders.add(order);
                }
            }
        }

        return processedOrders;
    }

    public boolean processOrder(Order order) {
        if (order.getId() <= 0) {
            handleFailure(new InvalidOrderException("Código de identificação do pedido deve ser maior que 0 (zero)"));
            return false;
        }

        double revenueOfCurrentOrder = 0.0;
        Map<Product, Integer> quantityOfEachProductInCurrentOrder = new HashMap<>();

        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() <= 0) {
                handleFailure(new InvalidOrderItemException(
                        "Quantidade insuficiente: O item com código de identificação " + item.getProductId() +
                                " não possui o valor mínimo de 1 (uma) unidade para o pedido."
                ));
                return false;
            }

            Product product = productRepository.findById(item.getProductId());

            if (product == null) {
                String errorMessage =
                        "Produto não encontrado: " +
                                "O item com código de identificação " + item.getProductId() +
                                " não foi encontrado no catálogo de produtos.";

                handleFailure(new ProductNotFoundException(errorMessage));
                return false;
            }

            if (!product.hasStock() || product.getStock() < item.getQuantity()) {
                String errorMessage =
                        "Estoque insuficiente: " +
                                "O produto " + product.getName() + " não possui unidades disponíveis no momento.";


                handleFailure(new InsufficientStockException(errorMessage));
                return false;
            }

            item.setUnitPrice(product.getPrice());
            item.setSubtotal();
            revenueOfCurrentOrder += item.getSubtotal();
            quantityOfEachProductInCurrentOrder.put(product, item.getQuantity());
        }

        handleSuccess(revenueOfCurrentOrder, quantityOfEachProductInCurrentOrder);
        return true;
    }

    private void handleFailure(BusinessException be) {
        if (strictMode) {
            throw be;
        }

        failureCount++;
    }

    private void handleSuccess(
            Double revenueOfCurrentOrder,
            Map<Product, Integer> quantityOfEachProductInCurrentOrder
    ) {
        successCount++;
        addToTotalRevenue(revenueOfCurrentOrder);

        for (Map.Entry<Product, Integer> entry : quantityOfEachProductInCurrentOrder.entrySet()) {
            entry.getKey().decreaseStock(entry.getValue());
        }
    }

    public Integer getSuccessCount() {
        return successCount;
    }

    public Integer getFailureCount() {
        return failureCount;
    }

    public Double getTotalRevenue() {
        return totalRevenue;
    }

    private void addToTotalRevenue(Double amount) {
        this.totalRevenue += amount;
    }
}
