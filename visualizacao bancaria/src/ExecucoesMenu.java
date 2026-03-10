import java.util.Scanner;

public class ExecucoesMenu {
    public static double adicionarSaldo(double saldoAtual){
        Scanner inputSaldo = new Scanner(System.in);
        System.out.println("Digite quanto de saldo será adicionado:");
        double saldoAdicionado = inputSaldo.nextInt();
        double novoSaldo = saldoAtual + saldoAdicionado;
        System.out.println(String.format("O seu novo saldo é de %.2f reais.", novoSaldo));
        return novoSaldo;
    }

    public static double transferirSaldo(double saldoAtual){
        Scanner inputSaldo = new Scanner(System.in);
        System.out.println("Digite quanto de saldo será tranferido:");
        double saldoTransferido = inputSaldo.nextInt();
        if(saldoAtual<saldoTransferido){
            System.out.println("O saldo que deseja transferir é maior do que o saldo bancário atual.");
            return saldoAtual;
        }
        double novoSaldo = saldoAtual - saldoTransferido;
        System.out.println(String.format("O seu novo saldo é de %.2f reais.", novoSaldo));
        return novoSaldo;
    }
}
