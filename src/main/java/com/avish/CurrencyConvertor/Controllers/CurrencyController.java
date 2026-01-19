package com.avish.CurrencyConvertor.Controllers;

import com.avish.CurrencyConvertor.Advice.ApiResponse;
import com.avish.CurrencyConvertor.Dto.CurrencyConversionResponse;
import com.avish.CurrencyConvertor.Service.CurrencyConversionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/convertCurrency")
public class CurrencyController {

    private final CurrencyConversionService currencyConversionService;

    @GetMapping()
    public ResponseEntity<ApiResponse<Object>> getCurrencyConversion(@RequestParam String fromCurrency, @RequestParam String toCurrency, @RequestParam Double units){
        CurrencyConversionResponse response = currencyConversionService.getCurrencyConversion("USD", "INR", units);
        return ResponseEntity.ok(new ApiResponse<>(response));
    }
}
