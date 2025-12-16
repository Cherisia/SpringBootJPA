package com.cherisia.sb.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CharacterResponse {

    private Long idx;
    private String name;
    private String characterClass;
    private BigDecimal level;
    private BigDecimal specPoint;

}
