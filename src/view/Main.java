package view;

import java.util.Random;

import controller.ThreadCorredor;

public class Main {
	public static void main(String[] args) {
		for(int i = 1; i <= 4; i++) {
			ThreadCorredor tc = new ThreadCorredor(i, 4, 6);
			tc.start();
		}
	}
}
