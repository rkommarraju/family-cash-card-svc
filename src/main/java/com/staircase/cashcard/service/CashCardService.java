package com.staircase.cashcard.service;

import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.repository.CashCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class CashCardService {

    @Autowired
    private CashCardRepository cashCardRepository;



    public CashCardDTO createCashCardService(CashCardDTO cashCardDto, Principal principal){
        CashCard response=cashCardRepository.save(new CashCard(null, cashCardDto.amount(), principal.getName()));
        return new CashCardDTO(response.id(), response.amount());
    }

    public CashCardDTO getCashCard(Long cardId,Principal principal){
        CashCard response= cashCardRepository.findCardByIdAndOwner(cardId,principal.getName());
        return new CashCardDTO(response.id(), response.amount());
    }


    public boolean updateCashCard(Long cardId, CashCardDTO cashCardDto, Principal principal){
        CashCard cardToUpdate=new CashCard(cardId,cashCardDto.amount(),principal.getName());
        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            cashCardRepository.save(cardToUpdate);
            return true;
        }
        return false;
    }

    public boolean deleteCashCard(Long cardId,Principal principal){
        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            return cashCardRepository.deleteByIdAndOwner(cardId, principal.getName());
        }
       return false;


    }

    public List<CashCardDTO> getCashCards(Pageable pageable, Principal principal){
         return cashCardRepository.findCardsByOwner(principal.getName(), PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSortOr(Sort.by(Sort.Direction.DESC,"amount"))))
                 .stream()
                 .map(cashCard -> new CashCardDTO(cashCard.id(), cashCard.amount()))
                 .toList();
    }
}
