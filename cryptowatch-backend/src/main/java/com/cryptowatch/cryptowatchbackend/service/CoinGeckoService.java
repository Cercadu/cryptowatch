package com.cryptowatch.cryptowatchbackend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.cryptowatch.cryptowatchbackend.model.CoinDto;

@Service
public class CoinGeckoService {

        private final RestClient restClient = RestClient.builder()
                        .baseUrl("https://api.coingecko.com/api/v3")
                        .build();

        public List<CoinDto> getMarkets() {
                CoinDto[] result = restClient.get()
                                .uri(uri -> uri.path("/coins/markets")
                                                .queryParam("vs_currency", "usd")
                                                .queryParam("order", "market_cap_desc")
                                                .queryParam("per_page", 20)
                                                .queryParam("page", 1)
                                                .build())
                                .retrieve()
                                .body(CoinDto[].class);
                return List.of(result);
        }
}