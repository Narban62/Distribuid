package com.programacion.distribuida.authors.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "book_authors")
@Getter
@Setter
@ToString
public class BookAuthorsId {
    @Column(name = "books_isnb")
    private String Isnb;
    @Column(name = "authors_id")
    private Integer authorId;

}
