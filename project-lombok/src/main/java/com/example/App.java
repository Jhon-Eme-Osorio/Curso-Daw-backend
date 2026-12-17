import java.time.LocalDate;
import java.time.Month;

void main(){
	Persona persona1 = new Persona();
	Persona persona2 = new Persona(
									"belen", 
									"Peñas", 
									Genero.Mujer, 
								   LocalDate.of(1995, Month.FEBRUARY, 11), 
								   1.64);
	
	
}
