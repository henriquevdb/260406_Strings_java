import java.text.DecimalFormat;
import java.util.Scanner;

public class at1{
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        DecimalFormat df = new DecimalFormat("0.0");

	        System.out.print("Digite o nome do aluno: ");
	        String nome = sc.nextLine();

	        System.out.print("Digite a primeira nota: ");
	        double nota1 = sc.nextDouble();

	        System.out.print("Digite a segunda nota: ");
	        double nota2 = sc.nextDouble();

	        double media = (nota1 + nota2) / 2;

	        String situacao;
	        if (media >= 7) {
	            situacao = "aprovado";
	        } else {
	            situacao = "reprovado";
	        }


	        System.out.println(nome + ", sua média é " + df.format(media) + " e você está " + situacao + "!");

	        sc.close();
	    }
	}

