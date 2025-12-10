package com.tcs.assign.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.assign.entity.Account;

import java.util.Optional;
 
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountNumber(String accountNumber);
}
