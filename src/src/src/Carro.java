package src;

public class Carro {
	String marca, modelo;
	Integer ano;

	public Carro(String marca, String modelo, Integer ano) {

		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
	}

	public void exibirDetalhes() {
		System.out.println("Marca: " + marca + "Modelo: " + modelo + "Ano: " + ano);

	}
}
