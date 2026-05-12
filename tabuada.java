import java.util.Scanner;

public class tabuada {
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        int numero;

        System.out.println("Digite o número");
        numero = entrada.nextInt();

        for (int i =1; i <=10; i++) {
            System.out.println(numero+ "x" + i +" = " + (numero * i));
    } entrada.close();
    }
}