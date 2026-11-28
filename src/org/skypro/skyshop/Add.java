package org.skypro.skyshop;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Add {

    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        Product a = new Product("Корзинка", 60);
        Product b = new Product("Ключ",  20);
        Product c  = new Product("Машинка",200);
        Product d  = new Product("Игрушка",30);
        Product f  = new Product("Мячик",40);
        Product g  = new Product("Стол",90);

        System.out.println( "Метод productInBasket");
        basket.productInBasket(a);
        basket.productInBasket(b);
        basket.productInBasket(c);
        basket.productInBasket(d);
        basket.productInBasket(f);
        basket.productInBasket(g);



        System.out.println("Метод contentsBasket");
        basket.contentsBasket();

        System.out.println("Метод searchingProductInCart");
        boolean isFound = basket.searchingProductInCart("Ключ");
        System.out.println(isFound);
        System.out.println("Метод cleaningBasket");
        basket.cleaningBasket();

    }


}
