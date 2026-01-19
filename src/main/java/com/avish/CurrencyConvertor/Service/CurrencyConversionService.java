package com.avish.CurrencyConvertor.Service;

import com.avish.CurrencyConvertor.Advice.ApiResponse;
import com.avish.CurrencyConvertor.Dto.CurrencyApiResponse;
import com.avish.CurrencyConvertor.Dto.CurrencyConversionResponse;
import com.avish.CurrencyConvertor.Exceptions.BadRequestException;
import com.avish.CurrencyConvertor.Exceptions.DownstreamServiceException;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class CurrencyConversionService {
    private final RestClient restClient;

    @Value("${currency.api.key}")
    private String apiKey;

    public CurrencyConversionResponse getCurrencyConversion(String fromCurrency, String toCurrency, Double units){
        try {
            CurrencyApiResponse response = restClient.get()
                    .uri(UriBuilder -> UriBuilder.path("/latest").queryParam("access_key", apiKey)
                            .queryParam("apikey", apiKey)
                            .queryParam("from", fromCurrency)
                            .queryParam("to", toCurrency)

                            .build())
                    .retrieve()
                    .body(CurrencyApiResponse.class);

            Double rate = response.getData().get(toCurrency);
            if (rate == null) {
                throw new BadRequestException("Invalid currency code");
            }

            return new CurrencyConversionResponse(
                    fromCurrency,
                    toCurrency,
                    units,
                    units * rate
            );
        } catch (HttpClientErrorException e) {
            throw new BadRequestException("Invalid request to currency API");

        } catch (HttpServerErrorException e) {
            throw new DownstreamServiceException("Currency service unavailable");
        }

    }
}
