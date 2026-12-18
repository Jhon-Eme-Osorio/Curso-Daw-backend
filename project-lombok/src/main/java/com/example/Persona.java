/*los tipos de datos pueden ser primitivos u objetos
	 * 
	 * que diferencia hay
	 * 
	 * los primitivos se escriben todo en letras minusculas y los objetos
	 * con la primera letra en mayuscula
	 * los primitivos no tienen propiedades ni metodos, los objetos si
	 * 
	 * los objetos no existen son un envoltorio de los 
	 * primitivos por lo cual siempre que sea posible el tipo de datos
	 * se debe selecionarse como primitivo
	 * 
	 * excepto el tipo String (no existe primitivo String),
	 * todos los primitivos tienen su contraparte Objeto
	 * 
	 * */


package com.example;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Persona {
	
	private String nombre;
	private String primerApellido;
	private String segundoApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;
	
		
	

}
