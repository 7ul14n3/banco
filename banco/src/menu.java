
import java.util.Scanner;

public class menu {
    public menu() {
    }

    void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao = -1;
        String boasvindas = "        AGENCIA BANCARIA    JC\n";
        System.out.println("------------------------------------");
        System.out.println(boasvindas);
        System.out.println("( 1 ) NOVO CLIENTE ");
        System.out.println("( 2 ) CLIENTE ");
        System.out.println("( 0 ) Sair  ");
        System.out.println("\nInforme a opcão desejada:");
        System.out.println("-------------------------------------");
        if (teclado.hasNextInt()) {
            opcao = teclado.nextInt();
            if (opcao == 1) {
                System.out.println("Você esta sendo direcionado....");
                System.out.println("Aguarde....");
                telaCadastro.exibircadastro();
            } else if (opcao == 2) {
                System.out.println("Você esta sendo direcionado....");
                System.out.println("Aguarde....");
                telaCliente.exibircliente();
            } else if (opcao == 0) {
                System.out.println("Saindo");
                System.exit(0);
            }
        }

    }
}
