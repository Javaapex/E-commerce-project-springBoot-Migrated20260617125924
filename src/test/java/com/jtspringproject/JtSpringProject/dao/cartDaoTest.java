package com.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Cart;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class cartDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartDao cartDao;

    @BeforeEach
    void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(null);
    }

    @Test
    void testAddCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().save(any(Cart.class))).thenReturn(cart);

        // Act
        Cart result = cartDao.addCart(cart);

        // Assert
        assertThat(result).isSameAs(cart);
    }

    @Test
    void testAddCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThatThrownBy(() -> cartDao.addCart(cart)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void testGetCarts() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of(new Cart()));

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).hasSize(1);
    }

    @Test
    void testGetCartsEmpty() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of());

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    void testUpdateCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().update(any(Cart.class))).thenReturn(cart);

        // Act
        cartDao.updateCart(cart);

        // Assert
        // No direct assertions possible due to transactional nature
    }

    @Test
    void testUpdateCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThatThrownBy(() -> cartDao.updateCart(cart)).isInstanceOf(NullPointerException.class);
    }

    @Test
    void testDeleteCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().delete(any(Cart.class))).thenReturn(cart);

        // Act
        cartDao.deleteCart(cart);

        // Assert
        // No direct assertions possible due to transactional nature
    }

    @Test
    void testDeleteCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThatThrownBy(() -> cartDao.deleteCart(cart)).isInstanceOf(NullPointerException.class);
    }
}