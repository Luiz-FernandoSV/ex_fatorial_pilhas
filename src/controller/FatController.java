package controller;

import br.aluno.LuizFernando.pilhaInt.PilhaInt;

public class FatController {
	public FatController() {
		super();
	}

	public int fatorial(int valor) {
		PilhaInt pilha = new PilhaInt();
		for(int i = valor; i >= 1; i--) {
			
			pilha.push(i);
		}
		
		
		int acumulador = 1;
		while(!pilha.isEmpty()) {
			try {
				acumulador = acumulador * pilha.pop();
			}catch(Exception e) {
				System.out.println(e.getStackTrace());
			}
		}
		return acumulador;
	}
}
