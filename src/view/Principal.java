package view;

import javax.swing.JOptionPane;

import controller.DivController;
public class Principal {

	public static void main (String[] args) {
		
		int n = Integer.parseInt(JOptionPane.showInputDialog("Insira n"));
		
		DivController divController = new DivController();
		
		double res = divController.div(n);
		
		System.out.print(res);
	}
}
