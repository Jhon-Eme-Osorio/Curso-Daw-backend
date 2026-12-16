void main() {
	IO.println("Hola Mundo!!");
	
	Persona persona1 = new Persona();
	
	persona1.setNombre("Susana");
	
	var persona2 = new Persona();
	
	persona2.setNombre("Susana");
	
	boolean cmpPersona = persona1.equals(persona2);
}