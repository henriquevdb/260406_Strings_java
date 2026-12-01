import java.util.Scanner;

public class at4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = sc.nextLine();

        System.out.print("Digite a palavra a ser procurada: ");
        String palavra = sc.nextLine();

        int contador = 0;
        int indice = 0;

        while ((indice = texto.indexOf(palavra, indice)) != -1) {
            contador++;
            indice += palavra.length();
        }

        System.out.println("A palavra aparece " + contador + " vez(es) no texto.");

        sc.close();
    }
}
