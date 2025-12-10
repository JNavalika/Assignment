package com.tcs.assign.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import com.tcs.assign.entity.Account;
import com.tcs.assign.entity.BankTransaction;
import com.tcs.assign.exception.AccountNotFoundException;
import com.tcs.assign.exception.InsufficientBalanceException;
import com.tcs.assign.exception.InvalidAmountException;
import com.tcs.assign.exception.InvalidArgumentsException;
import com.tcs.assign.repository.AccountRepository;
import com.tcs.assign.repository.TransactionRepository;

import java.math.BigDecimal;
 
@Service
public class AccountService {
    private final AccountRepository accountRepo;
    private final TransactionRepository transactionRepo;
 
    public AccountService(AccountRepository accountRepo, TransactionRepository transactionRepo){
        this.accountRepo = accountRepo;
        this.transactionRepo = transactionRepo;
    }
 
    public Account findByAccountNumber(String acctNo){
        return accountRepo.findByAccountNumber(acctNo)
                .orElseThrow(() -> new AccountNotFoundException("Account " + acctNo + " not found"));
    }
 
    @Transactional
    public void deposit(String acctNo, BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new InvalidAmountException("Deposit amount must be positive");
        Account acct = findByAccountNumber(acctNo);
        acct.setBalance(acct.getBalance().add(amount));
        accountRepo.save(acct);
        transactionRepo.save(new BankTransaction("DEPOSIT", amount, null, acct));
    }
 
    @Transactional
    public void withdraw(String acctNo, BigDecimal amount){
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new InvalidAmountException("Withdrawal amount must be positive");
        Account acct = findByAccountNumber(acctNo);
        if (acct.getBalance().compareTo(amount) < 0)
            throw new InsufficientBalanceException("Insufficient funds");
        acct.setBalance(acct.getBalance().subtract(amount));
        accountRepo.save(acct);
        transactionRepo.save(new BankTransaction("WITHDRAW", amount, acct, null));
    }
 
    @Transactional
    public void transfer(String fromAcctNo, String toAcctNo, BigDecimal amount){
        if (fromAcctNo.equals(toAcctNo)) throw new InvalidArgumentsException("Cannot transfer to same account");
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) throw new InvalidAmountException("Transfer amount must be positive");
 
        Account from = findByAccountNumber(fromAcctNo);
        Account to = findByAccountNumber(toAcctNo);
 
        if (from.getBalance().compareTo(amount) < 0) throw new InsufficientBalanceException("Insufficient funds");
 
        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
 
        accountRepo.save(from);
        accountRepo.save(to);
 
        transactionRepo.save(new BankTransaction("TRANSFER", amount, from, to));
    }
}