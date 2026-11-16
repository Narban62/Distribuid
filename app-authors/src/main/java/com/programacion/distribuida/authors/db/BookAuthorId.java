package com.programacion.distribuida.authors.db;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Embeddable
@Entity
@Table(name = "book_authors")
@Getter
@Setter
@ToString
public class BookAuthorId {
    @Column(name = "books_isbn")
    private String Isnb;
    @Column(name = "authors_id")
    private Integer authorId;
}
