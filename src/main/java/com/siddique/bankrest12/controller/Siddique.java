package com.siddique.bankrest12.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.siddique.bankrest12.entity.Account;
import com.siddique.bankrest12.services.Accountservice;

@RestController
public class Siddique {
	@Autowired
  Accountservice accservice;
	
	@CrossOrigin("*")
	@GetMapping("/getall")
	public List<Account> all(){
		return accservice.getallaccounts();
	}
	@CrossOrigin("*")
	@GetMapping("/getbyaccountno/{accno}")
	public Account getbyaccountno(@PathVariable int accno) {
		return accservice.getoneaccount(accno);
	
	}
	@CrossOrigin("*")
	@GetMapping("/findbyacctype/{acctype}")
	public List<Account> findbyacctype(@PathVariable String acctype){
		return accservice.findbyacctype(acctype);
		
	}
	@CrossOrigin("*")
	@DeleteMapping("/delete")
	public String delete(int accno) {
		return accservice.delete(accno);
	}
	@CrossOrigin("*")
	@PostMapping("/createacc")
	public Account createacc(@RequestBody Account acc) {
		return accservice.createaccount(acc);
	}
	@CrossOrigin("*")
	@PutMapping("/update/{accno}")
	public Account update(@PathVariable int  accno,Account acc) {
		return accservice.updateaccount(accno,acc);
	}
}
