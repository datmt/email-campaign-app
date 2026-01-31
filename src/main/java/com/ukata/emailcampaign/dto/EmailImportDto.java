package com.ukata.emailcampaign.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailImportDto {
    
    private String[] emails;
    
    private Long campaignId;
}
