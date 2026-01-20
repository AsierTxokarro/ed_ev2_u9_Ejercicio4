package org.cuatrovientos.ed;

import java.util.Scanner;

public class Utils {
	static Scanner scan = new Scanner(System.in);
	static String paraLeer;
public static int show_menu() {
	
	System.out.println("*******WELCOME********");
	System.out.println("0: Salir");
	System.out.println("1: Añadir");
	System.out.println("2: Borrar");
	System.out.println("3: Mostrar total");
	return Integer.parseInt(scan.nextLine());
}
public static void state_machine(int opt, Invoice factura) {
	switch(opt) {
	case 1: {
		// añadir producto
		String nombre;
		int cantidad;
		float valor;
		System.out.println("Nombre del producto: ");
		nombre = scan.nextLine();
		System.out.println("Cantidad del producto: ");
		paraLeer = scan.nextLine();
		cantidad = Integer.parseInt(paraLeer);
		System.out.println("Precio del producto: ");
		paraLeer = scan.nextLine();
		valor = Float.parseFloat(paraLeer);
		Product p = new Product(nombre, cantidad, valor);
		
		try {
			factura.add(p);
		}catch(NumberFormatException e) {
			System.out.println("No se ha podidio añadir");
		}
		
			break;
	}
	case 2: {
	    System.out.println("Name of the product that you want to remove: ");
	    String nameP = scan.nextLine();

	    System.out.println("Quantity of the product that you want to remove: ");
	    int cantidad = Integer.parseInt(scan.nextLine());

	    System.out.println("Price of the product that you want to remove: ");
	    float precio = Float.parseFloat(scan.nextLine());

	    int indexToRemove = -1;

	    for (int i = 0; i < factura.products.size(); i++) {
	        Product pr = factura.products.get(i);

	        if (pr.getName().equalsIgnoreCase(nameP)
	                && pr.getCantidad() == cantidad
	                && Float.compare(pr.getPrecio(), precio) == 0) {
	            indexToRemove = i;
	            break; // importante: paras al encontrarlo
	        }
	    }

	    if (indexToRemove != -1) {
	        factura.products.remove(indexToRemove); // o factura.remove(indexToRemove) si lo has hecho así
	        System.out.println("Producto eliminado");
	    } else {
	        System.out.println("No se ha encontrado ningun producto con esos datos");
	    }

	    break;
	}

	case 3: {
		//Mostrar
		factura.total();
		break;
	}
	}
}
}
