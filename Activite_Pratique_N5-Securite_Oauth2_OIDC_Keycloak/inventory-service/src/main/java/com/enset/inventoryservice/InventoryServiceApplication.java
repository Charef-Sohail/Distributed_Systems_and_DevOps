package com.enset.inventoryservice;

import com.enset.inventoryservice.entities.Product;
import com.enset.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
					.id("P01")
					.name("Computer")
					.price(2300)
					.quantity(4)
					.build());
			productRepository.save(Product.builder()
					.id("P02")
					.name("Printer")
					.price(1200)
					.quantity(20)
					.build());
			productRepository.save(Product.builder()
					.id("P03")
					.name("Smart Phone")
					.price(2000)
					.quantity(10)
					.build());
		};
	}

}
