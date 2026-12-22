package org.skepro.article.skyshop;

public class FixPriceProduct extends Product {

    public FixPriceProduct(String productName){
        super(productName);     // Немного не понимаю
    }


    @Override
    public int getCostProduct (){
        return FIXED_PRICE;
    }
    private static final int FIXED_PRICE = 30;
    public String toString(){
        return  this.productName + ": " + "Фиксированная цена " + FIXED_PRICE;
    }
    @Override
    public boolean isSpecial() {
        return true;
    }


}
