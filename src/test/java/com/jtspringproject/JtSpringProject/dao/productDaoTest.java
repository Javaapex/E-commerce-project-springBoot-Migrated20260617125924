package com.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class productDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @Mock
    private Session session;

    @InjectMocks
    private productDao productDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(session);
    }

    @Test
    public void testGetProducts() {
        // Arrange
        List<Product> products = new ArrayList<>();
        when(session.createQuery("from PRODUCT", Product.class).list()).thenReturn(products);

        // Act
        List<Product> result = productDao.getProducts();

        // Assert
        assertEquals(products, result);
    }

    @Test
    public void testGetProducts_EmptyList() {
        // Arrange
        List<Product> products = new ArrayList<>();
        when(session.createQuery("from PRODUCT", Product.class).list()).thenReturn(products);

        // Act
        List<Product> result = productDao.getProducts();

        // Assert
        assertEquals(products, result);
    }

    @Test
    public void testGetProducts_NullList() {
        // Arrange
        when(session.createQuery("from PRODUCT", Product.class).list()).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> productDao.getProducts());
    }

    @Test
    public void testAddProduct() {
        // Arrange
        Product product = new Product();
        when(session.save(any(Product.class))).thenReturn(product);

        // Act
        Product result = productDao.addProduct(product);

        // Assert
        assertEquals(product, result);
    }

    @Test
    public void testAddProduct_NullProduct() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> productDao.addProduct(null));
    }

    @Test
    public void testGetProduct() {
        // Arrange
        Product product = new Product();
        when(session.get(Product.class, 1)).thenReturn(product);

        // Act
        Product result = productDao.getProduct(1);

        // Assert
        assertEquals(product, result);
    }

    @Test
    public void testGetProduct_NotFound() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(null);

        // Act
        Product result = productDao.getProduct(1);

        // Assert
        assertNull(result);
    }

    @Test
    public void testUpdateProduct() {
        // Arrange
        Product product = new Product();
        when(session.update(any(Product.class))).thenReturn(product);

        // Act
        Product result = productDao.updateProduct(product);

        // Assert
        assertEquals(product, result);
    }

    @Test
    public void testUpdateProduct_NullProduct() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> productDao.updateProduct(null));
    }

    @Test
    public void testDeleteProduct() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(new Product());
        when(session.delete(any(Product.class))).thenReturn(true);

        // Act
        Boolean result = productDao.deleteProduct(1);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testDeleteProduct_NotFound() {
        // Arrange
        when(session.get(Product.class, 1)).thenReturn(null);

        // Act
        Boolean result = productDao.deleteProduct(1);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testDeleteProduct_NullId() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> productDao.deleteProduct(null));
    }
}