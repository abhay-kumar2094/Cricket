package com.nit.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Cricket_Staff {
	@Id
	int id;
	String Staff_Name;
	String Staff_Exp;
	String Staff_Age;
	String Staff_Dept;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getStaff_Name() {
		return Staff_Name;
	}
	public void setStaff_Name(String staff_Name) {
		Staff_Name = staff_Name;
	}
	public String getStaff_Exp() {
		return Staff_Exp;
	}
	public void setStaff_Exp(String staff_Exp) {
		Staff_Exp = staff_Exp;
	}
	public String getStaff_Age() {
		return Staff_Age;
	}
	public void setStaff_Age(String staff_Age) {
		Staff_Age = staff_Age;
	}
	public String getStaff_Dept() {
		return Staff_Dept;
	}
	public void setStaff_Dept(String staff_Dept) {
		Staff_Dept = staff_Dept;
	}
	public Cricket_Staff() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Cricket_Staff [id=" + id + ", Staff_Name=" + Staff_Name + ", Staff_Exp=" + Staff_Exp + ", Staff_Age="
				+ Staff_Age + ", Staff_Dept=" + Staff_Dept + "]";
	}
	
	
}
