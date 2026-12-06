package com.staircase.cashcard.controller;


import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.repository.CashCardRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;


import java.net.URI;
import java.security.Principal;
import java.util.List;
import java.util.Objects;


@RestController
@RequestMapping("/cashcards")
public class CashCardController {

    @Autowired
    CashCardRepository cashCardRepository;

    @PostMapping
    ResponseEntity<CashCard> createCashCard(@Valid @RequestBody CashCard cashCard, UriComponentsBuilder uriComponentsBuilder, Principal principal){

        /*
        Ensuring only owner can create cards
         */
        CashCard dataTobeSaved= new CashCard(null, cashCard.amount(), principal.getName());
        CashCard response=cashCardRepository.save(dataTobeSaved);
        URI location=uriComponentsBuilder.path("/cashcards/{cardId}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{cardId}")
    ResponseEntity<CashCard> getCashCard(@PathVariable Long cardId, Principal principal){

        CashCard cashCard=cashCardRepository.findCardByIdAndOwner(cardId,principal.getName());
        if(Objects.isNull(cashCard)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cashCard);

    }

    @PutMapping("/{cardId}")
    ResponseEntity<Void> updateCashCard(@PathVariable Long cardId, @Valid @RequestBody CashCard cashCard,Principal principal){

        CashCard cardToUpdate=new CashCard(cardId,cashCard.amount(),principal.getName());
        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            CashCard response=cashCardRepository.save(cardToUpdate);
            System.out.println(response.toString());
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{cardId}")
    ResponseEntity<Void> deleteCashCard(@PathVariable Long cardId, Principal principal){

        if(Objects.nonNull(cashCardRepository.findCardByIdAndOwner(cardId, principal.getName()))) {
            boolean isDeleted=cashCardRepository.deleteByIdAndOwner(cardId, principal.getName());
            System.out.println(isDeleted);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();


    }

    @GetMapping
    ResponseEntity<List<CashCard>> getAllCashCards(Pageable pageable,Principal principal){
        Page<CashCard> page=cashCardRepository.findCardsByOwner(principal.getName(),PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                pageable.getSortOr(Sort.by(Sort.Direction.DESC,"amount"))));
        return ResponseEntity.ok(page.getContent());
    }
}
