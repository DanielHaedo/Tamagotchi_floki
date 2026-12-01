import java.util.Locale;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre;
        String aspecto = "🛶";
        boolean continuar = false;

        System.out.println("\n¿Qué nombre le gustaría añadir a tu mascota?");
        nombre = sc.nextLine();

        while (!continuar) {

            System.out.println("\nElige el aspecto: ");
            System.out.println("1. Montaña ⛰️");
            System.out.println("2. Caballo 🐎 ");
            System.out.println("3. Dragón 🐉");
            System.out.println("4. Rana 🐸");

            int opcion = Integer.parseInt(sc.nextLine());
            switch (opcion) {
                case 1 -> aspecto = "⛰️";
                case 2 -> aspecto = "🐎";
                case 3 -> aspecto = "🐉";
                case 4 -> aspecto = "🐸";
                default -> aspecto = "🛶";
            }
            System.out.println("\n" + aspecto + " " + nombre);
            System.out.println ("Seguir (F) modificar (V)?) ");
            String resp = sc.nextLine();
            continuar = resp.equalsIgnoreCase("f");

        }
    }
}