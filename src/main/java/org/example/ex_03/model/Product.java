package org.example.ex_03.model;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "products")
public class Product {
    @Id
    private Long id;

    private int stock;

    @Version
    private int version;
}
