package atividadeGeneric;

import atividadeGeneric.dao.GenericDAO;
import atividadeGeneric.domain.Carro;
import atividadeGeneric.domain.Ford;
import atividadeGeneric.domain.Honda;
import atividadeGeneric.domain.Toyota;

public class App {

	public static void main(String[] args) {
		
		 GenericDAO<Carro> carroDAO = new GenericDAO<>();

	        carroDAO.adicionar(new Honda("Civic"));
	        carroDAO.adicionar(new Toyota("Corolla"));
	        carroDAO.adicionar(new Ford("Mustang"));

	        System.out.println("Carros cadastrados:");
	        for (Carro c : carroDAO.listar()) {
	            System.out.println(c);
	        }

	}

}
