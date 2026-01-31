package com.ukata.emailcampaign.repository;

import com.ukata.emailcampaign.model.Campaign;
import com.ukata.emailcampaign.model.Campaign.CampaignStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    
    List<Campaign> findByStatusOrderByCreatedAtDesc(CampaignStatus status);
    
    List<Campaign> findAllByOrderByCreatedAtDesc();
    
    long countByStatus(CampaignStatus status);
}
