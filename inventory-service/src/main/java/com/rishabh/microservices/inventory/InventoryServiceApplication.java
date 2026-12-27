package com.rishabh.microservices.inventory;

import com.rishabh.microservices.inventory.domain.InventoryItem;
import com.rishabh.microservices.inventory.domain.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/** Independent inventory process; its database is not shared with order service. */
@SpringBootApplication
public class InventoryServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    /** Seeds one local SKU so the service can be explored immediately after startup. */
    @Bean
    CommandLineRunner seedInventory(InventoryRepository repository) {
        return args -> repository.findById("BOOK-1")
                .orElseGet(() -> repository.save(InventoryItem.create("BOOK-1", 10)));
    }
}
