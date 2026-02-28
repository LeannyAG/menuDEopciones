package menu;

import java.util.Scanner;

public class MenuDEopciones {
	 static Scanner scanner = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		
		
		int opcion;

        do {
            mostrarmenu();
            System.out.println("¡BIENVENIDO! seleccione la opcion que desea");
            try {
                opcion = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Debe ingresar un numero valido.");
                scanner.next(); // limpia el error
                opcion = -1;    // para que no entre en ningun case
            }
            switch(opcion) {
                case 1: calculadora(); break;
                case 2: validacionDeContraseña(); break;
                case 3: NumerosPrimos(); break;
                case 4: SumaNumerosPares(); break;
                case 5: ConversionTemperatura(); break;
                case 6: ContadorVocales(); break;
                case 7: CalculoFactorial(); break;
                case 8: jugoAdivinanza(); break;
                case 9: PasoReferencia(); break;
                case 10: TablaDeMultiplicar(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }

        } while(opcion != 0);

    } 

    public static void mostrarmenu() {
        System.out.println("1. Calculadora Basica");
        System.out.println("2. Validacion de contraseña");
        System.out.println("3. Numeros primos");
        System.out.println("4. Suma de numeros pares");
        System.out.println("5. Conversión de temperatura");
        System.out.println("6. Contador vocales");
        System.out.println("7. Calculo Factorial");
        System.out.println("8. Juego de adivinanza");
        System.out.println("9. Paso por referencia");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0. Salir");
    }





    public static void calculadora() {

        
        int opcion = 0;

        do {
            System.out.println("\n--- CALCULADORA BASICA ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Salir");
            System.out.print(" Seleccione  la opcion: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    suma();
                    break;
                case 2:
                    resta();
                    break;
                case 3:
                    multi();
                    break;
                case 4:
                    divi();
                    break;
                case 5:
                    System.out.println("Saliendo de la calculadora...");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    System.out.println(); //linea en blanco
            }

        } while (opcion != 5);
    }
    
    public static void suma() {
    	
    
    	int[] numeros = pedirDosNumeros();  //usando arrays para hacer el programa con mas orden 
    	System.out.println("el resultado de la suma es:   "+(numeros[0] + numeros [1])); //posicion o primer numero y el 1 es la posicion del numero 2 
   }
	  
     public static void resta() {
	int []numeros = pedirDosNumeros();
	System.out.println("el resultado de la resta es:  "+ (numeros[0] - numeros[1]));
   }
   
 public static void  multi(){
	 int []numeros = pedirDosNumeros();
		System.out.println("el resultado de la resta es:  "+ (numeros[0] * numeros[1]));
 }
   
   static void divi() {
	   int []numeros = pedirDosNumeros(); //realiza la division de dos numeros 
	   if(numeros[1] == 0) {             
		   System.out.println("no se pueden dividir entre cero");   // valida que no se divida entre cero 
		 
	   } else {
		   System.out.println("e resultado de la division es:  "+((double)numeros[0] / numeros[1])); //convierte el primer numero en double para obtner resultado con decimales 
	   }
		
   }

   public static int[] pedirDosNumeros() {  //permite guardar varios valores al mismo tiempo 
	    System.out.print("Primer numero: ");
	    int no1 = pedirNumero();
                                              //pide y garantiza que los numeros sean validos, luego almacena los numeros en un arreglo de tipo int 
	    System.out.print("Segundo numero: ");
	    int no2 = pedirNumero();

	    return new int[]{no1, no2};
	}
   
  public static int pedirNumero() {
   
                                         //
    while (!scanner.hasNextInt()) {   //verifica si el numero es ingresado es un numero entero 
        System.out.println("Ingrese un numero valido:");
        scanner.next();
    }

    return scanner.nextInt();
  }

public static void validacionDeContraseña() {
	System.out.println("\n-----VALIDACION DE CONTRASEÑA------");
	
	String contra;
	do {
		System.out.println("ingrese la contraseña; ");
		contra = scanner.nextLine();
		
		 String contraseñaCorrecta = "1234";
		 if(!contra.equals(contraseñaCorrecta)) {
		     System.out.print("contraseña incorrecta. Intente nuevamente ");
		    }
	}while(!contra.equals("1234"));
		        System.out.println("CONSTRASEÑA CORRECTA ");
		        System.out.println(); // linea en blanco
	}
	



public static boolean esPrimo (int numero ) {
	
	if(numero <= 1) {
		return false;
	}
	for (int i = 2; i < numero; i++) {
		if (numero % i == 0) {
			return false;
		}
	}
	
	return true;	
}
	

   public static void NumerosPrimos() {
	  
	   
	   System.out.println("ingrese un numero ");
	   int numero = scanner.nextInt();
	   
	   if(esPrimo(numero)) {
		   System.out.println("-- EL NUMERO ES PRIMO -- ");
		   System.out.println(); //linea en blanco
		   }else {
			   System.out.println("--EL NUMERO NO ES PRIMO --");
			   System.out.println(); //linea en blanco
		   }
		   
	   }
   
	public static void SumaNumerosPares() {
		  
		  int numero = -1;
		  int suma = 0;
		  
		  System.out.println("ingrese numeros enteros (0 para terminar) ");
		  
		  while(numero != 0) {
			  numero = scanner.nextInt();
			  
			 if(numero % 2 == 0 && numero != 0) {
				 suma += numero;
				 
			 }
		  }
		  System.out.println("la suma de los numeros pares es: "+ suma);
		  System.out.println(); //linea en blanco
	}
	
