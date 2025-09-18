package controller;

import java.util.concurrent.Semaphore;

public class ContaThread extends Thread{

	private int idConta = (int) threadId();
	private int saldoConta = (int)(Math.random() * 5001);
	
	private static Semaphore semaforoSaque = new Semaphore(1);
	private static Semaphore semaforoDeposito = new Semaphore(1);
	private static Semaphore semaforoContador = new Semaphore(1);
	private static int saques;
	private static int depositos;
	
	public ContaThread() {
		super();
	}
	
	@Override
	public void run() {
		try {
			int valor = geraValorTransacao();
			executaTransacoes(saldoConta, valor);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}


	public static void geraTransacoes() {
		depositos = (int)(Math.random() * (20-0+1));
		saques = 20 - depositos;
	}
	
	private void executaTransacoes(int saldo, int valorTransicao) {
		
		while (true) {
	        int tipoTransacao;
	
	        try {
	            semaforoContador.acquire();
	
	            if (depositos <= 0 && saques <= 0) {
	                break; // todas as transações concluídas
	            }
	
	            tipoTransacao = (int)(Math.random() * 2);
	
	            if (tipoTransacao == 1 && depositos > 0) {
	                depositos--; 
	            } else if (tipoTransacao == 0 && saques > 0) {
	                saques--; 
	            } else if (depositos > 0) {
	                tipoTransacao = 1;
	                depositos--;
	            } else {
	                tipoTransacao = 0;
	                saques--;
	            }
	
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	            return;
	        } finally {
	            semaforoContador.release();
	        }
	
	        // executa a transação reservada
	        if (tipoTransacao == 1) {
	            deposito(saldo, valorTransicao);
	        } else {
	            saque(saldo, valorTransicao);
	        }
		}
	}
		
	
	
	private void deposito(int saldo, int valorTransicao) {
		try {
			System.out.println("#" + idConta + ": Está esperando para fazer um deposito");
			semaforoDeposito.acquire();
			saldo += valorTransicao;
			saldoConta = saldo;
			System.out.println("#" + idConta + ": fez um deposito | Agora faltam " + depositos + " depositos");
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}finally {
			semaforoDeposito.release();
		}
	}

	private void saque(int saldo, int valorTransicao) {
		try {
			System.out.println("#" + idConta + ": Está esperando para fazer um saque ");
			semaforoSaque.acquire();
			saldo -= valorTransicao;
			saldoConta = saldo;
			System.out.println("#" + idConta + ": fez um saque | Agora faltam " + saques + " saques");
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}finally {
			semaforoSaque.release();
		}
		
	}

	private int geraValorTransacao() {
		
		int valor = (int) (Math.random() * (1000 - 5 + 1))+5;
		
		return valor;
	}
	
	
	
}
