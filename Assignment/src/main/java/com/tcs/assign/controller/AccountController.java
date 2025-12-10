package com.tcs.assign.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.tcs.assign.entity.Account;
import com.tcs.assign.service.AccountService;

import java.math.BigDecimal;
 
@Controller
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;
    public AccountController(AccountService accountService){ this.accountService = accountService; }
 
    @GetMapping("/balance")
    public String balance(@RequestParam String acctNo, Model m){
        Account a = accountService.findByAccountNumber(acctNo);
        m.addAttribute("account", a);
        return "balance";
    }
 
    @GetMapping("/deposit")
    public String depositForm(){ return "deposit"; }
 
    @PostMapping("/deposit")
    public String deposit(@RequestParam String acctNo, @RequestParam String amount, Model m){
        accountService.deposit(acctNo, new BigDecimal(amount));
        m.addAttribute("message", "Deposit successful");
        m.addAttribute("account", accountService.findByAccountNumber(acctNo));
        return "success";
    }
 
    @GetMapping("/withdraw")
    public String withdrawForm(){ return "withdraw"; }
 
    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String acctNo, @RequestParam String amount, Model m){
        accountService.withdraw(acctNo, new BigDecimal(amount));
        m.addAttribute("message", "Withdrawal successful");
        m.addAttribute("account", accountService.findByAccountNumber(acctNo));
        return "success";
    }
 
    @GetMapping("/transfer")
    public String transferForm(){ return "transfer"; }
 
    @PostMapping("/transfer")
    public String transfer(@RequestParam String fromAcct, @RequestParam String toAcct, @RequestParam String amount, Model m){
        accountService.transfer(fromAcct, toAcct, new BigDecimal(amount));
        m.addAttribute("message", "Transfer successful");
        m.addAttribute("fromAccount", accountService.findByAccountNumber(fromAcct));
        m.addAttribute("toAccount", accountService.findByAccountNumber(toAcct));
        return "success";
    }
}