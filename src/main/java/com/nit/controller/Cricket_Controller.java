package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.Cricket_Staff;
import com.nit.service.Cricket_Service;

@RestController
public class Cricket_Controller {
	@Autowired
	Cricket_Service service;
	
	@GetMapping("Welcome")
	public String welcome() {
		System.out.println("Hi Controller");
		return "Hi Controller";
	}
	
	@PostMapping("Rohit_Record")
	public void rohit_record(@RequestBody Cricket_Staff staff) {
		service.rohit_record(staff);
	}
	@GetMapping("All_Records")
	public List<Cricket_Staff> records() {
		List<Cricket_Staff> list=service.records();
		return list;
	}
	
	@PostMapping("Dhoni_Record")
	public void dhoni_record(@RequestBody Cricket_Staff dhoni) {
		service.dhoni_record(dhoni);
}
	
	@PostMapping("Jasprit_Bumrah")
	public void jasprit_bumrah(@RequestBody Cricket_Staff bumrah) {
		service.jasprit_bumrah(bumrah);
}
	
	@PostMapping("Hardik_Pandiya")
	public void hardik(@RequestBody Cricket_Staff pandiya) {
		service.hardik(pandiya);
}
	
	@PutMapping("Rishab_Update")
	public void rishab_update(@RequestBody Cricket_Staff rishab) {
		service.rishab_update(rishab);
	}
	@DeleteMapping("/{id}")
	public void dhoni_record_delete(@PathVariable long id) {
		System.out.println(id);
		service.dhoni_record_delete(id);
	}
}
