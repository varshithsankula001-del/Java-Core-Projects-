package com.snakeandladder;

public class Player {
	
	private int rank=0;
	private int pos =0;
	private String name;
	private boolean isWin;
	
	public Player() {
		// TODO Auto-generated constructor stub
	}

	public Player(int rank, int pos, String name, boolean isWin) {
		super();
		this.rank = rank;
		this.pos = pos;
		this.name = name;
		this.isWin = isWin;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public int getPos() {
		return pos;
	}

	public void setPos(int pos) {
		this.pos = pos;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isWin() {
		return isWin;
	}

	public void setWin(boolean isWin) {
		this.isWin = isWin;
	}
	
	

}
