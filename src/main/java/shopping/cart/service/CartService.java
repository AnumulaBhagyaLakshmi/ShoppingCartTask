package shopping.cart.service;

import shopping.cart.module.Products;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class CartService {

    public String getCartTotalWithDiscount(List<String> products, boolean offerActive) {

        Long sizeOfApplesToBeCharged = applesOfferBuyOneGetOneFree(products, offerActive, "Apple");
        Long sizeOfOrangesToBeCharged = orangeOfferBuy3For2(products, offerActive, "Orange");

        BigDecimal eachApplePrice = findCostOfEachProduct("Apple"); //1
        BigDecimal eachOrangePrice = findCostOfEachProduct("Orange"); //7

        BigDecimal applesPrice = getCartTotalWithDiscount(sizeOfApplesToBeCharged, eachApplePrice);
        BigDecimal orangesPrice = getCartTotalWithDiscount(sizeOfOrangesToBeCharged, eachOrangePrice);

        BigDecimal total = applesPrice.add(orangesPrice);
        return getFormattedPrice(total);
    }

    private BigDecimal getCartTotalWithDiscount(Long numberOfProducts, BigDecimal qualityOfProduct) {
        return qualityOfProduct.multiply(BigDecimal.valueOf(numberOfProducts));
    }

    private Long applesOfferBuyOneGetOneFree(List<String> products, boolean offerActive, String productName) {
        long applesCount = products.stream().filter(t -> t.equals(productName)).count();
        if (offerActive) {
            long div = applesCount / 2;
            long ref = applesCount % 2;
            return div + ref;
        }
        return applesCount;
    }

    private long orangeOfferBuy3For2(List<String> products, boolean offerActive, String productName) {
        int orangeCount = Math.toIntExact(products.stream().filter(t -> t.equals(productName)).count());
        if (offerActive) {
            if(orangeCount %3 == 0){
                int tempCount = orangeCount / 3;
                return tempCount * 2;
            }
            else {
                int groupsOfThree = orangeCount / 3;
                int remainingItems = orangeCount % 3;
               return (groupsOfThree * 2) + remainingItems;
            }
        }
        return orangeCount;
    }

    private BigDecimal findCostOfEachProduct(String productName) {
        Products[] values = Products.values();
        return Arrays.stream(values)
                .filter(product -> product.getName().equals(productName))
                .map(Products::getPrice).findFirst().get();
    }

    private String getFormattedPrice(BigDecimal totalPrice) {
        NumberFormat gbFormat = NumberFormat.getCurrencyInstance(Locale.UK);
        return gbFormat.format(totalPrice);
    }

}
