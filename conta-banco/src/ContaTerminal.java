import java.util.Scanner;
import java.util.Locale;

public class ContaTerminal {

    public static void main(String[] args) throws Exception {
        // sc recebe uma nova instancia do Scanner, que é usado para ler a entrada do usuário. 
        // O método useLocale(Locale.US) é chamado para definir o local como Estados Unidos, 
        // o que afeta a formatação de números e datas.
        int numeroConta;
        String nomeTitular;
        double saldo;
        String agencia;
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        // TODO Usuario digita o numero da conta.
        System.out.println("Por favor, digite o número da conta !");
        numeroConta = sc.nextInt();
        sc.nextLine(); // Remover o \n do buffer do Scanner após a leitura do número da conta.

        // TODO Usuario digita o nome do titular da conta.
        System.out.println("Por favor, digite o nome do titular da conta !");
        nomeTitular = sc.nextLine();

        // TODO Usuario digita o saldo inicial da conta.
        System.out.println("Por favor, digite o saldo inicial da conta !");
        saldo = sc.nextDouble();
        sc.nextLine(); // Remover o \n do buffer do Scanner após a leitura do saldo.

        // TODO Usuario digita a agencia da conta.
        System.out.println("Por favor, digite o número da agência !");
        agencia = sc.nextLine();

        // TODO Imprimir na tela para o usuario
        String mensagem = "Olá "
                .concat(nomeTitular)
                .concat(", obrigado por criar uma conta em nosso banco,")
                .concat(" sua agência é ")
                .concat(agencia)
                .concat(", conta ")
                .concat(String.valueOf(numeroConta))
                .concat(" e seu saldo ")
                .concat(String.valueOf(saldo))
                .concat(" já está disponível para saque");

        System.out.println(mensagem);

        sc.close(); // Fechar o Scanner para liberar recursos.
    }
}