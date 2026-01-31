package com.ukata.emailcampaign.repository;

import com.ukata.emailcampaign.model.CampaignEmail;
import com.ukata.emailcampaign.model.CampaignEmail.EmailStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignEmailRepository extends JpaRepository<CampaignEmail, Long> {
    
    Optional<CampaignEmail> findByCampaignIdAndEmail(Long campaignId, String email);
    
    List<CampaignEmail> findByCampaignIdAndStatus(Long campaignId, EmailStatus status);
    
    long countByCampaignIdAndStatus(Long campaignId, EmailStatus status);
    
    long countByCampaignId(Long campaignId);
    
    @Query("SELECT COUNT(ce) FROM CampaignEmail ce WHERE ce.campaignId = :campaignId AND ce.status = :status")
    long countByCampaignIdAndStatus(@Param("campaignId") Long campaignId, @Param("status") EmailStatus status);
    
    @Modifying
    @Query("UPDATE CampaignEmail ce SET ce.status = :newStatus, ce.openedAt = :openedAt WHERE ce.trackingToken = :token")
    int markAsOpened(@Param("token") String token, @Param("newStatus") EmailStatus newStatus, @Param("openedAt") LocalDateTime openedAt);
    
    @Modifying
    @Query("UPDATE CampaignEmail ce SET ce.status = :newStatus, ce.clickedAt = :clickedAt WHERE ce.trackingToken = :token")
    int markAsClicked(@Param("token") String token, @Param("newStatus") EmailStatus newStatus, @Param("clickedAt") LocalDateTime clickedAt);
    
    @Modifying
    @Query("UPDATE CampaignEmail ce SET ce.status = :newStatus, ce.repliedAt = :repliedAt WHERE ce.email = :email AND ce.campaignId = :campaignId")
    int markAsReplied(@Param("email") String email, @Param("campaignId") Long campaignId, @Param("newStatus") EmailStatus newStatus, @Param("repliedAt") LocalDateTime repliedAt);
}
