package com.nit.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nit.entity.Cricket_Staff;

@Repository
public class Cricket_Dao {
	@Autowired
	SessionFactory factory;
		
		public List<Cricket_Staff> records() {
			Session session=factory.openSession();
			String input="from Cricket_Staff";
			Query<Cricket_Staff> query=session.createQuery(input,Cricket_Staff.class);
					List<Cricket_Staff> list=query.list();
					
					return list;
		}

		public void rohit_record(Cricket_Staff staff) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			if(staff!=null) {
				session.save(staff);
			}
			tx.commit();
			
		}

		public void dhoni_record(Cricket_Staff dhoni) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			if(dhoni!=null) {
				session.save(dhoni);
			}
			tx.commit();
		}

		public void jasprit_bumrah(Cricket_Staff bumrah) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			if(bumrah!=null) {
				session.save(bumrah);
			}
			tx.commit();
			
		}

		public void hardik(Cricket_Staff pandiya) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			if(pandiya!=null) {
				session.save(pandiya);
			}
			tx.commit();	
			
		}

		public void rishab_update(Cricket_Staff rishab) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			if(rishab!=null) {
				session.saveOrUpdate(rishab);
				System.out.println("Record_Updated_Sucessfully");
			}
			tx.commit();
			
		}

		public void dhoni_record_delete(long id) {
			Session session=factory.openSession();
			Transaction tx=session.beginTransaction();
			String input="From Cricket_Staff";
			Query query=session.createQuery(input,Cricket_Staff.class);
			List<Cricket_Staff> allrecords=query.list();
			for(Cricket_Staff staff:allrecords) {
				if(staff.getId()==id) {
				session.delete(staff);
				System.out.println("Record_Updated_Sucessfully");
				}
			}
			tx.commit();
			
		}

	}
	

