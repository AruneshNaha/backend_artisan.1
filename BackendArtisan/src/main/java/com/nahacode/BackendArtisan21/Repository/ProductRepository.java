package com.nahacode.BackendArtisan21.Repository;

import com.nahacode.BackendArtisan21.Models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Page<Product> findAll(Pageable pageable);                     // top overall (with sort)
    Page<Product> findByCategoryId(Integer categoryId, Pageable pageable); // top by category

}
