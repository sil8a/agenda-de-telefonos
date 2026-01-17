package vista;

import controlador.CListaTfnos;
import modelo.CPersona;

public class PruebaCListaTfnos {
	public static void main(String[] args) {
		CListaTfnos agenda = new CListaTfnos();
		//Añadir contactos:
		
		
		
		agenda.añadir(new CPersona ("Ana","ana@gmail.com","111111111"));
		agenda.añadir(new CPersona ("Luis","luis@gmail.com","222222222"));
		agenda.añadir(new CPersona ("Mara","mara@gmail.com","33333333"));
		
		System.out.println("Agenda despues de añadir:");
	agenda.mostrarLista();
	
	//Buscar contacto:
	
	int pos = agenda.buscar("Luis");
	if(pos!= -1) {
		System.out.println("encontrado"+agenda.registro(pos));
	}else {
		System.out.println("No se encontro el telefono");
	}
	System.out.println("Agenda despues de eliminar");
	agenda.mostrarLista();
	
	//probar longitud
	System.out.println("Numero de contactos: "+agenda.longitud());
	
	//probar indice fuera de rango
	CPersona fuera = agenda.registro(10);
	if (fuera== null) {
		System.out.println("Indice fuera de rango");
	}
	
	
	
		}


		
	
	}
	

