import com.example2.Coche;
import com.example2.Modelo;

void main() {
	
	/**
	 * Creacion o Instanciacion de nuestro primer objeto de tipo Persona
	 * 
	 * ¿Como se crea o instancia un objeto?
	 * 
	 * Utilizando un operador llamado new como prefijo de un constructor 
	 * (metodo que tiene el mismo nombre de la clase)
	 */
	
	/* La sentencia siguiente crea un objeto al cual no es posible acceder
	 * porque no se le ha asignado a ninguna variable la direccion, la referencia, 
	 * de la zona de memoria donde ha sido creado el objeto, por una parte, y 
	 * por otra, el objeto creado tendria una vida muy efimera porque el mecanismo
	 * de recoleccion de basura (garbage collector) de la JVM entraria y eliminaria
	 * el objeto del HEAP al no estar siendo referenciado por nadie. */
	new Persona();
	
	/* ¿Como tener una referencia del objeto creado? 
	 * Pues, declarando una variable del mismo tipo del objeto que se va crear */
	
	Persona persona1 = new Persona();
	
	/* Puedo accedar ahora a las propiedades del objeto creado porque tengo
	 * una referecia, tengo su direccion, en la variable persona1 */
	
	persona1.nombre = "Belen";
	persona1.primerApellido = "Peñas";
	
	IO.println("Nombre del objeto persona1: " + persona1.nombre);
	
	Persona persona2 = new Persona("Vivian", 1.65);
	
	Persona persona3 = new Persona("Vivian", 1.65);
	
	if (persona2 == persona3)
		
		IO.println("la referencia apunta a la misma zona de memoria");
	else IO.println("Las referencias apuntan a zonas diferentes en la memoria");
	
	/*
	 * quiero imprimir en la consola las propiedades del objeto que se le ha asignado
	 * a la variable de referencia persona3
	 * */
	
	IO.println("Imprimiendo persona3: "+ persona3);
	
	// si quiero comparar que persona2 y persona3 en cuanto a contendio son iguales
	
	if(persona2.equals(persona3))
		IO.println("el contenido es el mismo");
	
	else {
		
		IO.println("el contendio no es el mismo");
	}
	
	/* Los modificadores de acceso
	 * 
	 * public
	 * private
	 * protected
	 * package private (privado del paquete)
	 * */
	
	Coche coche1 = new Coche();
	
	//Asiganrle un nombre al propietario del coche
	
	/*el modificador de acceso privado (private) implica que el elemento
	 * (variable miembro o metodo de la clase) solamente puede ser accedido dentro de la propia
	 * clase, fuera de la clase ni tan siquiera por una instanccia de la misma clase*/
	
	/*importante una clase bien diseñada es aquella que tiene todas sus propiedades con
	 * modificador de acceso private y que solamente se relaciona con el mundo exteriro 
	 * a traves de metodos publicos, denominados getter and setter
	 * que acceden a dichas propiedades privadas
	 *  */
	
	coche1.setMarca("Toyota");
	
	/*Para establecer el propietario del coche 
	 * variante #1
	 * creando la instancia del obejto Persona previamente y pasandolo como parametro
	 * al metodo publicos setPropietario
	 * 
	 * */
	
	Persona propietarioCoche1 = new Persona();
	
	propietarioCoche1.nombre = "Eliso";
	
	coche1.setPropietario(propietarioCoche1);
	
	//definir el modelo de coche
	
	coche1.setModelo(Modelo.Clio);
	
	IO.println("Datos del propietario" + coche1);
	 
	 /*
	 * Variante #2
	 * pasar directamente el objeto Persona al metodo publico setPropietario
	 * sin crear la instancia del objeto previamente*/
	

}	
	
	
	
	
