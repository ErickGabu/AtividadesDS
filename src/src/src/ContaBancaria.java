package src;

public class ContaBancaria {

//4. Crie uma classe ContaBancaria com atributos titular e saldo. Adicione métodos depositar e sacar.

//5. Crie uma classe Produto com atributos nome e preco. Adicione um método que aplica desconto ao preço.


	private double saldo;
	
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo() {
		if(saldo >= 0) {
			this.saldo = saldo;
				
			}else {
				System.out.println("Saldo não pode ser negativo!");
			}
		}
	
	}



