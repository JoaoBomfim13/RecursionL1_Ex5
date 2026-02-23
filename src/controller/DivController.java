package controller;

public class DivController {

	public DivController() {}
	
	public double div (int n) {
		
		double x = 1;
//		Quando n for = 0 a divisão é impossível então retorna 1 para fechar a sequencia. 
		if (n == 0) {
			return 1;
		}
//		Enquanto n > 0 ele vai rodar a função para retornar 1/n e diminuir o n;
		else {
			return x/(double) n + div (n-1);
		}
	}
}
