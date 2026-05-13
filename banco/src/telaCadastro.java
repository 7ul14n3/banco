
import java.util.Scanner;

public class telaCadastro {
    public telaCadastro() {
    }

    public static void exibircadastro() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Olá, Tudo bem?");
        System.out.println("Como podemos te chamar?");
        String apelido = teclado.nextLine();
        System.out.println(apelido + ", informe seu nome completo:");
        String cliente = teclado.nextLine();
        System.out.println("Perfeito, " + apelido);
        System.out.println("Qual é o seu CPF," + apelido);
        String cpf = teclado.nextLine();
        System.out.println("Qual tipo de conta voce gostaria de aderir");
        System.out.println(" - Poupança ");
        System.out.println(" - Investimento ");
        System.out.println(" - Corrente ");
        String tipoConta = teclado.nextLine();
        System.out.println(apelido + ",Voce tem um valor para depositar?");
        System.out.println("Sim ou Não");
        String resposta = teclado.nextLine();
        if (resposta.equalsIgnoreCase("Sim")) {
            System.out.println("Qual valor?");
            float valor = teclado.nextFloat();
            System.out.println("Valor iniciado: R$ " + valor);
            System.out.println("Maravilha, cadastro realizado");
            System.out.println("Consulte seu saldo no Menu Inicial");
        } else {
            System.out.println("Maravilha, cadastro realizado");
            System.out.println("Conta aberta com R$:00,00");
            System.out.println("Consulte seu saldo no Menu Inicial");
        }

    }
}
