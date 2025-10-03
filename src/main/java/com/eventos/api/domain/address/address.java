package com.eventos.api.domain.address;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Table
@Entity(name = "address")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class address {
    @Id
    @GeneratedValue
    private UUID id;
    private String city;
    private String uf;
}
