package org.ayush.jpain28minutes;

import org.ayush.jpain28minutes.entity.Product;
import org.ayush.jpain28minutes.repo.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
class JpaIn28MinutesApplicationTests {

    @Autowired
    ProductRepository productRepository;
    @Test
    void contextLoads() {
    }

    @Test
    public void testCreate() {
        Product product = new Product();
        product.setId(1);
        product.setName("charger");
        product.setDesc("Charger to charge");
        product.setPrice(1000d);
        productRepository.save(product);
    }
}
