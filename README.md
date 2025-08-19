<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS
A.  Create your subgroup and project by logging into GitLab using the web link provided and using the “GitLab How-To” web link, and do the following:

*  Clone the project to the IDE.

*  Commit with a message and push when you complete each of the tasks listed below (e.g., parts C to J).


Note: You may commit and push whenever you want to back up your changes, even if a task is not complete.


*  Submit a copy of the Git repository URL and a copy of the repository branch history retrieved from your repository, which must include the commit messages and dates.


Note: Wait until you have completed all the following prompts before you create your copy of the repository branch history.


B.  Create a README file that includes notes describing where in the code to find the changes you made for each of parts C to J. Each note should include the prompt, file name, line number, and change.


C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

Modified mainscreen.html in src/main/resources/templates
* Line 19: ```<h1>Shop</h1>``` to```<h1>Bike Shop</h1>```
* Line 21: ```<h1>Parts</h1>``` to```<h1>Bike Parts</h1>```
* Line 53: ```<h1>Products</h1>``` to```<h1>Bike Products</h1>```

Note: Do not remove any elements that were included in the screen. You may add any additional elements you would like or any images, colors, and styles, although it is not required.


D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

* Created new aboutpage.html
```
    <!DOCTYPE html>
      <html lang="en" xmlns:th="http://www.thymeleaf.org">
      <head>
          <meta charset="UTF-8">
    
          <!-- Required meta tags -->
          <meta charset="utf-8">
          <meta name="viewport" content="width=device-width, initial-scale=1">
    
          <!-- Bootstrap CSS -->
          <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet"
                integrity="sha384-1BmE4kWBq78iYhFldvKuhfTAU6auU8tT94WrHftjDbrCEXSU1oBoqyl2QvZ6jIW3"
                crossorigin="anonymous">
    
          <title>About Us</title>
      </head>
      <body>
    
      <!-- Header -->
      <header class="bg-dark text-white text-center py-5">
          <h1>Welcome to Velocity Bicycle Shop</h1>
          <p class="lead">Your trusted local bike shop since 1995</p>
      </header>
    
      <!-- About Section -->
      <section class="container my-5">
          <div class="row justify-content-center">
              <div class="col-md-10">
                  <h2>About Us</h2>
                  <p>
                      At <strong>Velocity Bicycle Shop</strong>, we believe that every ride should be smooth, safe, and enjoyable.
                      Since opening our doors in 1995, we’ve proudly served our community by offering high-quality bicycles,
                      expert repairs, and friendly advice for riders of all levels.
                  </p>
                  <p>
                      Whether you’re a daily commuter, a weekend explorer, or a competitive cyclist, our team of passionate
                      riders is here to help you find the perfect bike and keep it running at its best. We carry top brands,
                      offer custom fittings, and provide full-service repairs in our professional workshop.
                  </p>
                  <p class="fw-bold">Come ride with us and experience the joy of cycling!</p>
              </div>
          </div>
      </section>
    
      <!-- Footer -->
      <footer class="bg-light text-center py-4">
          <a th:href="@{/mainscreen}" class="btn btn-primary btn-sm mb-3">Home Page</a>
          <p class="mb-0">&copy; 2025 Velocity Bicycle Shop. All rights reserved.</p>
      </footer>
    
      </body>
      </html>
```
* Created a new Controller Page:
```
package com.example.demo.controllers;  
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class AboutPageController {
    @GetMapping("/aboutpage.html")
    public String showAboutPagePart(){
        return "aboutpage.html";
    }
}
```
* Added Button link in aboutpage.html to mainscreen.html on line 47
```<a th:href="@{/mainscreen}" class="btn btn-primary btn-sm mb-3">Home Page</a>```
* Added Buttun link in mainscreen.html to aboutpage.html on line 89
```<a th:href="@{/aboutpage.html}" class="btn btn-primary btn-sm mb-3">About Page</a>```

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

* Added the following code to BootStrapData.java in com/example/demo/bootstrap in the run() function lines 43-111

