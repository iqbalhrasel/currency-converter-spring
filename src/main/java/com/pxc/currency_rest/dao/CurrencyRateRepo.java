package com.pxc.currency_rest.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pxc.currency_rest.model.CurrencyRate;

public interface CurrencyRateRepo extends JpaRepository<CurrencyRate, Integer>{

}
