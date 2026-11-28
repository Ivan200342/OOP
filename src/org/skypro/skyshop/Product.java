package org.skypro.skyshop;

public class Product {
    private String productName;
    private int costProduct;

    public String getProductName() {
        return productName;
    }

    public int getCostProduct() {

        return costProduct;
    }
    public Product(String productName, int costProduct) {
        if(productName == null || productName.isBlank()){
            throw new IllegalArgumentException("название продукта пусто");
        }
        if(costProduct <= 0){
            throw new RuntimeException("неправильная цена");
        }
        this.productName = productName;
        this.costProduct = costProduct;
    }
    public String toString(){
        return " Имя продукта " + this.productName + ": " + "Стоимость " + this.costProduct;
    }
}


