package com.jtspringproject.JtSpringProject.controller;

import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.User;
import com.jtspringproject.JtSpringProject.services.userService;
import com.jtspringproject.JtSpringProject.services.productService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    @Mock
    private userService userService;

    @Mock
    private productService productService;

    @InjectMocks
    private UserController userController;

    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
    }

    @Test
    public void testRegisterUser() throws Exception {
        mockMvc.perform(get("/register"))
                .andExpect(status().isOk())
                .andExpect(view().name("register"));
    }

    @Test
    public void testBuy() throws Exception {
        mockMvc.perform(get("/buy"))
                .andExpect(status().isOk())
                .andExpect(view().name("buy"));
    }

    @Test
    public void testUserLogin() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(view().name("userLogin"));
    }

    @Test
    public void testIndexPage() throws Exception {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("username"))
                .andExpect(model().attributeExists("products"));
    }

    @Test
    public void testGetProducts() throws Exception {
        when(productService.getProducts()).thenReturn(List.of(new Product()));
        mockMvc.perform(get("/user/products"))
                .andExpect(status().isOk())
                .andExpect(view().name("uproduct"))
                .andExpect(model().attributeExists("products"));
    }

    @Test
    public void testRegisterNewUser() throws Exception {
        User user = new User();
        user.setUsername("testUser");
        when(userService.checkUserExists(any())).thenReturn(false);
        mockMvc.perform(post("newuserregister").param("username", "testUser").param("email", "testEmail").param("password", "testPassword").param("address", "testAddress"))
                .andExpect(status().isOk())
                .andExpect(view().name("userLogin"));
    }

    @Test
    public void testRegisterNewUserExistingUser() throws Exception {
        User user = new User();
        user.setUsername("testUser");
        when(userService.checkUserExists(any())).thenReturn(true);
        mockMvc.perform(post("newuserregister").param("username", "testUser").param("email", "testEmail").param("password", "testPassword").param("address", "testAddress"))
                .andExpect(status().isOk())
                .andExpect(view().name("register"))
                .andExpect(model().attributeExists("msg"));
    }

    @Test
    public void testProfileDisplay() throws Exception {
        String username = "testUser";
        User user = new User();
        user.setUsername(username);
        when(userService.getUserByUsername(any())).thenReturn(user);
        mockMvc.perform(get("/profileDisplay"))
                .andExpect(status().isOk())
                .andExpect(view().name("updateProfile"))
                .andExpect(model().attributeExists("userid"))
                .andExpect(model().attributeExists("username"))
                .andExpect(model().attributeExists("email"))
                .andExpect(model().attributeExists("password"))
                .andExpect(model().attributeExists("address"));
    }

    @Test
    public void testUpdateUserProfile() throws Exception {
        int userid = 1;
        String username = "testUser";
        String email = "testEmail";
        String password = "testPassword";
        String address = "testAddress";
        User updatedUser = new User();
        updatedUser.setId(userid);
        updatedUser.setUsername(username);
        updatedUser.setEmail(email);
        updatedUser.setPassword(password);
        updatedUser.setAddress(address);
        when(userService.updateUserProfile(any(), any(), any(), any(), any())).thenReturn(updatedUser);
        mockMvc.perform(post("/updateuser").param("userid", String.valueOf(userid)).param("username", username).param("email", email).param("password", password).param("address", address))
                .andExpect(status().isFound())
                .andExpect(view().name("redirect:/"));
    }

    @Test
    public void testUpdateUserProfileNullUser() throws Exception {
        int userid = 1;
        String username = "testUser";
        String email = "testEmail";
        String password = "testPassword";
        String address = "testAddress";
        when(userService.updateUserProfile(any(), any(), any(), any(), any())).thenReturn(null);
        mockMvc.perform(post("/updateuser").param("userid", String.valueOf(userid)).param("username", username).param("email", email).param("password", password).param("address", address))
                .andExpect(status().isOk())
                .andExpect(view().name("updateProfile"))
                .andExpect(model().attributeExists("msg"));
    }
}