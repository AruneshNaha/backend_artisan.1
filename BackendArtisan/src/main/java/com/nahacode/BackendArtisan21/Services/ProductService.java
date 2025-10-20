package com.nahacode.BackendArtisan21.Services;

import com.nahacode.BackendArtisan21.Models.Product;
import com.nahacode.BackendArtisan21.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // Add the product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get all products with pagination
    public List<Product> getAllProducts(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("price").descending());
        return repository.findAll(pageable).getContent();
    }

    // Get top products overall
    public List<Product> topOverall(int limit) {
        Sort sort = Sort.by(Sort.Direction.DESC, "rating");
        return repository.findAll(PageRequest.of(0, limit, sort)).getContent();
    }

    // Get top products by category
    public List<Product> topByCategory(int categoryId, int limit) {
        Sort sort = Sort.by("rating").descending().and(Sort.by("releaseDate").descending());
        return repository.findByCategoryId(categoryId, PageRequest.of(0, limit, sort)).getContent();
    }

    public Product getProductByID(int id){
        return repository.findById(id).orElse(null);
    }

    public List<Product> getProductsByCategoryID(int categoryId) {
        Sort sort = Sort.by("rating").descending().and(Sort.by("releaseDate").descending());
        return repository.findByCategoryId(categoryId, Pageable.unpaged()).getContent();
    }

    public Product editProduct(Product product){
        Product existingProduct = repository.findById(product.getId()).orElse(null);
        if(existingProduct != null){
            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setRating(product.getRating());
            existingProduct.setImagesUrl(product.getImagesUrl());
            existingProduct.setCategoryId(product.getCategoryId());
            existingProduct.setSellerID(product.getSellerID());

            return repository.save(existingProduct);
        } else {
            return null;
        }
    }

    public void deleteProduct(int id) {
        Product product = repository.findById(id).orElse(null);
        if(product == null) {
            return;
        }
        repository.deleteById(id);
    }
}
