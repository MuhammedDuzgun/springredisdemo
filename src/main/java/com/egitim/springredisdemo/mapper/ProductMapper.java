package com.egitim.springredisdemo.mapper;

import com.egitim.springredisdemo.entity.Product;
import com.egitim.springredisdemo.request.CreateProductRequest;
import com.egitim.springredisdemo.response.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product mapToProduct(CreateProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setCategory(request.category());
        product.setQuantity(request.quantity());
        product.setPrice(request.price());
        return product;
    }

    public ProductResponse mapToProductResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setCategory(product.getCategory());
        response.setQuantity(product.getQuantity());
        response.setPrice(product.getPrice());
        return response;
    }

}
