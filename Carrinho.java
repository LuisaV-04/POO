package poo;

public class Carrinho {
	String cor;
	String marca;
	int portas;
	int rodas;
	
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getPortas() {
		return portas;
	}
	public void setPortas(int portas) {
		this.portas = portas;
	}
	public int getRodas() {
		return rodas;
	}
	public void setRodas(int rodas) {
		this.rodas = rodas;
	}
		
	public String fecharportas() {
		return "Fechando as portas";
	}
	public String trancarportas() {
		return "Trancando portas";
	}
	public String andar() {
		return "O carrinho está andando";
	}
	public String estacionar() {
		return "O carrinho está estacionando";
	}	
}
