package laboratorio.java;

import java.util.Random;
import java.util.Scanner;

 class Laboratorio1 {
	  static void pausar(Scanner scanner) {
		    System.out.println("\nPresione ENTER para volver al menú...");
		    scanner.nextLine();
		}
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Calculadora");
            System.out.println("2. Validar contraseña");
            System.out.println("3. Número primo");
            System.out.println("4. Suma de pares");
            System.out.println("5. Conversión temperatura");
            System.out.println("6. Contador de vocales");
            System.out.println("7. Factorial");
            System.out.println("8. Juego de adivinanza");
            System.out.println("9. Intercambiar valores");
            System.out.println("10. Tabla de multiplicar");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        calculadora(scanner);
                        pausar(scanner);
                        break;
                    case 2:
                        validacioncontraseña(scanner);
                        pausar(scanner);
                        break;
                    case 3:
                      numeroprimo(scanner);
                      pausar(scanner);
                        break;
                    case 4:
                      sumadepares(scanner);
                      pausar(scanner);
                        break;
                    case 5:
                      conversionTEMP(scanner);
                      pausar(scanner);
                        break;
                    case 6:
                    	contadorvocales(scanner);
                    	 pausar(scanner);
                        break;
                    case 7:
                    	calculofactorial(scanner); 
                    	 pausar(scanner);
                        break;
                    case 8:
                    	adivinanza(scanner);
                    	 pausar(scanner);
                        break;
                    case 9:
                    	intercambiovalores(scanner);
                    	 pausar(scanner);
                        break;
                    case 10:
                    	tablamultiplicar(scanner);
                    	 pausar(scanner);
                        break;
                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ================== MÉTODO CALCULADORA ==================
    private static void calculadora(Scanner scanner) {

        int opcion1 = -1;

        do {

            double a = 0;
            double b = 0;

            // Validar primer número
            while (true) {
                try {
                    System.out.print("Ingrese el primer número: ");
                    a = Double.parseDouble(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un número válido.");
                }
            }

            // Validar segundo número
            while (true) {
                try {
                    System.out.print("Ingrese el segundo número: ");
                    b = Double.parseDouble(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un número válido.");
                }
            }

            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("0. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                opcion1 = Integer.parseInt(scanner.nextLine());

                switch (opcion1) {
                    case 1:
                        System.out.println("Resultado: " + sumar(a, b));
                        break;
                    case 2:
                        System.out.println("Resultado: " + restar(a, b));
                        break;
                    case 3:
                        System.out.println("Resultado: " + multiplicar(a, b));
                        break;
                    case 4:
                        if (b == 0) {
                            System.out.println("Error: No se puede dividir entre cero.");
                        } else {
                            System.out.println("Resultado: " + dividir(a, b));
                        }
                        break;
                    case 0:
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
 
            } catch (NumberFormatException e) {
            
                System.out.println("Error: Debe ingresar un número entero.");
            }

        } while (opcion1 != 0);
    }

    // ================== MÉTODOS MATEMÁTICOS ==================
    private static double sumar(double a, double b) {
        return a + b;
    }

    private static double restar(double a, double b) {
        return a - b;
    }

    private static double multiplicar(double a, double b) {
        return a * b;
    }

    private static double dividir(double a, double b) {
        return a / b;
    }


//validación de contraseña 2#
      static void validacioncontraseña(Scanner scanner) {

            String password;

            do {
                System.out.print("Ingrese la contraseña: ");
                password = scanner.nextLine();

                if (!password.equals("1234")) {
                    System.out.println("Contraseña incorrecta. Intente nuevamente.");
                }

            } while (!password.equals("1234"));

            System.out.println("Acceso concedido ✅");
        }
    
//Número primo 3#

     static void numeroprimo(Scanner scanner) {

        System.out.print("Ingrese un número: ");
        int num = Integer.parseInt(scanner.nextLine());

        boolean esPrimo = true;

        if (num <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo)
            System.out.println("Es número primo ✅");
        else
            System.out.println("No es número primo ❌");
    }


//Suma de pares #4
    
    static void sumadepares(Scanner scanner) {

        System.out.print("Ingrese un número límite: ");
        int limite = Integer.parseInt(scanner.nextLine());

        int suma = 0;

        for (int i = 1; i <= limite; i++) {
            if (i % 2 == 0) {
                suma += i;
            }
        }

        System.out.println("La suma de números pares es: " + suma);
    }

    //Conversión de temperatura #5

        static void conversionTEMP(Scanner scanner) {

            System.out.print("Ingrese temperatura en Celsius: ");
            double c = Double.parseDouble(scanner.nextLine());

            double f = (c * 9 / 5) + 32;

            System.out.println("Temperatura en Fahrenheit: " + f);
        }
    
 //Contador de vocales #6
        
             static void contadorvocales(Scanner scanner) {

                System.out.print("Ingrese una palabra o frase: ");
                String texto = scanner.nextLine().toLowerCase();

                int contador = 0;

                for (int i = 0; i < texto.length(); i++) {
                    char c = texto.charAt(i);

                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                        contador++;
                    }
                }

                System.out.println("Cantidad de vocales: " + contador);
            }
        
//Cálculo de factorial #7

                 static void calculofactorial(Scanner scanner) {

                    System.out.print("Ingrese un número: ");
                    int num = Integer.parseInt(scanner.nextLine());

                    long factorial = 1;

                    for (int i = 1; i <= num; i++) {
                        factorial *= i;
                    }

                    System.out.println("Factorial: " + factorial);
                }

//Juego de adivinanza #8
                

                     static void adivinanza(Scanner scanner) {

                        Random random = new Random ();
                        int numeroSecreto = random.nextInt(100) + 1;
                        int intento;

                        do {
                            System.out.print("Adivine el número (1-100): ");
                            intento = Integer.parseInt(scanner.nextLine());

                            if (intento != numeroSecreto) {
                                System.out.println("Incorrecto, intente otra vez.");
                            }

                        } while (intento != numeroSecreto);

                        System.out.println("¡Correcto! 🎉");
                    }
                
   //Paso por referencia #9


                         static void intercambiovalores(Scanner scanner) {

                            System.out.print("Ingrese valor A: ");
                            int a = Integer.parseInt(scanner.nextLine());

                            System.out.print("Ingrese valor B: ");
                            int b = Integer.parseInt(scanner.nextLine());

                            int temp = a;
                            a = b;
                            b = temp;

                            System.out.println("Ahora A = " + a);
                            System.out.println("Ahora B = " + b);
                        }

//Tabla de multiplicar #10
                       

                            static void tablamultiplicar(Scanner scanner) {

                                System.out.print("Ingrese un número: ");
                                int num = Integer.parseInt(scanner.nextLine());

                                for (int i = 1; i <= 10; i++) {
                                    System.out.println(num + " x " + i + " = " + (num * i));
                                }
                            }
                        }

