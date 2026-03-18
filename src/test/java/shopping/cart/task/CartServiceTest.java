package shopping.cart.task;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import shopping.cart.service.CartService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class CartServiceTest {

    @InjectMocks
    CartService cartService ;

    @Test
    void getTotalPriceOfProducts1(){
        List<String> products = List.of("Apple","Apple","Orange","Apple");
        String cartTotal = cartService.getCartTotalWithDiscount(products, false);
        assertThat(cartTotal).isEqualTo("£2.05");
    }

    @Test
    void getTotalPriceOfProducts2(){
        List<String> products = List.of("Apple","Orange","Apple");
        String cartTotal = cartService.getCartTotalWithDiscount(products, false);
        assertThat(cartTotal).isEqualTo("£1.45");
    }

    @Test
    void getTotalPriceOfProductsWithApplesOffer(){
        List<String> products = List.of("Apple","Apple","Orange","Apple");
        String cartTotal = cartService.getCartTotalWithDiscount(products, true);
        assertThat(cartTotal).isEqualTo("£1.45");
    }

    @Test
    void getTotalPriceOfProductsWithApplesOfferWith7Count(){
        List<String> products = List.of("Apple","Apple","Apple","Apple","Apple","Apple","Orange","Apple");
        String cartTotal = cartService.getCartTotalWithDiscount(products, true);
        assertThat(cartTotal).isEqualTo("£2.65");
    }

    @Test
    void getTotalPriceOfProductsWithOrangesOfferWith8Count(){
        List<String> products = List.of("Orange","Orange","Orange","Orange","Orange","Orange","Orange","Apple","Orange");
        String cartTotal = cartService.getCartTotalWithDiscount(products, true);
        assertThat(cartTotal).isEqualTo("£2.10");
    }



    @Test
    void getTotalPriceOfProductsWithOrangesAndAppleOfferWith8Count(){
        List<String> products = List.of("Orange","Orange","Orange","Orange","Orange","Orange","Orange","Apple","Apple","Orange");
        String cartTotal = cartService.getCartTotalWithDiscount(products, true);
        assertThat(cartTotal).isEqualTo("£2.10");
    }
}
