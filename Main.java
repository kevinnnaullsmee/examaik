import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Crear Escudero ");
        System.out.print("Nombre: ");
        String nombreE = sc.nextLine();
        System.out.print("Nivel inicial: ");
        int nivelE = sc.nextInt();
        sc.nextLine();
        System.out.print("Funcion: ");
        String tarea = sc.nextLine();
        Escudero esc = new Escudero(nombreE, nivelE, tarea);

        System.out.println(" Crear Caballero ");
        System.out.print("Nombre: ");
        String nombreC = sc.nextLine();
        System.out.print("Nivel inicial: ");
        int nivelC = sc.nextInt();
        sc.nextLine();
        System.out.print("Arma: ");
        String arma = sc.nextLine();
        Caballero cab = new Caballero(nombreC, nivelC, arma);

        System.out.println(" Crear Jinete ");
        System.out.print("Nombre: ");
        String nombreJ = sc.nextLine();
        System.out.print("Nivel inicial: ");
        int nivelJ = sc.nextInt();
        sc.nextLine();
        System.out.print("Caballo: ");
        String caballo = sc.nextLine();
        Jinete jin = new Jinete(nombreJ, nivelJ, caballo);

        System.out.println(" Personajes creados ");
        esc.mostrarInfo();
        cab.mostrarInfo();
        jin.mostrarInfo();

        System.out.println(" Acciones Especiales ");
        esc.acciondiferente();
        cab.acciondiferente();
        jin.acciondiferente();

        sc.close();
    }
}
