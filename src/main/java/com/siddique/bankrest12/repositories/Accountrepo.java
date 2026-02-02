package com.siddique.bankrest12.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.siddique.bankrest12.entity.Account;

public interface Accountrepo extends JpaRepository<Account, Integer>{
public List<Account> findByAcctype(String type);
}
