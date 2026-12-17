import java.util.Locale;
import java.util.Scanner;
public class ConversorUnidades {

// ------------------- CONSTANTES -------------------

static final int METROS_POR_KM = 1000;
static final int CM_POR_METRO = 100; 
static final int GRAMOS_POR_KG = 1000; 
static final int TAMANO_HISTORIAL = 5; 

// ------------------- VARIABLES DE CLASE -------------------

static String[] historial = new String[TAMANO_HISTORIAL];
static int totalConversiones = 0;
static Scanner teclado = new Scanner(System.in);

// ------------------- MÉTODO PRINCIPAL -------------------

public static void main(String[] args) {
teclado.useLocale(Locale.US);
int opcion; 
double valor; 
double resultado; 
boolean salir = false; 
System.out.println("=== CONVERSOR DE UNIDADES ===");
while (!salir) {
mostrarMenu();
opcion = leerEntero("Elige una opción: ");
switch (opcion) {
case 1:
valor = leerDecimal("Introduce los kilómetros: ", false);
resultado = kmAMetros(valor);
mostrarYGuardar(valor + " km = " + resultado + " m");
break;
case 2:
valor = leerDecimal("Introduce los metros: ", false);
resultado = metrosAKm(valor);
mostrarYGuardar(valor + " m = " + resultado + " km");
break;
case 3:
valor = leerDecimal("Introduce los metros: ", false);
resultado = metrosACm(valor);
mostrarYGuardar(valor + " m = " + resultado + " cm");
break;
case 4:
valor = leerDecimal("Introduce los centímetros: ", false);
resultado = cmAMetros(valor);
mostrarYGuardar(valor + " cm = " + resultado + " m");
break;
case 5:
valor = leerDecimal("Introduce los grados Celsius: ", true);
resultado = celsiusAFahrenheit(valor);
mostrarYGuardar(valor + " oC = " + resultado + " oF");
break;
case 6:
valor = leerDecimal("Introduce los grados Fahrenheit: ",
true);
resultado = fahrenheitACelsius(valor);
mostrarYGuardar(valor + " oF = " + resultado + " oC");
break;
case 7:
valor = leerDecimal("Introduce los kilogramos: ", false);
resultado = kgAGramos(valor);
mostrarYGuardar(valor + " kg = " + resultado + " g");
break;
case 8:
valor = leerDecimal("Introduce los gramos: ", false);
resultado = gramosAKg(valor);
mostrarYGuardar(valor + " g = " + resultado + " kg");
break;
case 9:
mostrarHistorial();
break;
case 0:
salir = true;

System.out.println("Fin del programa. ¡Hasta pronto!");
break;
default:
System.out.println("Opción no válida. Elige un número del menú.");
}
}
}

// ------------------- MÉTODOS DEL MENÚ -------------------

public static void mostrarMenu() {
System.out.println();
System.out.println("--- MENÚ ---");
System.out.println("1. Kilómetros a metros");
System.out.println("2. Metros a kilómetros");
System.out.println("3. Metros a centímetros");
System.out.println("4. Centímetros a metros");
System.out.println("5. Celsius a Fahrenheit");
System.out.println("6. Fahrenheit a Celsius");
System.out.println("7. Kilogramos a gramos");
System.out.println("8. Gramos a kilogramos");
System.out.println("9. Ver historial");
System.out.println("0. Salir");
}

// ------------------- MÉTODOS DE ENTRADA Y VALIDACIÓN -------------------

public static int leerEntero(String mensaje) {
System.out.print(mensaje);
while (!teclado.hasNextInt()) {
teclado.next(); 
System.out.print("Error: introduce un número entero. " + mensaje);
}
return teclado.nextInt();
}

public static double leerDecimal(String mensaje, boolean permitirNegativos) {
double numero;
boolean valido = false;
do {
System.out.print(mensaje);
if (!teclado.hasNextDouble()) {
teclado.next(); 
System.out.println("Error: introduce un número (usa punto para decimales).");
} else {
numero = teclado.nextDouble();
if (numero < 0 && !permitirNegativos) {
System.out.println("Error: el valor no puede ser negativo.");
} else {
return numero;
}
}
} while (!valido);
return 0; 
}

// ------------------- MÉTODOS DE CONVERSIÓN -------------------

public static double kmAMetros(double km) {
return km * METROS_POR_KM;
}

public static double metrosAKm(double metros) {
return metros / METROS_POR_KM;
}

public static double metrosACm(double metros) {
return metros * CM_POR_METRO;
}

public static double cmAMetros(double cm) {
return cm / CM_POR_METRO;
}


public static double celsiusAFahrenheit(double celsius) {
return celsius * 9 / 5 + 32;
}

public static double fahrenheitACelsius(double fahrenheit) {
return (fahrenheit - 32) * 5 / 9;
}

public static double kgAGramos(double kg) {
return kg * GRAMOS_POR_KG;
}

public static double gramosAKg(double gramos) {
return gramos / GRAMOS_POR_KG;
}

// ------------------- MÉTODOS DEL HISTORIAL -------------------

public static void mostrarYGuardar(String texto) {
System.out.println("Resultado: " + texto);
guardarEnHistorial(texto);
}

public static void guardarEnHistorial(String texto) {
if (totalConversiones < TAMANO_HISTORIAL) {
// Todavía hay hueco: se añade al final
historial[totalConversiones] = texto;
totalConversiones++;
} else {

for (int i = 0; i < TAMANO_HISTORIAL - 1; i++) {
historial[i] = historial[i + 1];
}
historial[TAMANO_HISTORIAL - 1] = texto;
}
}

public static void mostrarHistorial() {
if (totalConversiones == 0) {
System.out.println("Todavía no has hecho ninguna conversión.");
} else {
System.out.println("--- ÚLTIMAS CONVERSIONES ---");
for (int i = 0; i < totalConversiones; i++) {
System.out.println((i + 1) + ". " + historial[i]);
}
}
}
}
