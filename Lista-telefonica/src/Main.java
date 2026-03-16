import br.com.alura.listatelefonica.Contato;
import br.com.alura.listatelefonica.ListaContatos;

import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner leitor = new Scanner(System.in);
        ListaContatos lista = new ListaContatos();
        int escolha;
        do{
            System.out.println("""
                    O que deseja fazer?
                    1 - Adicionar contato
                    2 - Ver lista de contatos
                    0 - Sair do programa
                    """);
            escolha = leitor.nextInt();
            switch (escolha){
                case 1:
                    System.out.println("Digite o nome da pessoa");
                    String nome = leitor.next();
                    System.out.println("Agora, digite o número da pessoa apenas com números, sem caracteres especiais");
                    String numero = leitor.next();
                    Contato contato = new Contato(nome, numero);
                    lista.adicionar(contato);
                    break;
                case 2:
                    System.out.println("##############");
                    if(lista.getLista().size()==0){
                        System.out.println("Não há nenhum contato salvo.");
                        System.out.println("##############");
                        break;
                    }else{
                        lista.getLista().sort(Comparator.comparing(Contato::getNome));
                        System.out.println("Nome --- Numero");
                        for (Contato c: lista.getLista()){
                            System.out.println(String.format("%s --- %s", c.getNome(), c.getNumero()));
                        }
                        System.out.println("##############");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Escolha uma opção válida.");
            }

        }while(escolha!=0);
        System.out.println("Até a próxima!");
    }

}
