import br.com.alura.compras.Cartao.Cartao;
import br.com.alura.compras.Cartao.Compra;

import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println ("Digite qual o limite do cartão: ");
        double limit = leitor.nextDouble();

        Cartao cartao = new Cartao(limit);
        int escolha;

        do{
            System.out.println("Digite o que deseja comprar: ");
            String nomeProduto = leitor.next();
            System.out.println("Agora, digite o valor desse produto: ");
            double valorProduto = leitor.nextDouble();

            Compra produto = new Compra(valorProduto, nomeProduto);
            boolean compraRealizada = cartao.lancaCompra(produto);

            if(compraRealizada){
                System.out.println("Compra realizada com sucesso!");
                System.out.println("Deseja continuar? (1 para sim e 0 para não)");
                escolha = leitor.nextInt();
            }
            else{
                System.out.println("Saldo insuficiente!");
                escolha=0;
            }
        }while(escolha != 0);

        System.out.println("###################");
        System.out.println("Compra realizadas:");
        cartao.getCompras().sort(Comparator.comparing(Compra::getValor));
        for (Compra compra: cartao.getCompras()){
            System.out.println(String.format("%s - %.2f reais", compra.getNome(), compra.getValor()));
        }
        System.out.println("###################");
        System.out.println(String.format("Saldo restante: %.2f reais", cartao.getSaldo()));
    }
}
