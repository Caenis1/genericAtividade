package atividadeGeneric.dao;

import java.util.ArrayList;
import java.util.List;

public class GenericDAO <T>{
	
	private List<T> lista = new ArrayList<>();
	
	public void adicionar(T obj) {
		lista.add(obj);
	}
	
	public List<T> listar(){
		return lista;
	}

}
