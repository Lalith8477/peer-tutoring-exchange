package edu.sst.peertutoringexchange.repository;

import edu.sst.peertutoringexchange.entity.TutoringOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TutoringOfferRepository
        extends JpaRepository<TutoringOffer, Long> {

    @Query("""
            SELECT DISTINCT o
            FROM TutoringOffer o
            JOIN o.topicTags tag
            WHERE LOWER(tag) = LOWER(:tag)
            """)
    List<TutoringOffer> findDistinctByTag(@Param("tag") String tag);

    List<TutoringOffer> findByOwner_Id(Long ownerId);
}