package com.example;

/*
 * los elementos variables y metodos solamnte pueden existir en el plano de la clases y en 
 * el plano de las instancias
 * 
 * un elemento que vive en el plano de las clases es porque no necesita una
 * instancias objeto para existir y tiene el modificador static
 * 
 * por otra parte un elemto que existe en el plano de la instancias es porque necesita de una
 * instancia para poder existir
 * */
public class AmbitoDeLosElementos {
	
	static  int contador = 3;
	int contador2 = 24;
	
	public static void main(String[] args) {
		
		System.out.println(contador);
		
		//var obj = new AmbitoDeLosElementos();
		System.out.println(/*obj.contador2*/ new AmbitoDeLosElementos().contador2);
		
		var empleado1 = new Empleado();
		
		/*a los elementos static se accede prefijandolos con el nombre de la clase*/
		
		System.out.println("La naccionalidad del empleado1 es " + Empleado.NACIONALIDAD);
		
		/*viendo lo anterior nos damos cuenta el tipo enum es eminemtemente static*/
		
	}
	
}
