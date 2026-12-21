package org.skypro.skyshop;


import java.lang.reflect.Array;
import java.util.Arrays;

public class Add {

    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        SimpleProduct a = new SimpleProduct("Корзинка", 60);
        FixPriceProduct b = new FixPriceProduct("Ключ");
        DiscountedProduct c  = new DiscountedProduct("Машинка",200, 15);
        SimpleProduct d  = new SimpleProduct("Игрушка",30);
        DiscountedProduct f  = new DiscountedProduct("Мячик",40, 10);
        SimpleProduct g  = new SimpleProduct("Стол",90);

        System.out.println( "Метод productInBasket");
        basket.productInBasket(a);
        basket.productInBasket(b);
        basket.productInBasket(c);
        basket.productInBasket(d);
        basket.productInBasket(f);
        basket.productInBasket(g);



        System.out.println("Метод contentsBasket");
        basket.contentsBasket();
        basket.specialProduct();

        System.out.println("Метод searchingProductInCart");
        boolean isFound = basket.searchingProductInCart("Ключ");
        System.out.println(isFound);
        System.out.println("Метод cleaningBasket");
        basket.cleaningBasket();

    }


}
