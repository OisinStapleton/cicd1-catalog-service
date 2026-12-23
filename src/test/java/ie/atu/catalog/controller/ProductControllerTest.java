package ie.atu.catalog.controller;

import ie.atu.catalog.controller.ProductController;
import ie.atu.catalog.dto.CreateProductRequest;
import ie.atu.catalog.model.Category;
import ie.atu.catalog.model.Product;
import ie.atu.catalog.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.MediaType;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;



@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean // use @MockBean on Spring Boot 3.0–3.3
    private ProductService productService;

    @Test
    void returnsProductsAsJson() throws Exception {
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(productService.getByMinPrice(price))
                .thenReturn(List.of(laptop));

        mockMvc.perform(get("/products/min-price").param("minprice", "100"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"));
        verify(productService).getByMinPrice(price);
    }

    @Test
    void missingPriceReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/products/min-price"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productService);
    }

    @Test
    void returnsProductsByCategory() throws Exception {
        Category category = new Category(1L, "Computers");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        laptop.setCategory(category);

        when(productService.getByCategoryName("Computers"))
                .thenReturn(List.of(laptop));

        mockMvc.perform(get("/products/by-category").param("name", "Computers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].category.name").value("Computers"));

        verify(productService).getByCategoryName("Computers");
    }

    @Test
    void createsProductReturnsCreated() throws Exception {
        CreateProductRequest request = new CreateProductRequest("Keyboard", new BigDecimal("79.99"), 2L);

        Product keyboard = new Product();
        keyboard.setName("Keyboard");
        keyboard.setPrice(new BigDecimal("79.99"));
        keyboard.setCategory(new Category(2L, "Accessories"));

        when(productService.createProduct(request)).thenReturn(keyboard);

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"name":"Keyboard", "price":79.99, "categoryId":2}
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Keyboard"))
                .andExpect(jsonPath("$.category.name").value("Accessories"));

        verify(productService).createProduct(request);
    }
}
