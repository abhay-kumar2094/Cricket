package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.dao.Cricket_Dao;
import com.nit.entity.Cricket_Staff;

@Service
public class Cricket_Service {
	
	@Autowired
	Cricket_Dao dao;
	
	public List<Cricket_Staff> records() {
		List<Cricket_Staff> list=dao.records();
		return list;
	}

	public void rohit_record(Cricket_Staff staff) {
		dao.rohit_record(staff);
		
	}

	public void dhoni_record(Cricket_Staff dhoni) {
		dao.dhoni_record(dhoni);
		
	}

	public void jasprit_bumrah(Cricket_Staff bumrah) {
		dao.jasprit_bumrah(bumrah);
		
	}

	public void hardik(Cricket_Staff pandiya) {
		dao.hardik(pandiya);
		
	}

	public void rishab_update(Cricket_Staff rishab) {
		dao.rishab_update(rishab);
		
	}

	public void dhoni_record_delete(long id) {
		dao.dhoni_record_delete(id);
		
	}
}
