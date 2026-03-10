import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o seu nome: ");
        String nome = input.nextLine();
        System.out.println("Digite seu saldo");
        double saldo = input.nextDouble();
        System.out.println(String.format("Bem vindo %s! Seu saldo atual é %.2f. O que deseja fazer?", nome, saldo));
        Menu menu = new Menu();
        int escolha;
        ExecucoesMenu acoes = new ExecucoesMenu();
        do{
            escolha = menu.mostrarMenu();
            switch (escolha){
                case 1:
                    System.out.println(String.format("O seu saldo atual é de %.2f reais.", saldo));
                    break;
                case 2:
                    saldo = acoes.adicionarSaldo(saldo);
                    break;
                case 3:
                    saldo = acoes.transferirSaldo(saldo);
                    break;
                case 4:
                    System.out.println(String.format("Operações encerradas. Até mais %s!",nome));
                    break;
                default:
                    System.out.println("Escolha uma opção válida.");
                    break;
            }
        }while(escolha != 4);
    }
}