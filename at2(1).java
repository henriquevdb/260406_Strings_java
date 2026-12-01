import java.util.Scanner;

public class at2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a primeira palavra: ");
        String str1 = sc.nextLine();

        System.out.print("Digite a segunda palavra: ");
        String str2 = sc.nextLine();

        if (str1.compareTo(str2) < 0) {
            System.out.println("Ordem alfabética:");
            System.out.println(str1);
            System.out.println(str2);
        } else {
            System.out.println("Ordem alfabética:");
            System.out.println(str2);
            System.out.println(str1);
        }

        sc.close();
    }
}