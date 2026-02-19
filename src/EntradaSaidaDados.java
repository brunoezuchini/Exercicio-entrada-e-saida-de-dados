import java.util.Scanner;
public class EntradaSaidaDados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá, seja bem vindo, digite seu nome: ");
        String name = scanner.nextLine();

        System.out.println("Que bom ter você aqui " + name + ", vamos treinar mais sobre java.\nPara me ajudar preencha os dados abaixo!");

        System.out.println("Digite seu CPF: ");
        String cpf = scanner.nextLine();

        System.out.println("Digite sua idade: ");
        int age = scanner.nextInt();

        System.out.println("digite seu peso: ");
        double weight = scanner.nextDouble();

        System.out.println("Digite sua altura: ");
        double height = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Para finalizar, escreva qual o seu estado civil?: ");
        String matrialStatus = scanner.nextLine();

        System.out.println("Muito bem, vamos conferir suas informações.");
        System.out.println("Seu nome é: " + name + "\nSeus CPF é: " + cpf + "\nSua idade é: " + age + "\nSeu peso é: " + weight + "\nSua altura é: " + height + "\nE seus estado civil é: " + matrialStatus);
        System.out.println("Muito obrigado por participar, e nos vemos em breve!");

        scanner.close();

    }
}