	public static double celsiusAfahrenheit(double celsius) {
		return (celsius * 9 / 5) + 32;
	}
	
public static double fahrenheitAcelsius(double fahrenheit) {
	return (fahrenheit -32) * 5 / 9;
}
	
 public static void ConversionTemperatura() {
	   
	 System.out.println("1.celsius a fahrenheit ");
	 System.out.println("2.fahrenheit a celsius  ");
	 System.out.println("elija la conversion que desea hacer: ");
	 
	 int opcion = scanner.nextInt();
	         if (opcion == 1) {
	        	 System.out.println("ingrese la temperatura en celsius: ");
	        	 
	        	 if(scanner.hasNextDouble()) { //valida que sea numerico 
	        		 double celsius = scanner.nextDouble();
	        		 double resultado =celsiusAfahrenheit(celsius);
	        		 System.out.println("resultado "+ resultado +"°F");
	        		 }else {
	        			 System.out.println("ERROR: ingrese un numero valido ");
	        		 }
	         }else if(opcion == 2) {
	        	 System.out.println("ingrese la temperatura en fahrenheit");
	        	 
	        	 if(scanner.hasNextDouble()) {
	        		 double fahrenheit = scanner.nextDouble();
	        		 double resultado =fahrenheitAcelsius(fahrenheit);
	        		 System.out.println("resultado "+ resultado +"°C");
	        		 }else {
	        			 System.out.println("ERROR: ingrese un numero valido ");
	         }    
	        }else {
	        	System.out.println("opcion invalida ");
	        	System.out.println(); //linea en blanco
	        }
 }


public static int contarVocales(String texto) {
	
	int contador = 0;
	
	texto = texto.toLowerCase();//para mayusculas tambien 
	
	for (int i = 0; i < texto.length(); i++ ) { //dice cuantos caracteres tiene la cadena 
		char letra = texto.charAt(i); //toma letra por letra 
	       
		if (letra == 'a' || letra == 'e' || letra == 'i' || 
	            letra == 'o' || letra == 'u') {
      contador++;
	}
}
	return contador;
}


public static void ContadorVocales() {
	
	
	System.out.println("ingrese la palabra o frase: ");
	String texto = scanner.nextLine();
	
	int cantidad = contarVocales(texto);
	
	System.out.println("la cantidad de vocales es: "+ cantidad);
	System.out.println(); //linea en blanco
	
		
	}


public static long calculoFactorial(int numero ) {
	long factorial = 1;
	for (int i = 1; i <= numero; i++) {
		factorial *= i;
		
	}
	return factorial ;
	
}

 public static void CalculoFactorial() {
	
	 
	 try {
		 System.out.println("ingrese un numero entero: ");
		 int numero = scanner.nextInt();
		 
		 if (numero < 0) {
			 System.out.println("el numero no puede ser negativo ");
		 }else {
			 long resultado = calculoFactorial(numero);
			System.out.println("el factorial  de "+ numero + " es  "+ resultado);
			System.out.println(); //linea en blanco
			
	}
	 } catch(Exception e ) {
		 System.out.println("error debe ingresar un numero valido ");
		 
	 }
 }
 

    public static void jugoAdivinanza() {
    	
    	
    	int numerosecreto = (int)(Math.random()*100)+1; //genera un numero etre 0.0 y 0.1 el *100 lo covierte en 0 a 99 + 1 lo convierte en 1 y 100 
    	int intento = 0;
    	
    	System.out.println("*******JUEGO DE ADIVINANZA*******");
    	System.out.println("adivina el numero entre 1 a 100 :)");
    	
    	do {
    		try {
    			System.out.println("ingresa tu numero: ");
    			intento = scanner.nextInt();
    			
    			if (intento <numerosecreto ) {
    				System.out.println("el numero es mayor ");
    			}else if(intento > numerosecreto) {
    				System.out.println("el numero es menor");
    			}else {
    				System.out.println("FELICIDADES !!! adivinaste el numero ");
    				System.out.println(); //linea en blanco
    			}
    		}catch(Exception e) {
    			System.out.println("ERROR debes ingresar un numero valido ");
    			scanner.next(); //limpia el error 
    		}
    	}while (intento != numerosecreto);
    	
    }
 
    public static class Numeros {
        int a;
        int b;

        Numeros(int a, int b) {
            this.a = a;
            this.b = b;
        }
    }

    // Método que intercambia los valores
    public static void intercambio(Numeros nums) {
        int temp = nums.a;
        nums.a = nums.b;
        nums.b = temp;
    }

    public static void PasoReferencia() {

        Numeros numeros = new Numeros(5, 10);

        System.out.println("Antes del intercambio:");
        System.out.println("a = " + numeros.a);
        System.out.println("b = " + numeros.b);

     
        intercambio(numeros);

        System.out.println("Despues del intercambio:");
        System.out.println("a = " + numeros.a);
        System.out.println("b = " + numeros.b);
        System.out.println(); //linea en blanco
    }
	  public static void generartabla(int numero) {
		  System.out.println("tabla del " + numero + ":");
		  
		  for (int i = 1; i <= 10; i++) {
			  System.out.println(numero + " x " + i + " = " + (numero * i));
			  System.out.println(); //linea en blanco
		  }
		  
	  }
	  public static void TablaDeMultiplicar() {
		   
		
		 
		 try {
			 System.out.println("ingrese un numero a multiplicar : ");
			 int numero = scanner.nextInt();
			 
			 generartabla(numero); 
		 }catch (Exception e ) {
			 System.out.println("ERROR debe ingresar un numero valido ");
		 }
	  }
}
	  
	  
	 
	  