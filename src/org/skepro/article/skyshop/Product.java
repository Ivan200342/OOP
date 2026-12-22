package org.skepro.article.skyshop;

import org.skepro.article.Searchable;

public abstract class Product implements Searchable {
    protected String productName;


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
    @Override
    public String searchTerm(){
        return productName;
    }
    @Override
    public String typeContent(){
        return "PRODUCT";
    }
}


