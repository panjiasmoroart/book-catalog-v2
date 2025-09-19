package com.panjiasmoro.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.panjiasmoro.catalog.domain.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    public List<Author> findAllByNameLikeIgnoreCase(String name);

}
