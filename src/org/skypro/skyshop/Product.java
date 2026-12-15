package org.skypro.skyshop;

public abstract class Product {
    protected final String productName;


    public String getProductName() {
        return productName;
    }

    public abstract int getCostProduct();
    public Product(String productName) {
        if(productName == null || productName.isBlank()){
            throw new IllegalArgumentException("название продукта пусто");
        }
        this.productName = productName;

    }
    public abstract boolean isSpecial();

}


