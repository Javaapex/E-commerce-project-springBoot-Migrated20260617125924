package com.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.CartProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartProductTest {

    @Mock
    private Cart cart;

    @Mock
    private Product product;

    @InjectMocks
    private CartProduct cartProduct;

    @BeforeEach
    public void setup() {
        cartProduct = new CartProduct();
    }

    @Test
    public void testConstructorWithCartAndProduct() {
        cartProduct.setCart(cart);
        cartProduct.setProduct(product);
        CartProductId id = new CartProductId(cart.getId(), product.getId());
        assertThat(cartProduct.getId()).isEqualTo(id);
    }

    @Test
    public void testConstructorWithCartAndProductNullCart() {
        cartProduct.setProduct(product);
        assertThrows(NullPointerException.class, () -> cartProduct.getCart());
    }

    @Test
    public void testConstructorWithCartAndProductNullProduct() {
        cartProduct.setCart(cart);
        assertThrows(NullPointerException.class, () -> cartProduct.getProduct());
    }

    @Test
    public void testGetCart() {
        cartProduct.setCart(cart);
        assertThat(cartProduct.getCart()).isEqualTo(cart);
    }

    @Test
    public void testGetProduct() {
        cartProduct.setProduct(product);
        assertThat(cartProduct.getProduct()).isEqualTo(product);
    }

    @Test
    public void testSetCart() {
        Cart newCart = new Cart();
        cartProduct.setCart(newCart);
        assertThat(cartProduct.getCart()).isEqualTo(newCart);
    }

    @Test
    public void testSetProduct() {
        Product newProduct = new Product();
        cartProduct.setProduct(newProduct);
        assertThat(cartProduct.getProduct()).isEqualTo(newProduct);
    }
}