package com.example.sales_system.CorrectedCode.Part2_SpringBoot.DTOS;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateHomeRequestDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String name;
    private String addressLine1;
    private String addressLine2;
    private String addressLine3;
}
