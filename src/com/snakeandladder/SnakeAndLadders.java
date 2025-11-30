package com.snakeandladder;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadders {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Random rn = new Random();
		
		int position =0;
		
		Map<Integer,Integer> ladders = new HashMap();
		ladders.put(8, 34);
		ladders.put(17, 43);
		ladders.put(22, 98);
		ladders.put(56, 97);
		
		Map<Integer,Integer> snakes = new HashMap();
		snakes.put(99, 1);
		snakes.put(92, 78);
		snakes.put(69, 49);
		snakes.put(37, 11);
		
		while(position < 100) {
			
			System.out.println("Roll The Dice ...");
			sc.nextLine();
			
			
			int randomValue = rn.nextInt(6)+1 ;
			
			System.out.println("Dice Vslue  is "+ randomValue);
			
			position += randomValue;
			
			System.out.println("Your Position is "+ position);
			
			if(position > 100) {
				position -= randomValue;
				System.out.println("Your Position is reached Max so now u stayed where u are "+ position);
			}
			
			for(int lad : ladders.keySet()) {
				if(lad == position) {
					Integer value = ladders.get(lad);
					position = value;
					System.out.println("Congrats Your Position is "+ position);
					
				}
			}
			
			for(int snake : snakes.keySet()) {
				if(snake == position) {
					Integer value = snakes.get(snake);	
					position = value;
					
					System.out.println("Oop's Your Position is "+ position);
				
				}
			}
			
			if(position == 100) {
				System.out.println("You Won The Game ");
			}
			
			
			
			
		}
		
		
	}
}
