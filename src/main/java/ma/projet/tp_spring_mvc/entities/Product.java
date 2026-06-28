package ma.projet.tp_spring_mvc.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Le nom ne peut pas être vide")
    @Size(min = 3, max = 50, message = "Le nom doit avoir entre 3 et 50 caractères")
    private String name;

    @Min(value = 0, message = "Le prix doit être positif")
    private double price;

    @Min(value = 0, message = "La quantité doit être positive")
    private int quantity;
}
