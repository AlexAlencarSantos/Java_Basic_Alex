package dobackaofront;



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Bem vindo ao meu programa! ");

        Scanner sc = new Scanner(System.in);

        System.out.println("Por favor, digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Por favor, digite sua idade: ");
        int idade = sc.nextInt();

        System.out.println("Seu nome é " + nome + "e sua idade é " + idade);

        if (idade >= 18) {
            System.out.println("Você é maior de idade");
        } else {
            System.out.println("Você é menor de idade");
        }


        sc.close();

        }
    }
