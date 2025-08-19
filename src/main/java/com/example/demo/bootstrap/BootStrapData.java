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
        Set<Product> sampleProducts = new HashSet<Product>();

        InhousePart o1 = new InhousePart();
        o1.setName("Shimano Deore Derailleur");
        o1.setInv(12);
        o1.setPrice(70.0);
        o1.setId(1);
        o1.setMax_inv(100);
        o1.setMin_inv(1);

        InhousePart o2 = new InhousePart();
        o2.setName("SRAM GX Chain");
        o2.setInv(15);
        o2.setPrice(50.0);
        o2.setId(2);
        o2.setMax_inv(100);
        o2.setMin_inv(1);

        InhousePart o3 = new InhousePart();
        o3.setName("Campagnolo Crankset");
        o3.setInv(8);
        o3.setPrice(120.0);
        o3.setId(3);
        o3.setMax_inv(100);
        o3.setMin_inv(1);

        InhousePart o4 = new InhousePart();
        o4.setName("Shimano Ultegra Cassette");
        o4.setInv(20);
        o4.setPrice(80.0);
        o4.setId(4);
        o4.setMax_inv(100);
        o4.setMin_inv(1);

        InhousePart o5 = new InhousePart();
        o5.setName("FSA Handlebar");
        o5.setInv(10);
        o5.setPrice(45.0);
        o5.setId(5);
        o5.setMax_inv(100);
        o5.setMin_inv(1);

        Product bicycle1 = new Product(1,"Trek Domane SL 6 (Road Bike)", 3500.0, 12);
        Product bicycle2 = new Product(2,"Specialized Stumpjumper (Mountain Bike)", 4000.0, 12);
        Product bicycle3 = new Product(3,"Giant Escape 3 (Hybrid Bike)", 500.0, 14);
        Product bicycle4 = new Product(4,"Schwinn Cruiser (Cruiser Bike)", 3000.0, 19);
        Product bicycle5 = new Product(5,"Redline Proline (BMX Bike)", 400.0, 10);

        sampleProducts.add(bicycle1);
        sampleProducts.add(bicycle2);
        sampleProducts.add(bicycle3);
        sampleProducts.add(bicycle4);
        sampleProducts.add(bicycle5);

        sampleParts.add(o1);
        sampleParts.add(o2);
        sampleParts.add(o3);
        sampleParts.add(o4);
        sampleParts.add(o5);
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
