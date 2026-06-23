package com.labshop.ecommerce.serve.config;

import com.labshop.ecommerce.serve.entity.Product;
import com.labshop.ecommerce.serve.entity.User;
import com.labshop.ecommerce.serve.enums.Role;
import com.labshop.ecommerce.serve.repository.ProductRepository;
import com.labshop.ecommerce.serve.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, ProductRepository productRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@labshop.com")) {
            User admin = User.builder()
                    .name("Admin")
                    .email("admin@labshop.com")
                    .passwordHash(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println("Seeded admin user: admin@labshop.com / admin123");
        }

        if (productRepository.count() == 0) {
            productRepository.save(Product.builder()
                    .name("Wireless Mouse").description("Ergonomic wireless mouse with USB receiver")
                    .price(new java.math.BigDecimal("150000")).imageUrl("https://placehold.co/400x300?text=Mouse").stock(50).build());
            productRepository.save(Product.builder()
                    .name("Mechanical Keyboard").description("RGB mechanical keyboard with blue switches")
                    .price(new java.math.BigDecimal("450000")).imageUrl("https://placehold.co/400x300?text=Keyboard").stock(30).build());
            productRepository.save(Product.builder()
                    .name("USB-C Hub").description("7-in-1 USB-C hub with HDMI, USB, SD card")
                    .price(new java.math.BigDecimal("250000")).imageUrl("https://placehold.co/400x300?text=USB+Hub").stock(40).build());
            productRepository.save(Product.builder()
                    .name("Webcam 1080p").description("Full HD webcam with built-in microphone")
                    .price(new java.math.BigDecimal("350000")).imageUrl("https://placehold.co/400x300?text=Webcam").stock(20).build());
            productRepository.save(Product.builder()
                    .name("Laptop Stand").description("Adjustable aluminum laptop stand")
                    .price(new java.math.BigDecimal("200000")).imageUrl("https://placehold.co/400x300?text=Stand").stock(35).build());
            System.out.println("Seeded 5 sample products");
        }
    }
}
