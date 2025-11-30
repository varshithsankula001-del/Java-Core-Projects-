package com.atm;

public class UserDetails {
	
	private String name;
	private String accountNumber;
	private int pin;
	private double balance;
	
	public UserDetails() {
		
	}

	public UserDetails(String name, String accountNumber, int pin, double balance) {
		super();
		this.name = name;
		this.accountNumber = accountNumber;
		this.pin = pin;
		this.balance = balance;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	

}
