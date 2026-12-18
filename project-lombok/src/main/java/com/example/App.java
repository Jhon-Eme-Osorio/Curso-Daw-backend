import java.time.LocalDate;
import java.time.Month;

void main(){
	
	Persona persona1 = Persona.builder()
			.nombre("belen")
			.fechaNacimiento(LocalDate.of(1991, Month.FEBRUARY, 11))
			.build();
	
	var persona2 = Persona.builder()
			.nombre("vivian")
			.genero(Genero.Mujer)
			.build();
	
	
}
