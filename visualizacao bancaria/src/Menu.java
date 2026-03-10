import java.util.Scanner;

public class Menu {
    public static int mostrarMenu(){
        Scanner input = new Scanner(System.in);
        String menu = """
                1- Ver saldo
                2- Adicionar saldo
                3- Transferir saldo
                4- Sair do programa
                Qual ação deseja realizar?
                """;
        System.out.println(menu);
        int escolha = input.nextInt();
        return escolha;
    }
}
