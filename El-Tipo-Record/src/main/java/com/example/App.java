import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.example.Estudiante;
import com.example.Facultad;
import com.example.Genero;

void main() {
	/*Ejemplo del tipo BigDecimal, especialmente creado para almacenar currency (moneda)
	 * 
	 * Creacion o instanciacion de un objeto de tipo record Estudiante,
	 * sin el patron de Builder de lombok*/
	
	BigDecimal salario;
	
	salario = new BigDecimal(3500.45);
	
	//Creacion de tipo record estudiante sin el patron lombok
	Estudiante estudiante1 = new Estudiante(
			"Juan",
			"Garcia",
			"Lopez",
			Genero.Hombre,
			8,
			LocalDate.of(2024, 9, 1),
			LocalDate.of(2002, 5, 14),
			Facultad.Biologia,
			new BigDecimal("1200.50"));
	
	Estudiante estudiante2 = new Estudiante(
			"Carlos",
			"Martinez",
			"Perez",
			Genero.Hombre,
			10,
			LocalDate.of(2023, 9, 1),
			LocalDate.of(2001, 11, 3),
			Facultad.Derecho,
			new BigDecimal("800.00"));
	
	Estudiante estudiante3 = new Estudiante(
			"Ana",
			"Rodriguez",
			"Sanchez",
			Genero.Mujer,
			6,
			LocalDate.of(2025, 9, 1),
			LocalDate.of(2003, 2, 22),
			Facultad.Administracion,
			new BigDecimal("1500.75"));
	
	IO.println(estudiante1);
	IO.println(estudiante2);
	IO.println(estudiante3);
}
