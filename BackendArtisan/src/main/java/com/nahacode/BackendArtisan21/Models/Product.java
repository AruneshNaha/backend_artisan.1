package com.nahacode.BackendArtisan21.Models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private double price;

    private int quantity;
    private double rating;
    private int categoryId;

    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "release_date", updatable = false)
    private Date releaseDate;

    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt;

    private int sellerID;

    @ElementCollection
    @CollectionTable(name = "product_reviews", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "review", length = 1000)
    private List<String> reviews = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "product_images", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "image_url")
    private List<String> imagesUrl = new ArrayList<>();

    // Helper methods
    public void addReview(String review) {
        this.reviews.add(review);
    }

    public void addImageUrl(String imageUrl) {
        this.imagesUrl.add(imageUrl);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id && Double.compare(price, product.price) == 0 && quantity == product.quantity && Double.compare(rating, product.rating) == 0 && categoryId == product.categoryId && Objects.equals(name, product.name) && Objects.equals(description, product.description) && Objects.equals(reviews, product.reviews) && Objects.equals(imagesUrl, product.imagesUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, price, quantity, rating, categoryId, reviews, imagesUrl);
    }
}
