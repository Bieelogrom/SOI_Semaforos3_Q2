package controller;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class ThreadCorredor extends Thread {
	private int idPessoa;
	private int velocidadeMinima;
	private int velocidadeMaxima;
	private static Semaphore semCruzarPorta = new Semaphore(1);
	private Random rnd = new Random();
	
	public ThreadCorredor(int idPessoa, int velocidadeMinima, int velocidadeMaxima) {
		this.idPessoa = idPessoa;
		this.velocidadeMinima = velocidadeMinima;
		this.velocidadeMaxima = velocidadeMaxima;
	}
	
	@Override
	public void run() {
		try {
			System.out.println("O corredor "+idPessoa+" começou a cruzar o corredor!");
			cruzarCorredor();
			System.out.println("O corredor "+idPessoa+" chegou ao fim do corredor!");
			semCruzarPorta.acquire();
			abrirECruzarPorta();
			System.out.println("O corredor "+idPessoa+" saiu pela porta!");
		}catch(Exception e) {
			String msg = e.getMessage();
			System.err.println(msg);
		}finally {
			semCruzarPorta.release();
		}
	}

	private void abrirECruzarPorta() throws Exception {
		int tempo = rnd.nextInt((2000 - 1000) + 1) + 1000;
		System.out.println("O corredor "+idPessoa+" está cruzando a porta porta por "+(tempo / Math.pow(10,-3))+"s.");
		Thread.sleep(tempo);
	}

	private void cruzarCorredor() throws Exception {
		int distanciaTotal = 200;
		int distancia = distanciaTotal;
		
		while(distancia > 0) {
			int sub = rnd.nextInt((velocidadeMaxima - velocidadeMinima) + 1) + velocidadeMinima;
			distancia -= sub;
			Thread.sleep((long) (sub * Math.pow(10, 3)));
			int percorrida = distanciaTotal - Math.max(distancia, 0);
			double percentual = (percorrida * 100.0) / distanciaTotal;
			System.out.printf("O corredor %d avançou %.2f%%%n", idPessoa, percentual);
		}
	}
}
