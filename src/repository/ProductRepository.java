package repository;

import exception.Exceptions.FileProcessingException;
import exception.RuntimeExceptions.InvalidProductException;
import model.Product;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository {
    Map<Long, Product> products = new HashMap<>();
    private static ProductRepository instance;

    public ProductRepository() {
    }

    public static ProductRepository getInstance(){
        if(instance == null){
            instance = new ProductRepository();
        }

        return instance;
    }

    public Product findById(long id) {
        return products.get(id);
    }

    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    public void loadFromCsv(String filePath) throws FileProcessingException {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));

            String nextLine = bufferedReader.readLine();

            double totalRev = 0.0;
            while (nextLine != null) {
                Product product = parseProduct(nextLine);

                if (products.containsKey(product.getId())) {
                    throw new FileProcessingException("Código de identificação de produto repetido dentro do CSV.");
                }

                products.put(product.getId(), product);

                nextLine = bufferedReader.readLine();
            }
        } catch (FileNotFoundException fnfe) {
            throw new FileProcessingException("Arquivo não encontrado no caminho: " + filePath, fnfe);
        } catch (IOException ioe) {
            throw new FileProcessingException("Erro ao ler o arquivo CSV.", ioe);
        }
    }

    private Product parseProduct(String line) throws FileProcessingException {
        try {
            String[] fields = line.split(",");

            long id = Long.parseLong(fields[0].trim());
            String name = fields[1].trim();
            double price = Double.parseDouble(fields[2].trim());
            int stock = Integer.parseInt(fields[3].trim());

            if (price < 0.0 || stock < 0) {
                throw new InvalidProductException("Preço ou quantidade em estoque igual ou menor que 0.");
            }

            return new Product(id, name, price, stock);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            throw new FileProcessingException("Formatação dos campos do produto errada", e);
        }
    }
}
