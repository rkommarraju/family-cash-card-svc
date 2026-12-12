package com.staircase.cashcard.controller;


import com.staircase.cashcard.dto.CashCardDTO;
import com.staircase.cashcard.entity.CashCard;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.client.EntityExchangeResult;
import org.springframework.test.web.servlet.client.ExchangeResult;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.net.URI;
import java.util.List;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
public class CashCardControllerTest {

    @Autowired
    RestTestClient restTestClient;

    @Test
    @DirtiesContext
    void createCashCard() {
        CashCardDTO cashCard = new CashCardDTO(null, 2424.24);
        EntityExchangeResult<CashCard> response = restTestClient.post().uri("/cashcards")
                .body(cashCard)
                .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                .exchange()
                .returnResult(CashCard.class);
        assertThat(response.getStatus()).isEqualTo(HttpStatus.CREATED);

        URI locationOfNewCashCard = response.getResponseHeaders().getLocation();
        EntityExchangeResult<CashCard> createdResponse = null;
        if (locationOfNewCashCard != null) {
            createdResponse = restTestClient.get()
                    .uri(locationOfNewCashCard.getPath())
                    .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                    .exchange()
                    .returnResult(CashCard.class);
        }
        assertThat(createdResponse.getStatus()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getCashCards() {
        int size = 1;
        EntityExchangeResult<List<CashCardDTO>> response = restTestClient.get().uri("/cashcards")
                .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                .exchange()
                .returnResult(new ParameterizedTypeReference<List<CashCardDTO>>() {
                });
        List<CashCardDTO> cashCards = response.getResponseBody();
        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getCashCard() {
        EntityExchangeResult<CashCardDTO> response = restTestClient.get().uri("/cashcards/11")
                .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                .exchange()
                .returnResult(CashCardDTO.class);
        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK);
        CashCardDTO cashCard = response.getResponseBody();
        assertThat(Objects.requireNonNull(cashCard).id()).isNotNull();
    }

    @Test
    @DirtiesContext
    void updateCashCard() {
        CashCardDTO cashCard = new CashCardDTO(11L, 2524.24);
        ExchangeResult response = restTestClient.put().uri("/cashcards/11")
                .body(cashCard)
                .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                .exchange()
                .returnResult();
        assertThat(response.getStatus()).isEqualTo(HttpStatus.NO_CONTENT);
    }

    @Test
    @DirtiesContext
    void deleteCashCard() {
        ExchangeResult response = restTestClient.delete().uri("/cashcards/11")
                .headers(headers -> headers.setBasicAuth("rk", "abc123"))
                .exchange()
                .returnResult();
        assertThat(response.getStatus()).isEqualTo(HttpStatus.NO_CONTENT);
    }

    @Test
    void getCashCardUnautorized() {
        EntityExchangeResult<CashCard> response = restTestClient.get().uri("/cashcards/11")
                .headers(headers -> headers.setBasicAuth("rk1", "abc123"))
                .exchange()
                .returnResult(CashCard.class);
        assertThat(response.getStatus()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void getCashCardForbidden() {
        EntityExchangeResult<CashCard> response = restTestClient.get().uri("/cashcards/11")
                .headers(headers -> headers.setBasicAuth("pr", "abc234"))
                .exchange()
                .returnResult(CashCard.class);
        assertThat(response.getStatus()).isEqualTo(HttpStatus.FORBIDDEN);
    }
}
