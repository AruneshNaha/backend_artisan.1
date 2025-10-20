package com.nahacode.BackendArtisan21.Controllers;

import com.nahacode.BackendArtisan21.Models.Product;
import com.nahacode.BackendArtisan21.Services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getProducts")
    public ResponseEntity<List<Product>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        List<Product> products = productService.getAllProducts(page, size);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/getProductById/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = productService.getProductByID(id);
        return product != null ? new ResponseEntity<Product>(product, HttpStatus.OK) :
                new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    // Top N overall (default 5)
    @GetMapping("/top")
    public ResponseEntity<List<Product>> topOverall(
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(productService.topOverall(limit));
    }

    // Top N by category (default 5)
    @GetMapping("/top-by-category")
    public ResponseEntity<List<Product>> topByCategory(
            @RequestParam(defaultValue = "1") int categoryId,
            @RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(productService.topByCategory(categoryId, limit));
    }

    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product savedProduct = productService.addProduct(product);
        return savedProduct != null ? new ResponseEntity<>(savedProduct, HttpStatus.CREATED) :
                                new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
    }
}
