static void imprimeInfo(Object obj) {
	//con pattern Matching
	if(obj instanceof Empleado emp) {
		//Empleado emp = (Empleado) obj;
		IO.println(emp);
	}else if (obj instanceof Estudiante est) {
		//Estudiante est = (Estudiante) obj;
		IO.println(est);
		
	}else {
		IO.println("El objeto recibido es invalido");
	}
}

void main() {
	Empleado empleado1 = new Empleado("Juan", "Pérez", "Gómez", Genero.Hombre, Dpto.Informatica);
	Empleado empleado2 = new Empleado("María", "López", "Ruiz", Genero.Mujer, Dpto.RRHH);
	Empleado empleado3 = new Empleado("Alex", "Sánchez", "Díaz", Genero.Otro, Dpto.Finanzas);

	Estudiante estudiante1 = new Estudiante("Carlos", "Martínez", "Pérez", Genero.Hombre, Facultad.Ingenieria);
	Estudiante estudiante2 = new Estudiante("Ana", "García", "Torres", Genero.Mujer, Facultad.Medicina);
	Estudiante estudiante3 = new Estudiante("Sam", "Ramírez", "Vega", Genero.Otro, Facultad.Informatica);

	
	imprimeInfo(estudiante1);
	imprimeInfo(empleado1);

}














