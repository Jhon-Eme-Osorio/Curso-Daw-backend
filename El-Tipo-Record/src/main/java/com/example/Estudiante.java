/*El tipo record no lo busques en la documentacion de java 8 es prosterior
 * 
 * Automatiza todo lo que normalmente hacemos con una clase bien diseñada,
 * que: 
 * automaticamente las propiedades les pone modificador de acceso privado
 * genera los metodos de acceso con el mismo nombre que las propiedades del record 
 * solo los equivalentes al getters
 * genera los constructores sin parametros y el que incluye todos los campos del record
 * genera los metodos toString(), equals and hashCode()
 * 
 * entonces ya no se necesitan las clases?
 * si, se siguen necesitando en aquellas situaciones donde sea necesario modificar el objeto creado,
 * porque el record es inmutable (una vez creado no se puede modificar)
 * 
 * el recor tampoco se puede heredar ni el hereda de nadie
 * 
 * el record si se puede implementar interfaces
 * 
 * el record es especialmente util para los DTOs (data transfer objects)
 * 
 * para que el record necesita de lombok
 * 
 * en principio para nada, pero se utilizas el patron builder del lombok te facilita
 * la creacion o instanciacion*/
package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;

@Builder
public record Estudiante( 
	
	String nombre,
	String apellido1,
	String apellido2,
	Genero genero,
	int totalAsignaturas,
	LocalDate fechaAlta,
	LocalDate fechaNacimiento,
	Facultad facultad,
	BigDecimal beca) {

}
