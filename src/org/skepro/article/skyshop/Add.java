package org.skepro.article.skyshop;
import java.util.Arrays;
import org.skepro.article.Article;
import org.skepro.article.SearchEngine;
import org.skepro.article.Searchable;

public class Add {

    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        SearchEngine review = new SearchEngine(9);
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

        review.add(a);
        review.add(b);
        review.add(c);
        review.add(d);
        review.add(f);
        review.add(g);

        Article article1 = new Article("Новые игрушки", "Плюшевая игрушка, машинка и мячик.");
        Article article2 = new Article("Мебель", "Деревянный стол.");
        Article article3 = new Article("Все остальное", "Корзинка и ключ.");

        review.add(article1);
        review.add(article2);
        review.add(article3);

        System.out.println("Поиск по слову (ключ) :");
        printResults(review.search("ключ"));

        System.out.println("Поиск по слову (игрушка) :");
        printResults(review.search("игрушка"));

        System.out.println("Поиск по слову  (стол) :");
        printResults(review.search("стол"));


    }
    private static void printResults(Searchable[] results) {
        for (Searchable item : results) {
            if (item != null) {
                System.out.println("- " + item.getStringRepresentation());
            }
        }
    }


}
