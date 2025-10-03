package com.eventos.api.domain.coupon;

import com.eventos.api.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Table // Mapear a classe para uma tabela no banco de dados chamada coupon
@Entity(name = "coupon") // Marcar a classe como uma entidade JPA, ou seja, que será persistida no banco de dados.
@Setter // Lombok gera automaticamente os Setters para todos os Campos da Classe
@Getter // Lombok gera automaticamente os Getters para todos os Campos da Classe
@NoArgsConstructor // Gera automaticamente um construtor sem argumentos (que nao aceita parametros)
@AllArgsConstructor // Gera automaticamente um construtor com todos os argumentos para a classe (cria um parametro para cada campo)
public class Coupon {
    @Id
    @GeneratedValue
    private UUID id;

    private String code;
    private Integer discount;
    private Date valid;

    @ManyToOne
    // 1 event pode ter varios cupons
    // 1 cupom pode pertecer a 1 event
    @JoinColumn(name = "event_id")
    private Event event;
}
