package com.cherisia.sb.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "characters")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idx;

    @Column(nullable = false, length = 20)
    private String name;

    @Column(nullable = false, length = 12)
    private String characterClass;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal level;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal specPoint;
}
