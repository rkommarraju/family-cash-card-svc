package com.staircase.cashcard.service;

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
import java.util.Objects;

@Service
public class CashCardService {

    @Autowired
    private CashCardRepository cashCardRepository;



    public CashCard createCashCardService(CashCard cashCard, Principal principal){
        CashCard dataTobeSaved= new CashCard(null, cashCard.amount(), principal.getName());
        return cashCardRepository.save(dataTobeSaved);
    }

    public CashCard getCashCard(Long cardId,Principal principal){
        return cashCardRepository.findCardByIdAndOwner(cardId,principal.getName());
    }


    public boolean updateCashCard(Long cardId, CashCard cashCard, Principal principal){
        CashCard cardToUpdate=new CashCard(cardId,cashCard.amount(),principal.getName());
        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            cashCardRepository.save(cardToUpdate);
            return true;
        }
        return false;
    }

    public boolean deleteCashCard(Long cardId,Principal principal){
        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            return cashCardRepository.deleteByIdAndOwner(cardId, principal.getName());
            /**
             * return boolean here
             */

        }
       return false;


    }

    public Page<CashCard> getCashCards(Pageable pageable,Principal principal){
        return cashCardRepository.findCardsByOwner(principal.getName(), PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSortOr(Sort.by(Sort.Direction.DESC,"amount"))));
    }
}
