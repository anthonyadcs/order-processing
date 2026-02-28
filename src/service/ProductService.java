package service;

import exception.Exceptions.FileProcessingException;
import model.Product;
import repository.ProductRepository;

import java.util.List;

public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(String productCsvFilePath) throws FileProcessingException {
        this.productRepository = ProductRepository.getInstance();

        if(productRepository.findAll().isEmpty()){
            productRepository.loadFromCsv(productCsvFilePath);
        }
    }

    public List<Product> getAllProductsInStock(){
        return productRepository.findAll().stream().filter(x -> x.getStock() > 0).toList();
    }
}
