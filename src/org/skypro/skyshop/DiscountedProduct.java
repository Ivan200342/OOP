package org.skypro.skyshop;

public class DiscountedProduct extends Product {
    private final int costProduct;
    private final int discount;
    public DiscountedProduct(String productName,int costProduct, int discount) {
        super(productName);
        if (costProduct <= 0) {
            throw new RuntimeException("неправильная цена");
        }
        this.costProduct = costProduct;
        this.discount = discount;
    }

    @Override
    public int getCostProduct() {
        return costProduct * (100 - discount) / 100;
    }
    public String toString(){
        return " Имя продукта со скидкой " + this.productName + ": " + "Стоимость " + getCostProduct() + " скидка " + this.discount + "%";
    }
    @Override
    public boolean isSpecial() {
        return true;
    }

}
