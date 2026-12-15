package org.skypro.skyshop;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ProductBasket {
    private Product [] basket  = new Product[5];

    public Product[] getBasket() {
        return basket;
    }

    public void productInBasket(Product product){
            for (int i = 0; i < basket.length; i++ ) {
                if(basket[i] == null) {
                    basket[i] = product;
                    return;
                }
            }
        System.out.println("Увы но карзина переролнена, часть товара не поместилась");
    }
    public int totalCostBasket() {
        int total = 0;
        if(basket != null)
        for (Product product : basket) {
            if (product != null)
            total += product.getCostProduct();
        }
        return total;

    }
    public void contentsBasket(){
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] == null){
                continue;
            }
            System.out.println(basket[i]);
        }
        System.out.println( "Итого: общая стоимоть корзины " + totalCostBasket() );
    }
    public boolean searchingProductInCart( String productName){
        if(productName == null){
            return false;
        }
        for( Product product : basket){
            if(productName.equals(product.getProductName())){
                return true;
            }
        }
        return false;

    }
    public void cleaningBasket(){
        Arrays.fill(basket, null);
        for (int i = 0; i < basket.length; i++) {
            System.out.println(basket[i]);
        }
    }
    public void  specialProduct(){
        int specialProduct = 0;
        for(Product product : basket){
            if(product.isSpecial()){
                specialProduct++;
            }
        }
        System.out.println("Специальных товаров : " + specialProduct);
    }




}
