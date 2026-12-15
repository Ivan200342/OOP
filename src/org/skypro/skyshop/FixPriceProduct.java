package org.skypro.skyshop;

public class FixPriceProduct extends Product {
    final String productName;

    public FixPriceProduct(String productName){
        super(productName);     // Немного не понимаю
        this.productName = productName;
    }
    public int getCostProduct (){
        return costProduct;
    }
    private static final int costProduct = 30;
    public String toString(){
        return " Имя продукта с фиксированной ценой " + this.productName + ": " + "Фиксорованная цена " + costProduct;
    }
    @Override
    public boolean isSpecial() {
        return true;
    }
}
