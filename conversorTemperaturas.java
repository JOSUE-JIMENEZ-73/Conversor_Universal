import java.util.Scanner;

public class conversorTemperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double resultado;
        int opcion;
        do {
            System.out.println("\n \nBIENVENIDO AL CONVERSOR DE TEMPERATURAS");
            System.out.println("\n \t Menú:");
            System.out.println("1. Celsius a Fahrenheit");
            System.out.println("2. Fahrenheit a Celsius");
            System.out.println("3. Celsius a Kelvin");
            System.out.println("4. Kelvin a Celsius");
            System.out.println("5. Fahrenheit a Kelvin");
            System.out.println("6. Kelvin a Fahrenheit");
            System.out.println("7. Salir");
            System.out.println("Por favor, teclea una opcion: ");
            opcion = sc.nextInt();

            switch(opcion) {
                case 1:
                    System.out.println("Teclea la temperatura en Celsius:");
                    double celcius = sc.nextDouble();
                    resultado = (celcius * 9/5) + 32;
                    System.out.println("La temperatura en Fahrenheit es: " + resultado + " °F");
                    break;
                case 2:
                    System.out.println("Teclea la temperatura en Fahrenheit:");
                    double fahrenheit = sc.nextDouble();
                    resultado = (fahrenheit - 32) * 5/9;
                    System.out.println("La temperatura en Celsius es: " + resultado + " °C");
                    break;
                case 3:
                    System.out.println("Teclea la temperatura en Celsius:");
                    celcius = sc.nextDouble();
                    resultado = celcius + 273.15;
                    System.out.println("La temperatura en Kelvin es: " + resultado + " K");
                    break;
                case 4:
                    System.out.println("Teclea la temperatura en Kelvin:");
                    double kelvin = sc.nextDouble();
                    resultado = kelvin - 273.15;
                    System.out.println("La temperatura en Celsius es: " + resultado + " °C");
                    break;
                case 5:
                    System.out.println("Teclea la temperatura en Fahrenheit:");
                    fahrenheit = sc.nextDouble();
                    resultado = (fahrenheit - 32) * 5/9 + 273.15;
                    System.out.println("La temperatura en Kelvin es: " + resultado + " K");
                    break;
                case 6:
                    System.out.println("Teclea la temperatura en Kelvin:");
                    kelvin = sc.nextDouble();
                    resultado = (kelvin - 273.15) * 5/9 + 32;
                    System.out.println("La temperatura en Fahrenheit es: " + resultado + " °F");
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("OPCION NO VALIDA");
                    break;
            }
        } while(opcion != 7);
        sc.close();
    }
}