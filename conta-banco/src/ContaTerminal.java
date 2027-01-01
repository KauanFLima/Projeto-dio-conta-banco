import java.util.Scanner;


public class ContaTerminal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número da conta: ");
        int numeroDaConta = scanner.nextInt();
        scanner.nextLine();
    
        System.out.print("Por favor, digite o número da agência! ");
        String agenciaBancaria = scanner.nextLine();

        System.out.print("Digite o seu nome: ");
        String nomeCliente = scanner.nextLine();

        System.out.print("Digite o seu sobrenome: ");
        String sobrenomeCliente = scanner.nextLine();

        System.out.print("Saldo disponível: ");
        double saldoBancario = scanner.nextDouble();

    
        System.out.println("Olá " + nomeCliente + " " + sobrenomeCliente  + ", obrigado por criar uma conta em nosso banco!");
        System.out.println("Seu número de conta: " + numeroDaConta + ".");
        System.out.println("Sua agência é: " + agenciaBancaria + ".");
        System.out.println("Você tem R$ " + saldoBancario + " disponível para saque.");

        scanner.close();
    }
}

