package com.programacion.distribuida.authors.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "books")
@Getter
@Setter
@ToString
public class Book {
    @Id
    private Integer isbn;
    private String title;
    private BigDecimal price;

    @OneToOne(mappedBy = "book")
     inventory




}
