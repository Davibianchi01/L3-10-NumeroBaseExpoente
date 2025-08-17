import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int base, expoente;
        long resultado = 1;

        System.out.print("Digite a base: ");
        base = scanner.nextInt();

        System.out.print("Digite o expoente: ");
        expoente = scanner.nextInt();

        for (int i = 1; i <= expoente; i++) {
            resultado *= base;
        }

        System.out.println(base + " elevado a " + expoente + " = " + resultado);
    }
}
