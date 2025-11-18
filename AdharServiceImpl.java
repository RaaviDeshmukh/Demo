
package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AdharDto;
import com.example.demo.entity.AdharDetail;
import com.example.demo.entity.Person;
import com.example.demo.repository.AdharRepo;
import com.example.demo.repository.PersonRepo;
@Service
public class AdharServiceImpl implements AdharService {

	@Autowired
	AdharRepo adharRepo;
	
	@Autowired
	PersonRepo persoRepo;
	
	@Override
	public void saveAdhar(AdharDto adharDto) {
		// TODO Auto-generated method stub
		if(adharDto.getAdharNo()>15)
		{
			throw new RuntimeException("Adhar Number Should be Less than 10");
		}
		
		AdharDetail ad= new AdharDetail();
		ad.setAdharNo(adharDto.getAdharNo());
		ad.setDt(adharDto.getDt());
		
		Person p= persoRepo.findById(adharDto.getPersonId()).get();
		p.setAdharDetails(ad);
		
		persoRepo.save(p);
	}

}
tbk-adpo-ncg