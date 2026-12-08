package com.staircase.cashcard.repository;


import com.staircase.cashcard.entity.CashCard;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CashCardRepository extends CrudRepository<CashCard, Long>, PagingAndSortingRepository<CashCard, Long> {

    Page<CashCard> findCardsByOwner(String owner, PageRequest pageRequest);

    CashCard findCardByIdAndOwner(Long id, String owner);

    Boolean deleteByIdAndOwner(Long id, String owner);
}
