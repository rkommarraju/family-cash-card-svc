package com.staircase.cashcard.controller;


import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.entity.CashCard;
import com.staircase.cashcard.repository.CashCardRepository;
import com.staircase.cashcard.service.CashCardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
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
    ResponseEntity<CashCardDTO> createCashCard(@Valid @RequestBody CashCardDTO cashCardDto, UriComponentsBuilder uriComponentsBuilder, Principal principal) {

        CashCardDTO response = cashCardService.createCashCardService(cashCardDto, principal);
        URI location = uriComponentsBuilder.path("/cashcards/{cardId}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{cardId}")
    ResponseEntity<CashCardDTO> getCashCard(@PathVariable Long cardId, Principal principal) {

        CashCardDTO response = cashCardService.getCashCard(cardId, principal);
        if (Objects.isNull(response)) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{cardId}")
    ResponseEntity<Void> updateCashCard(@PathVariable Long cardId, @Valid @RequestBody CashCardDTO cashCardDto, Principal principal) throws IllegalArgumentException {
        if (cardId.compareTo(cashCardDto.id()) != 0) {
            throw new IllegalArgumentException("ID in path parameter and request body should be same");
        }
        if (cashCardService.updateCashCard(cardId, cashCardDto, principal)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{cardId}")
    ResponseEntity<Void> deleteCashCard(@PathVariable Long cardId, Principal principal) {
        if (cashCardService.deleteCashCard(cardId, principal)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    ResponseEntity<List<CashCardDTO>> getCashCards(Pageable pageable, Principal principal) {
        List<CashCardDTO> response = cashCardService.getCashCards(pageable, principal);
        return ResponseEntity.ok(response);
    }
}
