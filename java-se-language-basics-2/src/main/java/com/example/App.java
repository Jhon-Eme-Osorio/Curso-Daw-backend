void main() {
	IO.println("Hola Mundo!!");
	
	Persona persona1 = new Persona();
	
	persona1.setNombre("Susana");
	
	var persona2 = new Persona();
	
	persona2.setNombre("Susana");
	
	boolean cmpPersona = persona1.equals(persona2);
	
	if(cmpPersona)
		IO.println("El contenido de persona1 y persona2 es el mismo");
		else
			IO.println("El contenido es diferente");
	
	IO.println(cmpPersona 
			? "El contenido de persona1 y persona2 es el mismo" 
		    : "El contenido es diferente" );
			
}