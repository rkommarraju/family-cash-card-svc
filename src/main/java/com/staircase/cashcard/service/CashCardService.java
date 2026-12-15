package com.staircase.cashcard.service;

import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.dto.CashCardRequestDTO;
import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.repository.CashCardRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.Optional;

@Service
public class CashCardService {


    private final CashCardRepository cashCardRepository;

    public CashCardService(CashCardRepository cashCardRepository) {
        this.cashCardRepository = cashCardRepository;
    }


    public CashCardDTO createCashCardService(CashCardRequestDTO cashCardDto, Principal principal) {
        CashCard response = cashCardRepository.save(new CashCard(null, cashCardDto.amount(), principal.getName()));
        return new CashCardDTO(response.id(), response.amount());
    }

    public Optional<CashCardDTO> getCashCard(Long cardId, Principal principal) {
        return cashCardRepository.findCardByIdAndOwner(cardId, principal.getName())
                .map(cashCard -> new CashCardDTO(cashCard.id(), cashCard.amount()));
    }


    public boolean updateCashCard(Long cardId, CashCardRequestDTO cashCardDto, Principal principal) {
        return cashCardRepository.updateCardByIdAndOwner(cardId, cashCardDto.amount(), principal.getName()) == 1;
    }

    public boolean deleteCashCard(Long cardId, Principal principal) {
        return cashCardRepository.deleteByIdAndOwner(cardId, principal.getName()) == 1;
    }

    public Page<CashCardDTO> getCashCards(Pageable pageable, Principal principal) {
        if (pageable.getPageSize() > 20) {
            throw new IllegalArgumentException("page size cannot exceed 20");
        }
        return cashCardRepository.findCardsByOwner(principal.getName(), PageRequest.of(
                        pageable.getPageNumber(),
                        pageable.getPageSize(),
                        pageable.getSortOr(Sort.by(Sort.Direction.DESC, "amount"))))
                .map(cashCard -> new CashCardDTO(cashCard.id(), cashCard.amount()));
    }
}
