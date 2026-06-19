package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Hostel;
import com.example.demo.repository.HostelRepository;
@Service
public class HostelServiceImpl implements HostelService {
	
	@Autowired
	private HostelRepository hr;
	
	@Override
	public void add(Hostel h) {
		// TODO Auto-generated method stub
		hr.save(h);

	}

	@Override
	public List<Hostel> display() {
		// TODO Auto-generated method stub
		return hr.findAll();
	}

}
