package com.atm;

import java.util.Scanner;

public class AtmTest {

	public static void main(String[] args) {
		
		UserDetails sai = new UserDetails("Sai","989898",1234,1000);
		
		AtmProcess atm = new AtmProcess(sai);
		//atm.withdraw();
		//atm.deposit();
		//atm.checkBalance();
		
		System.out.println("Welcome to ATM \n Choose The Services \n A -> Check Balance \n B -> Deposite \n C -> WithDraw \n");
		Scanner sc = new Scanner(System.in);
		String options = sc.nextLine();
		
		switch(options) {
		   
		case "A" : atm.checkBalance();
		          break;
		          
		case "B" : atm.withdraw();
                  break;
                  
		case "C" : atm.withdraw();
                   break;
		
		}
		
	}

}
