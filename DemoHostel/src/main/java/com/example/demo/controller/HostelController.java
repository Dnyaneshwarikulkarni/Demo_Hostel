package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Hostel;
import com.example.demo.service.HostelService;

@RestController
public class HostelController {
	
	@Autowired
	private HostelService hs;
	
	@GetMapping("display")
	public List<Hostel>displayHostel(){
		return hs.display();	}
	
	@PostMapping("add")
	public void addHostel(Hostel h) {
		hs.add(h);
	}
	
}
