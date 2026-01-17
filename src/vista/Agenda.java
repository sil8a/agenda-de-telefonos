package vista;

import java.util.Scanner;
import controlador.CListaTfnos;
import modelo.CPersona;

public class Agenda {
static Scanner sc = new Scanner(System.in);	
public static void main(String[] args) {
	
	CListaTfnos miAgenda = new CListaTfnos();
	int opcion;
	
	do{
		opcion = menu();
		switch(opcion) {
		case 1: 
			buscar(miAgenda);
			break;
		case 2: 
			mostrarAgenda(miAgenda);
			break;
		case 3:
			añadir(miAgenda);
			break;
		case 4: 
			eliminar(miAgenda);
			break;
		case 5:
			System.out.println("hasta luego...");
			break;
			default:
				System.out.println("Opción no válida");
		
		}
		System.out.println("---------------------------");
		
	}while(opcion !=5); 
}
	public static int menu() {
		
		int op = 0; 
		
		do {
		System.out.println("MENU DE ENTRADA");
		System.out.println("1 Buscar");
		System.out.println("2 Mostrar agenda");
		System.out.println("3 Añadir");
		System.out.println("4 Eliminar");
		System.out.println("5 Salir");
		System.out.println("elige una opcion");
		
		try {
		op = sc.nextInt();
		}catch ( java.util.InputMismatchException e) {
			System.out.println("Error! Debes escribir un Numero entero.");
			op=0;}
		
		sc.nextLine();
		
		if(op <1 || op >5) {
			System.out.println("Error: Introduce un numero del 1 al 5.");
		}
		}while(op < 1 || op >5);
		return op;}
		
		



	
	public static void buscar(CListaTfnos listatfnos) {
	
		System.out.println("BUSCAR CONTACTO");
		System.out.println("Introduce el nombre o parte de el");
		String busqueda = sc.nextLine();
		int posicion = listatfnos.buscar(busqueda);
		if (posicion == -1) {
			System.out.println("No se ha encontrado a nadie con ese nombre");
		
		}else {
					
		CPersona contacto = listatfnos.registro(posicion);	
		System.out.println("Encontrado");
	System.out.println("Nombre"+contacto.getNombre());	
	System.out.println("Email"+contacto.getEmail());	
	System.out.println("Teléfono"+contacto.getTelefono());	
	
		
	}
		
	}
	public static void mostrarAgenda(CListaTfnos listatfnos) {
	System.out.println("LISTA DE CONTACTOS");
	listatfnos.mostrarLista();
	}
	

	
	public static void añadir(CListaTfnos listatfnos) {
		
	System.out.println("AÑADIR CONTACTO:");	
	System.out.println("Nombre:");	
	String nombre= sc.nextLine();
	System.out.println("Email: ");	
	String email = sc.nextLine();
	System.out.println("Teléfono: ");	
    String telefono = sc.nextLine();
		
    CPersona nuevaPersona = new CPersona(nombre, email, telefono);
    listatfnos.añadir(nuevaPersona);
    System.out.println("Contacto guardado correctamente");}
    

	public static void eliminar (CListaTfnos listatfnos) {
		
		System.out.println("ELIMINAR CONTACTO:");
		System.out.println("Introduce el número de contacto a borrar");
String tfn = sc.nextLine();
boolean eliminado = listatfnos.eliminar(tfn);
if (eliminado) {
System.out.println("El contacto ha sido eliminado");	
	
	
}else {
	System.out.println("Error: No existe ningún contacto con ese teléfono");
	
}
	
	
	
	
	

	
	
		
	
	}

}
