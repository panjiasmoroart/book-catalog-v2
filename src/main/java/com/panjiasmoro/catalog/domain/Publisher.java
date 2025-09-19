package com.panjiasmoro.catalog.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

// anotasi ini, kita akan memberitahukan kepada jpa atau orm (Hybernate)
// objek dari class ini akan terhubung kepada database
@Entity
// jika kita nama tablenya sama dengan Class Publisher, sebeneranya
// tidak perlu di name = "publisher" atau opsional sifatnya
@Table(name = "publisher")
@Data
public class Publisher {

    // sebagai primary key
    @Id
    // agar digenerate otomatis idnya
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // wajib diisi nullable = false
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

}
