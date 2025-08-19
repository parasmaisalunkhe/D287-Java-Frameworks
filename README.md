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


Note: Make sure the sample inventory is added only when both the part and product lists are empty. When adding the sample inventory appropriate for the store, the inventory is stored in a set so duplicate items cannot be added to your products. When duplicate items are added, make a “multi-pack” part.


F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
*  The “Buy Now” button must be next to the buttons that update and delete products.
* The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
*  Display a message that indicates the success or failure of a purchase.


G.  Modify the parts to track maximum and minimum inventory by doing the following:
*  Add additional fields to the part entity for maximum and minimum inventory.
*  Modify the sample inventory to include the maximum and minimum fields.
*  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
*  Rename the file the persistent storage is saved to.
*  Modify the code to enforce that the inventory is between or at the minimum and maximum value.


H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
*  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
*  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
*  Display error messages when adding and updating parts if the inventory is greater than the maximum.


I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.


J.  Remove the class files for any unused validators in order to clean your code.


K.  Demonstrate professional communication in the content and presentation of your submission.