package com.pxc.currency_rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.pxc.currency_rest.model.CurrencyRate;
import com.pxc.currency_rest.service.CurrencyService;

@RestController
@CrossOrigin
public class CurrencyController {
	
	@Autowired
	private CurrencyService currencyService;
	
	@GetMapping("testc")
	public String test() {
		return "test success";
	}
	
	@GetMapping("currency/{name}")
	public ResponseEntity<List<CurrencyRate>> currencyRates(@PathVariable String name){
		List<CurrencyRate> convertedCurrencyRates = currencyService.getConvertedRateList(name);
		return new ResponseEntity<>(convertedCurrencyRates,HttpStatus.OK);
	}
	
	@GetMapping("currencies")
	public ResponseEntity<List<String>> currencyList(){
		List<String> getCurrencyNames = currencyService.findCurrencyNames();
		return new ResponseEntity<>(getCurrencyNames ,HttpStatus.OK);
	}

}
