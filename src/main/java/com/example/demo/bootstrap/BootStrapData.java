package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.*;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outsourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }

        Set<InhousePart> sampleParts = new HashSet<>();
        Set<Product> sampleProducts = new HashSet<>();

        InhousePart p1 = new InhousePart();
        p1.setName("Intel Core i7-12700K CPU");
        p1.setInv(25);
        p1.setPrice(320.0);
        p1.setId(1);
        p1.setMax_inv(100);
        p1.setMin_inv(1);

        InhousePart p2 = new InhousePart();
        p2.setName("NVIDIA RTX 4070 GPU");
        p2.setInv(15);
        p2.setPrice(599.0);
        p2.setId(2);
        p2.setMax_inv(100);
        p2.setMin_inv(1);

        InhousePart p3 = new InhousePart();
        p3.setName("Corsair Vengeance 16GB RAM");
        p3.setInv(40);
        p3.setPrice(75.0);
        p3.setId(3);
        p3.setMax_inv(100);
        p3.setMin_inv(1);

        InhousePart p4 = new InhousePart();
        p4.setName("Samsung 980 Pro 1TB SSD");
        p4.setInv(30);
        p4.setPrice(120.0);
        p4.setId(4);
        p4.setMax_inv(100);
        p4.setMin_inv(1);

        InhousePart p5 = new InhousePart();
        p5.setName("ASUS ROG Strix Motherboard");
        p5.setInv(12);
        p5.setPrice(250.0);
        p5.setId(5);
        p5.setMax_inv(100);
        p5.setMin_inv(1);

// Prebuilt Computers as Products
        Product computer1 = new Product(1,"Dell XPS 15 Laptop", 1800.0, 10);
        Product computer2 = new Product(2,"HP Omen Gaming Desktop", 2200.0, 8);
        Product computer3 = new Product(3,"Lenovo ThinkPad X1 Carbon", 1600.0, 15);
        Product computer4 = new Product(4,"Apple MacBook Pro 14", 2500.0, 12);
        Product computer5 = new Product(5,"Custom Gaming PC (RTX 4070 + i7)", 2000.0, 6);

// Add to sets
        sampleProducts.add(computer1);
        sampleProducts.add(computer2);
        sampleProducts.add(computer3);
        sampleProducts.add(computer4);
        sampleProducts.add(computer5);

        sampleParts.add(p1);
        sampleParts.add(p2);
        sampleParts.add(p3);
        sampleParts.add(p4);
        sampleParts.add(p5);

        System.out.println("Set: " + sampleProducts);


        if (partRepository.count() == 0 && productRepository.count() == 0) {
            for (Product product : sampleProducts) {
                System.out.println(product.getName());
                productRepository.save(product);
            }

            for (Part part : sampleParts) {
                System.out.println(part.getName());
                partRepository.save(part);
            }
        }
        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products" + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts" + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
