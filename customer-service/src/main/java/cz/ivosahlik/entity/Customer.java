package cz.ivosahlik.entity;

import cz.ivosahlik.domain.Genre;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Customer {

    @Id
    private Integer id;
    private String name;

    @Enumerated(EnumType.STRING)
    private Genre favoriteGenre;

}
