
import java.util.Scanner;

public class telaCliente {
    public telaCliente() {
    }

    public static void exibircliente() {
        float saldo = 0.0F;
        double deposito = (double)0.0F;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Seleciona o operação desejada");
        System.out.println("( 1 )  Consultar Saldo");
        System.out.println("( 2 )  Receber Valor");
        System.out.println("( 3 )  Transferir Valor");
        System.out.println("( 0 )  Sair");
        if (teclado.hasNextInt()) {
            int opcao = teclado.nextInt();
            if (opcao == 1) {
                System.out.println("Aguarde....");
                System.out.println("Seu Saldo atua é" + saldo);
                if (saldo <= 0.0F) {
                    System.out.println("Deposite algum valor?");
                    deposito = teclado.nextDouble();
                }

                if (deposito >= (double)1.0F) {
                    saldo = (float)((double)saldo + deposito);
                    System.out.println("Deposito realizado");
                } else {
                    System.out.println("valor invalido");
                }
            }

            System.out.println("Saldo atual: R$: " + saldo);
        }

    }
}
