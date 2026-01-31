package com.ukata.emailcampaign.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignCreateDto {
    
    @NotBlank(message = "Campaign name is required")
    private String name;
    
    @NotBlank(message = "Email subject is required")
    private String subject;
    
    @NotBlank(message = "Email body is required")
    private String body;
    
    private String fromName;
}
