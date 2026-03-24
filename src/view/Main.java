package view;

import javax.swing.JOptionPane;

import controller.FatController;

public class Main {

	public static void main(String[] args) {
		int valor;
		do {
			valor = Integer.parseInt(JOptionPane.showInputDialog("Insira um valor de 1 a 10: "));
		}while(valor <= 0 || valor > 10);
		
		FatController fc = new FatController();
		
		int res = fc.fatorial(valor);
		System.out.println("Resultado: "+res);
	}

}
