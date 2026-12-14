package com.staircase.cashcard.repository;


import com.staircase.cashcard.entity.CashCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface CashCardRepository extends CrudRepository<CashCard, Long>, PagingAndSortingRepository<CashCard, Long> {

    Page<CashCard> findCardsByOwner(String owner, Pageable pageRequest);

    Optional<CashCard> findCardByIdAndOwner(Long id, String owner);

    int deleteByIdAndOwner(Long id, String owner);

    @Modifying
    @Transactional
    @Query("UPDATE cash_card SET amount=:amount WHERE id=:id AND owner=:owner")
    int updateCardByIdAndOwner(@Param("id") Long id, @Param("amount") double amount, @Param("owner") String owner);
}
