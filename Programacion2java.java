import java.util.Scanner;

public class Programacion2java {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String N, A, S;
        int E;
        System.out.println("ingrese su nombre ");
        N = sc.nextLine();
        System.out.println("Introdusca su apellido ");
        A = sc.nextLine();
        System.out.println("Introdusca su edad: ");
        E = sc.nextInt();
        System.out.println("Sexo (F) o (M) ");
        S = sc.nextLine();
        if (E <= 17 && E >= 0) {
            System.out.println("Menor de edad ");
        } else if (E >= 18 && E <= 100) {
            System.out.println("Mayor de edad");
        } else {
            System.out.println("Introdusca un valor valido( 0-100)");
        }
        if (S == "M") {
            System.out.println("Sexo masculino" + N + A);
        } else if (S == "F") {
            System.out.println("Sexo femenino " + N + A);
        }

    }
}
