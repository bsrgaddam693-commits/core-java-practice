package com.array;

import java.util.Scanner;

public class TestTicTocToe {

	static char[][] board = new char[3][3];
	static char player = 'X';
	static Scanner s = new Scanner(System.in);

	public static void main(String[] args) {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';
			}
		}
		System.out.println("Start game !!!");
		printBoard();
	}

	private static void printBoard() {
		System.out.println("---------------------");
		for (int i = 0; i < board.length; i++) {
			System.out.println(" | ");
			for (int j = 0; j < board.length; j++) {
				System.out.println(board[i][j]+" | ");
			}
			System.out.println();
			System.out.println("---------------------");
		}

	}

}
