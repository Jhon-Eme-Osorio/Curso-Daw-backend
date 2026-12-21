import java.util.Iterator;

void main() {
	
	/*Para entender el ejemplo del uso de stringBuilder para
	 * concactenar vamos a utilizar una sentencia que explicaremos
	 * en profundidad en breve que es la sentencia de control de flujo
	 * for que se utiliza para ejecutar un conjunto de sentecnias
	 * que se conoce a priori la cantidad de veces que se va ejecutat en el grupo
	 * de sentencias*/
	
	/*a modo de ejemplo para entender la sentencia for vamos a pedir por consola 
	 * que se suministre una palabra y dicha palabra ka vamos a ir concatenando
	 * en una variable de tipo string hasta que se llegue al valor 5 o la palabra
	 * recibida sea exit*/
	
	String palabra = IO.readln("Suministre una palabra, porfa!! \n");
	
	//IO.println("La palabra suministrada es: " + palabra);
	
	String s = "";
	
	for (int i = 0; i <= 5 ; i++) {
		if (palabra.equals("exit")) {
			break;
		}
			
			
			s += palabra + " ";
			palabra = IO.readln("Suministre otra palabra, porfa!! \n");
		}
	  
	IO.println(s);
}














