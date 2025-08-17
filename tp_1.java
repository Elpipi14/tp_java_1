/**
 *
 * @author andypiuzzi
 */

import java.util.Scanner;

////Ejercicios 2,3
//public class tp_1 {
//    public static void main(String[] args){
//        System.out.println("Hola, Java!!!");
//        String nombre = "andres";
//        int edad = 34;
//        double altura = 1.70;
//        boolean estudiante = true;
//        
//        System.out.println(
//            "Ficha técnica:\n" +
//            "Nombre: " + nombre + "\n" +
//            "Edad: " + edad + " años\n" +
//            "Altura: " + altura + " m\n" +
//            "Estudiante: " + estudiante
//);
//        
//    }
//}

//// Ejercicio 4
//public class tp_1{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // Solicitar nombre y edad
//        System.out.print("Ingrese su nombre: ");
//        String nombre = sc.nextLine();
//
//        System.out.print("Ingrese su edad: ");
//        int edad = sc.nextInt();
//
//        // Mostrar datos
//        System.out.println("\nFicha del usuario:");
//        System.out.println("Nombre: " + nombre);
//        System.out.println("Edad: " + edad + " años");
//
//
//    }
//}
////ejercicio 5
//public class tp_1 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // Solicitar dos números
//        System.out.print("Ingrese el primer número entero: ");
//        int num1 = sc.nextInt();
//
//        System.out.print("Ingrese el segundo número entero: ");
//        int num2 = sc.nextInt();
//
//        // Operaciones
//        int suma = num1 + num2;
//        int resta = num1 - num2;
//        int multiplicacion = num1 * num2;
//
//        // División: la hacemos en double para obtener decimales
//        double division = (double) num1 / num2;
//
//        // Mostrar resultados
//        System.out.println("\nResultados:");
//        System.out.println("Suma: " + suma);
//        System.out.println("Resta: " + resta);
//        System.out.println("Multiplicación: " + multiplicacion);
//        System.out.println("División: " + division);
//
//    }
//}

//// Ejercicio 6
//public class tp_1 {
//    public static void main(String[] args) {
//        System.out.println("Nombre: Juan Pérez\nEdad: 30 años\nDirección: \"Calle Falsa 123\"");
//    }
//}

//// Ejercicio 7
//int x = 10;         // Una instrucción es una acción completa que Java ejecuta (por ejemplo, asignar un valor o imprimir en consola).
//x = x + 5;          // Una expresión es cualquier fragmento de código que se evalúa y produce un valor (por ejemplo x + 5 da un número).
//System.out.println(x); // Instrucción de impresión dentro tiene una expresión: "x" (se evalúa y produce un valor).

//// Ejercicio 8
//public class tp_1 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Ingrese el primer número (double): ");
//        double num1 = sc.nextDouble();
//
//        System.out.print("Ingrese el segundo número (double): ");
//        double num2 = sc.nextDouble();
//
//        double division = num1 / num2;
//
//        System.out.println("Resultado de la división: " + division);
//
//        sc.close();
//    }
//}

//// Ejercicio 9
//public class tp_1 {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Ingresa tu nombre: ");
//        String nombre = scanner.nextLine(); // CORREGIDO: usar nextLine(), se usó nextInt() para leer un texto. nextInt() solo sirve para números enteros.
//        System.out.println("Hola, " + nombre);
//        scanner.close();
//    }
//}


//// Ejercicio 10
//public class tp_1 {
//    public static void main(String[] args) {
//        int a = 5;
//        int b = 2;
//        int resultado = a / b;
//        System.out.println("Resultado: " + resultado);
//    }
//}

//Tabla de prueba de escritorio:
//
//Línea	a	b	resultado	Explicación
//1	5	-	-	Se asigna 5 a a
//2	5	2	-	Se asigna 2 a b
//3	5	2	2	5 / 2 con enteros → descarta decimales, queda 2
//4	5	2	2	Se imprime Resultado: 2