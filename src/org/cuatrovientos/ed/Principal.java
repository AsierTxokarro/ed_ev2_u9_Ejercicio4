package org.cuatrovientos.ed;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		int option = 0;
		Scanner scan = new Scanner(System.in);
		Invoice factura = new Invoice("Ander");
		do {
			// show menu
			option = Utils.show_menu();
			// state machine
			Utils.state_machine(option, factura);
			
		}while(option != 0);
		
	}

}
