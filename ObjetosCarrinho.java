package poo;

public class ObjetosCarrinho {

	public static void main(String[] args) {
		Carrinho carrinho1 = new Carrinho();
		Carrinho carrinho2 = new Carrinho();
		
		carrinho1.setCor("Cinza");
		carrinho1.setMarca("TES Guardian");
		carrinho1.setPortas(4);
		carrinho1.setRodas(4);
		
		carrinho2.setCor("Amarelo");
		carrinho2.setMarca("Yumi Guardian");
		carrinho2.setPortas(2);
		carrinho2.setRodas(4);
	
		System.out.println("------OBJETOS 1-------");
		System.out.println(carrinho1.getCor());
		System.out.println(carrinho1.getMarca());
		System.out.println(carrinho1.getPortas());
		System.out.println(carrinho1.getRodas());
		System.out.println(carrinho1.fecharportas());
		System.out.println(carrinho1.andar());

		System.out.println("------OBJETOS 2-------");
		System.out.println(carrinho2.getCor());
		System.out.println(carrinho2.getMarca());
		System.out.println(carrinho2.getPortas());
		System.out.println(carrinho2.getRodas());		
		System.out.println(carrinho2.estacionar());
		System.out.println(carrinho2.trancarportas());
	}
}