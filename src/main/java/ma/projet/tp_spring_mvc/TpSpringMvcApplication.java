package ma.projet.tp_spring_mvc;

import ma.projet.tp_spring_mvc.entities.Product;
import ma.projet.tp_spring_mvc.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TpSpringMvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpSpringMvcApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository repo) {
        return args -> {
            repo.save(Product.builder()
                    .name("Laptop").price(12000).quantity(5).build());
            repo.save(Product.builder()
                    .name("Phone").price(5000).quantity(10).build());
            repo.save(Product.builder()
                    .name("Tablet").price(3500).quantity(8).build());
            repo.save(Product.builder()
                    .name("Monitor").price(2500).quantity(15).build());
            repo.save(Product.builder()
                    .name("Keyboard").price(500).quantity(20).build());

            repo.findAll().forEach(System.out::println);
        };
    }
}
