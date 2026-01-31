package com.ukata.emailcampaign.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "campaign_emails", 
       indexes = {
           @Index(name = "idx_campaign_email", columnList = "campaign_id, email"),
           @Index(name = "idx_status", columnList = "status")
       })
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CampaignEmail {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "campaign_id", nullable = false)
    private Long campaignId;
    
    @Column(nullable = false)
    private String email;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EmailStatus status;
    
    @Column(name = "sent_at")
    private LocalDateTime sentAt;
    
    @Column(name = "opened_at")
    private LocalDateTime openedAt;
    
    @Column(name = "clicked_at")
    private LocalDateTime clickedAt;
    
    @Column(name = "replied_at")
    private LocalDateTime repliedAt;
    
    @Column(name = "tracking_token")
    private String trackingToken;
    
    @Column(name = "error_message")
    private String errorMessage;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = EmailStatus.PENDING;
        }
        if (trackingToken == null) {
            trackingToken = java.util.UUID.randomUUID().toString();
        }
    }
    
    public enum EmailStatus {
        PENDING,
        SENT,
        DELIVERED,
        OPENED,
        CLICKED,
        REPLIED,
        BOUNCED,
        FAILED,
        UNSUBSCRIBED
    }
}
