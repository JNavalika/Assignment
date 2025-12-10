package com.tcs.assign.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.assign.entity.BankTransaction;


 
public interface TransactionRepository extends JpaRepository<BankTransaction, Long> {
    
}