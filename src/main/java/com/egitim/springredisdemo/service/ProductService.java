package com.egitim.springredisdemo.service;

import com.egitim.springredisdemo.entity.Product;
import com.egitim.springredisdemo.exception.ResourceNotFoundException;
import com.egitim.springredisdemo.mapper.ProductMapper;
import com.egitim.springredisdemo.repository.ProductRepository;
import com.egitim.springredisdemo.request.CreateProductRequest;
import com.egitim.springredisdemo.response.ProductResponse;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    //get product by id
    @Cacheable(value = "products", key = "#id")
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        return productMapper.mapToProductResponse(product);
    }

    //create product
    @CachePut(value = "products", key = "#result.id")
    public ProductResponse createProduct(CreateProductRequest request) {
        return productMapper.mapToProductResponse(productRepository.save(productMapper.mapToProduct(request)));
    }

    //delete product
    @Transactional
    @CacheEvict(value = "products", key = "#id")
    public String deleteProductById(Long id) {
        Product productToDelete = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        productRepository.delete(productToDelete);
        return "Product deleted";
    }
}
