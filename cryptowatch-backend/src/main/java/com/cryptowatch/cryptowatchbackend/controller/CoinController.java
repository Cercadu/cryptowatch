package com.cryptowatch.cryptowatchbackend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cryptowatch.cryptowatchbackend.model.CoinDto;
import com.cryptowatch.cryptowatchbackend.service.CoinGeckoService;

@RestController
@RequestMapping("/api/coins")
public class CoinController {

    private final CoinGeckoService coinGeckoService;

    public CoinController(CoinGeckoService coinGeckoService) {
        this.coinGeckoService = coinGeckoService;
    }

    @GetMapping
    public List<CoinDto> listMarkets() {
        return coinGeckoService.getMarkets();
    }
}