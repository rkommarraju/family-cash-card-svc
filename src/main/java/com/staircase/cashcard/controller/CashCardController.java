package com.staircase.cashcard.controller;


import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.dto.CashCardRequestDTO;
import com.staircase.cashcard.service.CashCardService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.security.Principal;


@RestController
@RequestMapping("/cashcards")
public class CashCardController {

    private static final Logger logger = LoggerFactory.getLogger(CashCardController.class);

    private final CashCardService cashCardService;

    public CashCardController(CashCardService cashCardService) {
        this.cashCardService = cashCardService;
    }

    @PostMapping
    ResponseEntity<CashCardDTO> createCashCard(@Valid @RequestBody CashCardRequestDTO cashCardDto, UriComponentsBuilder uriComponentsBuilder, Principal principal) {

        logger.info("request received for POST cashCard");
        CashCardDTO response = cashCardService.createCashCardService(cashCardDto, principal);
        URI location = uriComponentsBuilder.path("/cashcards/{cardId}").buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @GetMapping("/{cardId}")
    ResponseEntity<CashCardDTO> getCashCard(@PathVariable Long cardId, Principal principal) {

        logger.info("request received for GET cashCard with id: {}", cardId);
        return cashCardService.getCashCard(cardId, principal)
                .map(cashCardDTO -> ResponseEntity.ok(cashCardDTO))
                .orElse(ResponseEntity.notFound().build());


    }

    @PutMapping("/{cardId}")
    ResponseEntity<Void> updateCashCard(@PathVariable Long cardId, @Valid @RequestBody CashCardRequestDTO cashCardDto, Principal principal) throws IllegalArgumentException {

        logger.info("request received for PUT cashCard with id: {}", cardId);
        if (cashCardService.updateCashCard(cardId, cashCardDto, principal)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{cardId}")
    ResponseEntity<Void> deleteCashCard(@PathVariable Long cardId, Principal principal) {

        logger.info("request received for DELETE cashCard with id: {}", cardId);
        if (cashCardService.deleteCashCard(cardId, principal)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    ResponseEntity<Page<CashCardDTO>> getCashCards(Pageable pageable, Principal principal) {
        logger.info("request received for GET ALL cashCard");
        Page<CashCardDTO> response = cashCardService.getCashCards(pageable, principal);
        return ResponseEntity.ok(response);
    }
}
