package com.tcs.assign.entity;


import jakarta.persistence.*;
import java.math.BigDecimal;
 
@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable=false, unique=true)
    private String accountNumber;
 
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
 
    @Column(nullable=false)
    private BigDecimal balance = BigDecimal.ZERO;
 
        public Account() {}
    public Account(String accountNumber, User user){
        this.accountNumber = accountNumber;
        this.user = user;
        this.balance = BigDecimal.ZERO;
    }
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public BigDecimal getBalance() {
		return balance;
	}
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
    
}
 