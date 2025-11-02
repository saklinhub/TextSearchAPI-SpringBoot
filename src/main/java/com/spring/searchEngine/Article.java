package com.spring.searchEngine;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name = "articles")
@Data
public class Article {


    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(name = "title")
    private String title;


    @Column(name = "author")
    private String author;


    @Column(name = "content")
    private String content;


    @Column(name = "publication_date")
    private LocalDate publicationDate;


    @Column(name = "category")
    private String category;


    @Column(name = "keywords")
    private String keywords;
}
