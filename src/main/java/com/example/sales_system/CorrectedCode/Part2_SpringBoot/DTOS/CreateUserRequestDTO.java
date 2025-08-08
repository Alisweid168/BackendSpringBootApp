package com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUserRequestDTO {
    @NotBlank
    private String username;
}
