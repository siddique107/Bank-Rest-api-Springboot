package com.siddique.bankrest12.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siddique.bankrest12.entity.Account;
import com.siddique.bankrest12.repositories.Accountrepo;

@Service
public class Accountservice {
	@Autowired
	Accountrepo accrepo;
	public List<Account> getallaccounts(){
		return accrepo.findAll();
	}
	
	public Account getoneaccount(int accno) {
		return accrepo.findById(accno).get();
	}
   public List<Account> findbyacctype(String type){
	   return accrepo.findByAcctype(type);
   }
   
   public String delete(int accno) {
	 String status="";
	 Account acc=accrepo.findById(accno).get();
	 if(acc!=null) {
		 accrepo.delete(acc);
		status="deleted successfully";
	 }
	 else 
		 status="Account not found";
	 return status;
	  
   }
   public Account createaccount(Account acc) {
	   return accrepo.save(acc);
   }
   public Account updateaccount(int accno,Account newaccount) {
	  Account acc= accrepo.findById(accno).get();
	  acc.setAccnm(newaccount.getAccnm());
	  acc.setAcctype(newaccount.getAcctype());
	  acc.setBalance(newaccount.getBalance());
	  return accrepo.save(acc);
   }
}
