package controlador;

import java.util.ArrayList;

import modelo.CPersona;

public class CListaTfnos {

	private ArrayList<CPersona>listaTelefonos = new ArrayList<CPersona>();
	
	

public CListaTfnos()
{listaTelefonos.ensureCapacity(100);
}
public CListaTfnos(ArrayList<CPersona> listaTelefonos) {
		
		this.listaTelefonos = listaTelefonos;
	}
public void añadir (CPersona objeto)
{
	listaTelefonos.add(objeto);
}
public boolean eliminar (String tel) {
	
	for(int i = 0 ; i < listaTelefonos.size();i++) {
		CPersona p = listaTelefonos.get(i);
		if(p.getTelefono().equals(tel)) {
			listaTelefonos.remove(i);
			return true;
		}
	}
	
	
	return false;}

public int buscar(String str) {
   
    for (int i = 0; i < listaTelefonos.size(); i++) {
              CPersona p = listaTelefonos.get(i);
                if (p.getNombre().toLowerCase().contains(str.toLowerCase())) {
            return i; 
        }
    }
    return -1; 
}
	

public CPersona registro (int i) {
	
	try {
		return listaTelefonos.get(i);
	}catch (IndexOutOfBoundsException e)
	{System.out.println("Error,Estas intentando acceder a una posición que no existe");}
	return null;}

public int longitud() {
	return listaTelefonos.size();}


public void mostrarLista()
{
if(listaTelefonos.isEmpty())	{
	System.out.println("La agenda está vacía");
}else {
	
	for(CPersona p : listaTelefonos) {
		System.out.println(p);
	}
}
}

}
