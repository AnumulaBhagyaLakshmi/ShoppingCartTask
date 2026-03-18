package shopping.cart.service;

import shopping.cart.module.Products;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class CartService {

    public String getCartTotal(List<String> products) {
        BigDecimal totalPrice = products.stream()
                .map(this::findCostOfEachProduct)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return getFormattedPrice(totalPrice);
    }

    private BigDecimal findCostOfEachProduct(String productName){
        Products[] values = Products.values();
        return Arrays.stream(values)
                .filter(product -> product.getName().equals(productName))
                .map(Products::getPrice).findFirst().get();
    }

    private String getFormattedPrice(BigDecimal totalPrice){
        NumberFormat gbFormat = NumberFormat.getCurrencyInstance(Locale.UK);
        return gbFormat.format(totalPrice);
    }

}
