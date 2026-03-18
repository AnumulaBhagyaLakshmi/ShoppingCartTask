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
        String cartTotal = cartService.getCartTotal(products);
        assertThat(cartTotal).isEqualTo("£2.05");
    }

    @Test
    void getTotalPriceOfProducts2(){
        List<String> products = List.of("Apple","Orange","Apple");
        String cartTotal = cartService.getCartTotal(products);
        assertThat(cartTotal).isEqualTo("£1.45");
    }
}
