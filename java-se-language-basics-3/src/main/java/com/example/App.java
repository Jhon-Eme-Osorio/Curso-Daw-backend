void main() {
	/*Los tipos de datos y operadores*/
	
	byte a = 20;
	short b = 20;
	
	/*
	 * la expresion sihuiente causa un erro porque los operandos se convierte al tipo int
	 * y no se puede almacenar un int en un short, finalmente
	 * como se solucions ?
	 * pues haciendo un type casting, que en castellano en las empresas se dice simplemente
	 * un casteo (forzar a convertir a un tipo de datos concreto)*/
	short resultado = (short) (a + b);
	
	/*Las sentencias de asignacion compuestas  (compound staments)*/
	
	int x = 4;
	
	x += 6; //x = x + 6
	
	IO.println("El resultado de la operacion es: " + x);
	
	/* la sentencia x = x + 6, no lo vas encontrar en el codigo de java
	 * en ningun lugar, pues aunque es perfectamente valido, utilizar
	 * una sentencia de asignacion compuesta es lo sugerido, no por
	 * que sea mas compacta solamente si no por la conversion de tipo 
	 * implicita que hace que evita el casteo*/
	
	short xx = 40;
	long yy = 20L;
	
	//xx = xx + yy;
	
	xx += yy;
	
	/*operador de autoincremento y auto decremento*/
	
	/*
	 * para su explicacion utilizaremos una herramienta que se llama JSHELL, que
	 * antes no existia en java, que en python ha existido simepre, y que esta
	 * disponible desde hace algunas versiondes de java
	 */
	
	/*Para que sirve jshell
	 * 
	 * permite evaluar expresiones complejas sin tener que crear metodos main ni clases*/
	
	/*cuando es operador de auto incremento ++ o auto decremento --
	 * esta solo en una expresion da exactamente igual que vaya delante o
	 * detras No asi cuando esta en una expresion conjuntamente con otros operadores*/

	int z = 1;
	
	++z;
	z++;
	
	/*en una expresion si importa donde se ubique el operador de auto incremento o auto dremento
	 * */
	
	int j = 3 + ++z;
	
	j = 3 + z++;
}














