void main() {
	
	/*el tipo string es inmutable
	 * 
	 * inmutable quiere decir una ves contruido no se puede modificar,
	 * como el tipo record, por ejemplo.
	 * 
	 * en la mayoria de ocaciones usar un tipo string es correcto pero
	 * si vamos a realizar algun tipo de operacion de concatenacion de cadenas
	 * de caracteres, utilizar un tipo string daria como resultado la generacion 
	 * de una gran cantidad de variables temporales que te podria consumir
	 * mucha memoria en cuyo caso, en lugar de utilizar un tipo string se debe 
	 * utilizar un stringBuilder que si es mutable y no genera variable temporales
	 * que agotarian la memoria del equipo*/
	
	//utilizar el tipo StringBuilder
	
	StringBuffer s = new StringBuffer("Victor");
	
	s.append("Rafael");
	s.append("Machado");
	
	IO.println(s.toString());
	
	/*Para entender el ejemplo del uso de stringBuilder para
	 * concactenar vamos a utilizar una sentencia que explicaremos
	 * en profundidad en breve que es la sentencia de control de flujo
	 * for que se utiliza para ejecutar un conjunto de sentecnias
	 * que se conoce a priori la cantidad de veces que se va ejecutat en el grupo
	 * de sentencias*/
	
	/*a modo de ejemplo para entender la sentencia for vamos a pedir por consola 
	 * que se suministre una palabra y dicha palabra ka vamos a ir concatenando
	 * en una variable de tipo string hasta que se llegue al valor 10 o la palabra
	 * recibida sea exit*/
	
	
	
}