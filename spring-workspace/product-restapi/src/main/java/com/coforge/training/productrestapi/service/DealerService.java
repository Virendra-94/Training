package com.coforge.training.productrestapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.training.productrestapi.model.Dealer;
import com.coforge.training.productrestapi.model.DealerAndAddressProjection;
import com.coforge.training.productrestapi.repository.DealerRepository;

/**
* Author  :Virendra.1.Kumar
* Date    :Aug 4, 2025
* Time    :4:01:51 AM
* Project :product-restapi
*/

@Service
public class DealerService {

	@Autowired
	private DealerRepository drepo;
	
	public Dealer registerDealer(Dealer d)
	{
		return drepo.save(d);
	}
	
	public Optional<Dealer> loginDealer(String email){
		return drepo.findByEmail(email); //Invokes Custom method of JPA repo
	}
	
	 public List<DealerAndAddressProjection> getDealerInfo() {
			return drepo.findSelectedFieldsFromDealerAndAddress(); //Invokes Custom Query method
	}
}
