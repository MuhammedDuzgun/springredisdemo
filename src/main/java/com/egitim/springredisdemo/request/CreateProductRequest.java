package com.egitim.springredisdemo.request;

public record CreateProductRequest (
        String name,
        String category,
        int quantity,
        Double price
) {
}