```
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
        
        InhousePart o2 = new InhousePart();
        o2.setName("SRAM GX Chain");
        o2.setInv(15);
        o2.setPrice(50.0);
        o2.setId(2);

        InhousePart o3 = new InhousePart();
        o3.setName("Campagnolo Crankset");
        o3.setInv(8);
        o3.setPrice(120.0);
        o3.setId(3);

        InhousePart o4 = new InhousePart();
        o4.setName("Shimano Ultegra Cassette");
        o4.setInv(20);
        o4.setPrice(80.0);
        o4.setId(4);
        
        InhousePart o5 = new InhousePart();
        o5.setName("FSA Handlebar");
        o5.setInv(10);
        o5.setPrice(45.0);
        o5.setId(5);
        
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
```

* Part.java lines 53-55 and Product.java 50-52:
```
public void multiProduct() {
    this.setName(this.getName() + " (multi)");
}
```


* AddProductController lines 93-107:
```
for (Product thing : listProducts) {
   if (thing.getName().equals(product.getName())) {
       verify = true;
        } else {
            verify = false;
        }
   }

   if (verify) {
      product.multiProduct();
      listProducts.add(product);
   } else {
      listProducts.add(product);
   }
```

* AddProductController.java lines 19-20 and AddOutsourcedPartController.java 21-22 and AddInhousePartController.java 20-12:
```
import java.util.HashSet;
import java.util.Set;
```
* AddProductController lines 35-36 and AddOutsourcedPartController 34-35 and AddInhousePartController.java 32-33:
```
private Set<Part> listParts = new HashSet<>();
private boolean verify = false;
```

* AddOutsourcedPartController lines 53-55:
```
for (Part thing : listParts) {
    if (thing.getName().equals(part.getName())) {
        verify = true;
    } else {
        verify = false;
    }
}

if (verify) {
     part.multiPart();
     listParts.add(part);
} else {
     listParts.add(part);
}
```

* AddInhousePartController.java lines 51-64:
```
for (Part thing : listParts) {
    if (thing.getName().equals(part.getName())) {
        verify = true;
    } else {
        verify = false;
    }
}

if (verify) {
    part.multiPart();
    listParts.add(part);
} else {
    listParts.add(part);
}
```
Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.


F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
*  The “Buy Now” button must be next to the buttons that update and delete products.
* The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
*  Display a message that indicates the success or failure of a purchase.

* Create a new HTML file confimationbuynow.html in templates directory with the following code:
```
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Confirmation Buy Now</title>
</head>
<body>
<h1>Classic Auto Store</h1>
    <p>Congratulations! Your purchase was successful.</p>
    <a href="http://localhost:8080">Back to the Main Screen</a>
</body>
</html>
```

* Create a new HTML file unsuccessfulbuynow.html in templates directory with the following code: 
```
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Unsuccessful Buy Now</title>
</head>
<body>
<h1>Classic Auto Store</h1>
    <p>You did not successfully buy this product because its inventory is 0.</p>
    <a href="http://localhost:8080">Back to the Main Screen</a>
</body>
</html>
```

* Line 83 im mainscreen.html add ```<a th:href="@{/decrementProduct(productID=${tempProduct.id})}" class="btn btn-primary btn-sm mb-3">Buy Now</a>```
* AddProductController.java 130-142:
```
@GetMapping("/decrementProduct")
public String decrementProduct(@RequestParam("productID") int theId, Model theModel) {
    ProductService repo = context.getBean(ProductServiceImpl.class);
    Product product3 = repo.findById(theId);
    int inv = product3.getInv();
    if (inv > 0) {
        product3.setInv(inv - 1);
        repo.save(product3);
        return "confirmationbuynow";
    } else {
        return "unsuccessfulbuynow";
    }
}
```

G.  Modify the parts to track maximum and minimum inventory by doing the following:
*  Add additional fields to the part entity for maximum and minimum inventory.
*  Modify the sample inventory to include the maximum and minimum fields.
*  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
*  Rename the file the persistent storage is saved to.
*  Modify the code to enforce that the inventory is between or at the minimum and maximum value.

* Created ValidMinMax with the following code:
```
package com.example.demo.validators;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Constraint(validatedBy = {MinMaxValidator.class})
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidMinMax {
    String message() default "Inventory must be between min and max";
    Class<?> [] groups() default {};
    Class<? extends Payload> [] payload() default {};
}
```

