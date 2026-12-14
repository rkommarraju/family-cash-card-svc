package com.staircase.cashcard.service;

import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.exceptions.GlobalExceptionHandler;
import com.staircase.cashcard.repository.CashCardRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class CashCardService {


    private final CashCardRepository cashCardRepository;

    public CashCardService(CashCardRepository cashCardRepository){
        this.cashCardRepository = cashCardRepository;
    }


    public CashCardDTO createCashCardService(CashCardDTO cashCardDto, Principal principal) {
        CashCard response = cashCardRepository.save(new CashCard(null, cashCardDto.amount(), principal.getName()));
        return new CashCardDTO(response.id(), response.amount());
    }

    public CashCardDTO getCashCard(Long cardId, Principal principal) {
        Optional<CashCard> response = cashCardRepository.findCardByIdAndOwner(cardId, principal.getName());
        if(response.isPresent()) {
            CashCard cashCard = response.get();
            return new CashCardDTO(cashCard.id(),cashCard.amount());
        }
        return null;
    }


    public boolean updateCashCard(Long cardId, CashCardDTO cashCardDto, Principal principal) {
        return cashCardRepository.updateCardByIdAndOwner(cardId,cashCardDto.amount(), principal.getName()) == 1;
    }

    public boolean deleteCashCard(Long cardId, Principal principal) {
            return cashCardRepository.deleteByIdAndOwner(cardId, principal.getName()) == 1;
    }

    public List<CashCardDTO> getCashCards(Pageable pageable, Principal principal) {
        if(pageable.getPageSize()>20){
            throw new IllegalArgumentException("page size cannot exceed 20");
        }
        return cashCardRepository.findCardsByOwner(principal.getName(), PageRequest.of(
                        pageable.getPageNumber(),
                        pageable.getPageSize(),
                        pageable.getSortOr(Sort.by(Sort.Direction.DESC, "amount"))))
                .stream()
                .map(cashCard -> new CashCardDTO(cashCard.id(), cashCard.amount()))
                .toList();
    }
}
