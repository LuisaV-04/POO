package poo;

public class ObjetosCarro {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		Carro carro2 = new Carro();
		
		carro1.setCor("Amarelo");
		carro1.setMarca("Fiat");
		carro1.setCombustivel("Gasolina");
		carro1.setPortas("2");
		
		carro2.setCor("Branco");
		carro2.setMarca("Chevrolet");
		carro2.setCombustivel("Diesel");
		carro2.setPortas("4");
		
		System.out.println("------OBJETOS 1-------");
		System.out.println(carro1.getCor());
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getcombustivel());
		System.out.println(carro1.getPortas());
		System.out.println(carro1.acelerar());
		System.out.println(carro1.acionarTurbo());

		System.out.println("------OBJETOS 2-------");
		System.out.println(carro2.getCor());
		System.out.println(carro2.getMarca());
		System.out.println(carro2.getcombustivel());
		System.out.println(carro2.getPortas());		
		System.out.println(carro2.estacionar());
		System.out.println(carro2.acionarLimpador());
	}
}