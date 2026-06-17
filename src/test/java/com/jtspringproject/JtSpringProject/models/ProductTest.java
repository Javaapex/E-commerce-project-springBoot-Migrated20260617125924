package com.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Category;
import com.jtspringproject.JtSpringProject.models.User;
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
public class ProductTest {

    @Mock
    private Category category;

    @Mock
    private User customer;

    @InjectMocks
    private Product product;

    @BeforeEach
    void setup() {
        product = new Product();
    }

    @Test
    void testGetId() {
        product.setId(1);
        assertThat(product.getId()).isEqualTo(1);
    }

    @Test
    void testSetId() {
        product.setId(1);
        assertThat(product.getId()).isEqualTo(1);
    }

    @Test
    void testGetName() {
        product.setName("Test Product");
        assertThat(product.getName()).isEqualTo("Test Product");
    }

    @Test
    void testSetName() {
        product.setName("Test Product");
        assertThat(product.getName()).isEqualTo("Test Product");
    }

    @Test
    void testGetImage() {
        product.setImage("test-image.jpg");
        assertThat(product.getImage()).isEqualTo("test-image.jpg");
    }

    @Test
    void testSetImage() {
        product.setImage("test-image.jpg");
        assertThat(product.getImage()).isEqualTo("test-image.jpg");
    }

    @Test
    void testGetCategory() {
        when(category.getId()).thenReturn(1);
        product.setCategory(category);
        assertThat(product.getCategory()).isSameAs(category);
    }

    @Test
    void testSetCategory() {
        when(category.getId()).thenReturn(1);
        product.setCategory(category);
        assertThat(product.getCategory()).isSameAs(category);
    }

    @Test
    void testGetQuantity() {
        product.setQuantity(10);
        assertThat(product.getQuantity()).isEqualTo(10);
    }

    @Test
    void testSetQuantity() {
        product.setQuantity(10);
        assertThat(product.getQuantity()).isEqualTo(10);
    }

    @Test
    void testGetPrice() {
        product.setPrice(10);
        assertThat(product.getPrice()).isEqualTo(10);
    }

    @Test
    void testSetPrice() {
        product.setPrice(10);
        assertThat(product.getPrice()).isEqualTo(10);
    }

    @Test
    void testGetWeight() {
        product.setWeight(10);
        assertThat(product.getWeight()).isEqualTo(10);
    }

    @Test
    void testSetWeight() {
        product.setWeight(10);
        assertThat(product.getWeight()).isEqualTo(10);
    }

    @Test
    void testGetDescription() {
        product.setDescription("Test Product Description");
        assertThat(product.getDescription()).isEqualTo("Test Product Description");
    }

    @Test
    void testSetDescription() {
        product.setDescription("Test Product Description");
        assertThat(product.getDescription()).isEqualTo("Test Product Description");
    }

    @Test
    void testGetCustomer() {
        when(customer.getId()).thenReturn(1);
        product.setCustomer(customer);
        assertThat(product.getCustomer()).isSameAs(customer);
    }

    @Test
    void testSetCustomer() {
        when(customer.getId()).thenReturn(1);
        product.setCustomer(customer);
        assertThat(product.getCustomer()).isSameAs(customer);
    }

    @Test
    void testSetNullCategory() {
        product.setCategory(null);
        assertThat(product.getCategory()).isNull();
    }

    @Test
    void testSetNullCustomer() {
        product.setCustomer(null);
        assertThat(product.getCustomer()).isNull();
    }

    @Test
    void testSetNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> product.setQuantity(-1));
    }

    @Test
    void testSetNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-1));
    }

    @Test
    void testSetNegativeWeight() {
        assertThrows(IllegalArgumentException.class, () -> product.setWeight(-1));
    }
}