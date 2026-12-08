package ru.bmstu.web.service;

import ru.bmstu.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public ProductService() {
        add(new Product("Монитор", 200, 2));
    }

    public synchronized List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public synchronized Product getById(int id) {
        for (Product item : products) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Объект не найден");
    }

    public synchronized Product add(Product item) {
        item.setId(nextId++);
        products.add(item);
        return item;
    }

    public synchronized Product update(int id, Product item) {
        Product oldItem = getById(id);
        int index = products.indexOf(oldItem);
        item.setId(id);
        products.set(index, item);
        return item;
    }

    public synchronized void delete(int id) {
        products.remove(getById(id));
    }
}
