package com.ukata.emailcampaign.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "campaigns")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Campaign {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String subject;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String body;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CampaignStatus status;
    
    @Column(name = "sent_at")
    private LocalDateTime sentAt;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "total_emails")
    private Integer totalEmails;
    
    @Column(name = "sent_emails")
    private Integer sentEmails;
    
    @Column(name = "opened_emails")
    private Integer openedEmails;
    
    @Column(name = "clicked_emails")
    private Integer clickedEmails;
    
    @Column(name = "replied_emails")
    private Integer repliedEmails;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = CampaignStatus.DRAFT;
        }
        if (sentEmails == null) sentEmails = 0;
        if (openedEmails == null) openedEmails = 0;
        if (clickedEmails == null) clickedEmails = 0;
        if (repliedEmails == null) repliedEmails = 0;
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public enum CampaignStatus {
        DRAFT,
        SENDING,
        SENT,
        PAUSED,
        CANCELLED
    }
}
