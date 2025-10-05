package com.aurionpro.payrollsystem.dto.organizationtransaction;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdatePaymentStatusDto {

    @NotNull(message = "Status is required")
    private String status;  
}

