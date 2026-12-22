void main() {
	/*ejemplo de stringBuilder para concatenar todas las letras del alfabeto
	 * en una variable y comprobar que no se generan variables temporales
	 * a diferencia de si se implementara con un tipo string*/
	
	StringBuilder sb = new StringBuilder();
	
	for (char letra = 'a'; letra <= 'z'; letra++) {
		
		sb.append(letra);	
	}
	
	IO.println(sb.toString());
}