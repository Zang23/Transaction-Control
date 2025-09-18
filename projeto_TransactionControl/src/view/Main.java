package view;

import controller.ContaThread;

public class Main {

	public static void main(String[] args) {
		
		ContaThread.geraTransacoes();
		
		for(int i = 0; i < 20; i++) {
			ContaThread ct = new ContaThread();
			ct.start();
		}
	}
	
}
