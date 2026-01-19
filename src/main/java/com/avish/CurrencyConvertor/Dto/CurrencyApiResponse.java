package com.avish.CurrencyConvertor.Dto;

import lombok.Data;

import java.util.Map;

@Data
public class CurrencyApiResponse {
    private Map<String, Double> data;
}