* Added this on lines 24-26 of InhousePartForm.html and OutsourcedPartForm.html:
```
<p>Max Inv: <input type="text" th:field="*{max_inv}" placeholder="Max Inventory" class="form-control mb-4 col-4"/></p>

<p>Min Inv: <input type="text" th:field="*{min_inv}" placeholder="Min Inventory" class="form-control mb-4 col-4"/></p>
```

* Added this on lines 38-39 of mainscreen.html:
```
<th>Max Inventory</th>
<th>Min Inventory</th>
```
* Added this on lines 48-49 of mainscreen.html:
```
<td th:text="${tempPart.max_inv}">1</td>
<td th:text="${tempPart.min_inv}">1</td>
```

* Modified Line 6 of application.properties:
```spring.datasource.url=jdbc:h2:file:~/classic-auto-store```
* Added the following methods to Part.java:
```
public int getMax_inv() {
    return max_inv;
}

public void setMax_inv(int max_inv) {
    this.max_inv = max_inv;
}

public int getMin_inv() {
    return min_inv;
}

public void setMin_inv(int min_inv) {
    this.min_inv = min_inv;
}
```
H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
*  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
*  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
*  Display error messages when adding and updating parts if the inventory is greater than the maximum.
* Created MinMaxValidator with the following code:
```
package com.example.demo.validators;

import com.example.demo.domain.Part;
import org.springframework.beans.BeanWrapperImpl;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class MinMaxValidator implements ConstraintValidator<ValidMinMax, Part> {


    @Override
    public void initialize(ValidMinMax constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }


    @Override
    public boolean isValid(Part part, ConstraintValidatorContext constraintValidatorContext) {
        constraintValidatorContext.disableDefaultConstraintViolation();

        return constraintMin(part, constraintValidatorContext) && constraintMax(part, constraintValidatorContext);
    }

    //validates whether inventory is greater than the minimum
    public boolean constraintMin(Part part, ConstraintValidatorContext constraintValidatorContext) {
        if (part.getInv() < part.getMin_inv()) {
            constraintValidatorContext.buildConstraintViolationWithTemplate("Inventory must be greater than min.").addConstraintViolation();
            return false;
        }
        return true;
    }

    //validates whether inventory is less than the maximum
    public boolean constraintMax(Part part, ConstraintValidatorContext constraintValidatorContext) {
        if (part.getInv() > part.getMax_inv()) {
            constraintValidatorContext.buildConstraintViolationWithTemplate("Inventory must be less than max.").addConstraintViolation();
            return false;
        }
        return true;
    }
}
```

I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

* Added the following code to PartTest:
```
@Test void getMax_inv() { 
        int max_inv = 10; partIn.setMax_inv(max_inv);
        assertEquals(max_inv, partIn.getMax_inv());
        partOut.setMax_inv(max_inv);
        assertEquals(max_inv, partOut.getMax_inv()); 
    }
    
    @Test
    void getMin_inv() {
        int min_inv = 10;
        partIn.setMin_inv(min_inv);
        assertEquals(min_inv, partIn.getMin_inv());
        partOut.setMin_inv(min_inv);
        assertEquals(min_inv, partOut.getMin_inv());
    }

    @Test
    void setMax_inv() {
        int max_inv = 10;
        partIn.setMax_inv(max_inv);
        assertEquals(max_inv, partIn.getMax_inv());
        partOut.setMax_inv(max_inv);
        assertEquals(max_inv, partOut.getMax_inv());
    }

    @Test
    void setMin_inv() {
        int min_inv = 10;
        partIn.setMin_inv(min_inv);
        assertEquals(min_inv, partIn.getMin_inv());
        partOut.setMin_inv(min_inv);
        assertEquals(min_inv, partOut.getMin_inv());
    }
```

J.  Remove the class files for any unused validators in order to clean your code.
* Unused DeletePartValidator.java (deleted) Line: 1-26 (deleted) Deleted

K.  Demonstrate professional communication in the content and presentation of your submission.