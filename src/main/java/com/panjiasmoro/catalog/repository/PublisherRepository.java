package com.panjiasmoro.catalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.panjiasmoro.catalog.domain.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {

    // pendekatan dengan nama method, untuk query yang sederhana
    // SELECT * FROM publisher p WHERE p.name = 'panji'
    public List<Publisher> findAllByName(String publisherName);

    // pendekatan dengan nama method, untuk query yang sederhana
    // SELECT * FROM publisher p WHERE UPPER(p.name) LIKE UPPER('AIRLANGGA')
    public List<Publisher> findAllByNameLikeIgnoreCase(String publisherName);

    // untuk query yang kompleks, kita bisa gunakan dengan JPQL
    // anotasi query jadi bebas memberikan nama function querynya
    // JPQL (Jakarta Persistance Query Language), SELECT * FROM nama_entity nya
    @Query("SELECT p From Publisher p WHERE UPPER(p.name) LIKE UPPER(:publisherName)")
    public List<Publisher> findAllByPublisherNameUsingJPQL(String publisherName);

    // untuk query yang memiliki keyword spesifik dan dimilik oleh database
    // tertentu, bisa menggunakan pendekatan SQL Native
    // SQL Native, SELECT * FROM nama_table nya
    @Query(value = "SELECT p.id, p.name, p.description From publisher p WHERE UPPER(p.name) LIKE UPPER(:publisherName)", nativeQuery = true)
    public List<Publisher> findAllByPublisherNameUsingSQL(String publisherName);

    @Modifying
    @Query("UPDATE Publisher p SET p.description=:description WHERE p.id=:id")
    public void updatePublisherDescription(String description, Long id);
}
