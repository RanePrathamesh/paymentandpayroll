package com.aurionpro.payrollsystem.dto.OrganizationInfo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationDocumentDto {
    
    private String cloudinaryUrl;
    private LocalDateTime createdAt;
    private String documentTypeName; // optional if you join with document_type table later
}

