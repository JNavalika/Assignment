package com.tcs.assign.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tcs.assign.entity.Account;
import com.tcs.assign.entity.User;
import com.tcs.assign.repository.AccountRepository;
import com.tcs.assign.repository.UserRepository;

import java.util.UUID;
 
@Service
public class UserService {
    private final UserRepository userRepo;
    private final AccountRepository accountRepo;
 
    public UserService(UserRepository userRepo, AccountRepository accountRepo){
        this.userRepo = userRepo;
        this.accountRepo = accountRepo;
    }
 
    @Transactional
    public Account registerUser(String name, String email, String password){
        // simple validation
        if (name == null || email == null || password == null) {
            throw new IllegalArgumentException("Invalid registration details");
        }
        if (userRepo.findByEmail(email).isPresent()){
            throw new IllegalArgumentException("Email already registered");
        }
 
        User u = new User(name, email, password);
        userRepo.save(u);
 
        String acctNo = generateAccountNumber();
        Account account = new Account(acctNo, u);
        accountRepo.save(account);
        return account;
    }
 
    public User login(String email, String password){
        return userRepo.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
    }
 
    private String generateAccountNumber(){
        
        return "ACCT-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
}