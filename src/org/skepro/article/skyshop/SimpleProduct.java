package org.skepro.article.skyshop;

public class SimpleProduct extends Product {
    private final int costProduct;
public SimpleProduct(String productName,int costProduct){
    super(productName);
    if (costProduct <= 0) {
        throw new RuntimeException("неправильная цена");
    }
    this.costProduct = costProduct;
}
    @Override
    public int getCostProduct() {
        return costProduct;
    }
    public String toString(){
        return  this.productName + ": " + this.costProduct;
    }
    @Override
    public boolean isSpecial() {
        return false;
    }

}
