package poo;

public class Carro {
	String cor;
	String marca;
	String combustivel;
	String portas;
	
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
	public String getcombustivel() {
		return combustivel;
	}
	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}
	public String getPortas() {
		return portas;
	}
	public void setPortas(String portas) {
		this.portas = portas;
	}
	public String acelerar() {
		return "Acelerando";
	}
	public String estacionar() {
		return "Estacionando";
	}
	public String acionarLimpador() {
		return "Acionando Limpador";
	}
	public int acionarTurbo () {
		return 125;
	}
}