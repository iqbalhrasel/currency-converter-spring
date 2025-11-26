package com.pxc.currency_rest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pxc.currency_rest.dao.CurrencyRateRepo;
import com.pxc.currency_rest.model.CurrencyRate;

@Service
public class CurrencyService {
	@Autowired
	private CurrencyRateRepo currencyRateRepo;

	public List<CurrencyRate> getConvertedRateList(String name) {
		List<CurrencyRate> getCurrencyRates = currencyRateRepo.findAll();
		Optional<CurrencyRate> findbaseCurrency = getCurrencyRates.stream()
				.filter(r -> r.getCurrency().equalsIgnoreCase(name)).findFirst();
		if(findbaseCurrency.isEmpty()) {
			return new ArrayList<>();
		}
		double getBaseRate = findbaseCurrency.get().getRate();
		
		List<CurrencyRate> convertedRates = new ArrayList<>();
		
		for(var rate : getCurrencyRates) {
			double convertEachRate = rate.getRate()/getBaseRate;
			convertedRates.add(new CurrencyRate(rate.getId(), rate.getCurrency(), convertEachRate));
		}
		return convertedRates;
	}

	public List<String> findCurrencyNames() {
		List<CurrencyRate> getCurrencyRates = currencyRateRepo.findAll();
		List<String> currencyNames = new ArrayList<>();
		
		for(var curr : getCurrencyRates) {
			currencyNames.add(curr.getCurrency());
		}
		return currencyNames;
	}

}
