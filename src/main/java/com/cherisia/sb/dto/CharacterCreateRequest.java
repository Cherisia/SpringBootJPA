package com.cherisia.sb.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CharacterCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String characterClass;

    @NotNull
    private BigDecimal level;

    @NotNull
    private BigDecimal specPoint;
}
