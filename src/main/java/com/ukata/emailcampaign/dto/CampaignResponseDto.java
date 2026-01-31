package com.ukata.emailcampaign.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignResponseDto {
    
    private Long id;
    private String name;
    private String subject;
    private String status;
    private Integer totalEmails;
    private Integer sentEmails;
    private Integer openedEmails;
    private Integer clickedEmails;
    private Integer repliedEmails;
    private LocalDateTime sentAt;
    private LocalDateTime createdAt;
    
    // Calculated rates
    private Double openRate;
    private Double clickRate;
    private Double replyRate;
}
