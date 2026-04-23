package com.ex.ss14bai5.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vendors")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Vendor {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
}

