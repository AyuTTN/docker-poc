package org.ayush.jpain28minutes.repo;

import org.ayush.jpain28minutes.entity.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Integer> {
}
