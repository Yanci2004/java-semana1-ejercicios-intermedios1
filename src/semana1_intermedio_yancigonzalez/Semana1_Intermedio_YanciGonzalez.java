package semana1_intermedio_yancigonzalez;

import java.util.*;

/**
 *
 * @author Yanci
 */
public class Semana1_Intermedio_YanciGonzalez {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Double> precios = new ArrayList<>();
        ArrayList<Integer> cantidades = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Calculadora Avanzada");
            System.out.println("2. Número Primo");
            System.out.println("3. Serie Fibonacci");
            System.out.println("4. Factorial");
            System.out.println("5. Estadísticas de Calificaciones");
            System.out.println("6. Juego Adivinar el Número");
            System.out.println("7. Sistema de Inventario");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: calculadora(sc); break;
                case 2: numeroPrimo(sc); break;
                case 3: fibonacci(sc); break;
                case 4: factorial(sc); break;
                case 5: estadisticasNotas(sc); break;
                case 6: juegoAdivinar(sc, random); break;
                case 7: inventario(sc, nombres, precios, cantidades); break;
                case 0: System.out.println("Saliendo del programa..."); break;
                default: System.out.println("Opción no válida");
            }

        } while (opcion != 0);
    }

    public static void calculadora(Scanner sc) {
        int op;
        do {
            System.out.println("\n--- CALCULADORA AVANZADA ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicación");
            System.out.println("4. División");
            System.out.println("5. Potencia");
            System.out.println("6. Raíz cuadrada");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            op = sc.nextInt();
            double a, b;

            switch (op) {
                case 1:
                    System.out.print("Dos números: ");
                    a = sc.nextDouble(); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a + b));
                    break;
                case 2:
                    System.out.print("Dos números: ");
                    a = sc.nextDouble(); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a - b));
                    break;
                case 3:
                    System.out.print("Dos números: ");
                    a = sc.nextDouble(); b = sc.nextDouble();
                    System.out.println("Resultado: " + (a * b));
                    break;
                case 4:
                    System.out.print("Dos números: ");
                    a = sc.nextDouble(); b = sc.nextDouble();
                    if (b != 0) System.out.println("Resultado: " + (a / b));
                    else System.out.println("Error: no se puede dividir entre 0");
                    break;
                case 5:
                    System.out.print("Base y exponente: ");
                    a = sc.nextDouble(); b = sc.nextDouble();
                    System.out.println("Resultado: " + Math.pow(a, b));
                    break;
                case 6:
                    System.out.print("Número: ");
                    a = sc.nextDouble();
                    System.out.println("Resultado: " + Math.sqrt(a));
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (op != 0);
    }

    public static void numeroPrimo(Scanner sc) {
        System.out.print("Ingresa un número: ");
        int n = sc.nextInt();
        boolean primo = n > 1;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                primo = false;
                break;
            }
        }
        System.out.println(primo ? n + " es primo" : n + " NO es primo");
    }

    public static void fibonacci(Scanner sc) {
        System.out.print("Cantidad de términos: ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        System.out.print("Serie: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
    }

    public static void factorial(Scanner sc) {
        System.out.print("Ingresa un número: ");
        int n = sc.nextInt();
        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println(n + "! = " + fact);
    }

    public static void estadisticasNotas(Scanner sc) {
        System.out.print("Número de estudiantes: ");
        int n = sc.nextInt();
        double suma = 0, max = Double.MIN_VALUE, min = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.print("Nota estudiante " + (i + 1) + ": ");
            double nota = sc.nextDouble();
            suma += nota;
            if (nota > max) max = nota;
            if (nota < min) min = nota;
        }

        System.out.println("Promedio: " + (suma / n));
        System.out.println("Nota más alta: " + max);
        System.out.println("Nota más baja: " + min);
    }

    public static void juegoAdivinar(Scanner sc, Random random) {
        int numeroSecreto = random.nextInt(100) + 1;
        int intentos = 0, num;
        System.out.println("Adivina el número entre 1 y 100");

        do {
            System.out.print("Número: ");
            num = sc.nextInt(); intentos++;
            if (num > numeroSecreto) System.out.println("Demasiado alto");
            else if (num < numeroSecreto) System.out.println("Demasiado bajo");
            else System.out.println("¡Felicidades! Lo lograste en " + intentos + " intentos.");
        } while (num != numeroSecreto);
    }

    public static void inventario(Scanner sc, ArrayList<String> nombres, ArrayList<Double> precios, ArrayList<Integer> cantidades) {
        int op;
        do {
            System.out.println("\n--- SISTEMA DE INVENTARIO ---");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Valor total del inventario");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    sc.nextLine(); // limpiar buffer
                    System.out.print("Nombre: "); String n = sc.nextLine();
                    System.out.print("Precio: "); double p = sc.nextDouble();
                    System.out.print("Cantidad: "); int c = sc.nextInt();
                    nombres.add(n); precios.add(p); cantidades.add(c);
                    System.out.println("Producto registrado.");
                    break;
                case 2:
                    if (nombres.isEmpty()) System.out.println("No hay productos");
                    else for (int i = 0; i < nombres.size(); i++)
                        System.out.println(nombres.get(i) + " - $" + precios.get(i) + " x " + cantidades.get(i));
                    break;
                case 3:
                    double total = 0;
                    for (int i = 0; i < nombres.size(); i++) total += precios.get(i) * cantidades.get(i);
                    System.out.println("Valor total del inventario: $" + total);
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (op != 0);
    }
}
