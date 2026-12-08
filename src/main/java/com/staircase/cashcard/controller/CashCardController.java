package com.staircase.cashcard.controller;


import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.repository.CashCardRepository;
import com.staircase.cashcard.service.CashCardService;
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

    @Autowired
    CashCardService cashCardService;

    @PostMapping
    ResponseEntity<CashCard> createCashCard(@Valid @RequestBody CashCard cashCard, UriComponentsBuilder uriComponentsBuilder, Principal principal){

        CashCard response = cashCardService.createCashCardService(cashCard,principal);
        URI location=uriComponentsBuilder.path("/cashcards/{cardId}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{cardId}")
    ResponseEntity<CashCard> getCashCard(@PathVariable Long cardId, Principal principal){

        CashCard cashCard=cashCardService.getCashCard(cardId,principal);
        if(Objects.isNull(cashCard)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(cashCard);

    }

    @PutMapping("/{cardId}")
    ResponseEntity<Void> updateCashCard(@PathVariable Long cardId, @Valid @RequestBody CashCard cashCard,Principal principal){
        if(cashCardService.updateCashCard(cardId,cashCard,principal)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{cardId}")
    ResponseEntity<Void> deleteCashCard(@PathVariable Long cardId, Principal principal){
        if(cashCardService.deleteCashCard(cardId,principal)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    ResponseEntity<List<CashCard>> getCashCards(Pageable pageable,Principal principal){
        Page<CashCard> page=cashCardService.getCashCards(pageable,principal);
        return ResponseEntity.ok(page.getContent());
    }
}
