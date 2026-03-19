import br.com.alura.viacep.rua.ListaRuas;
import br.com.alura.viacep.rua.Rua;
import br.com.alura.viacep.rua.RuaViacep;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner leitor = new Scanner(System.in);
        FileWriter escrever = new FileWriter("ruas.json");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        ListaRuas lista = new ListaRuas();

        System.out.println("Digite o CEP apenas com números ou sair se quiser parar");
        String cepDigitado = leitor.next();
        do {
            try {
                HttpClient client = HttpClient.newHttpClient();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(String.format("http://viacep.com.br/ws/%s/json/", cepDigitado)))
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                //System.out.println(response.body());
                RuaViacep ruaViaCep = gson.fromJson(response.body(), RuaViacep.class);
                Rua rua = new Rua(ruaViaCep);
                //System.out.println((rua.getBairro()));

                lista.adicionaRua(rua);
                System.out.println("Digite o CEP apenas com números ou sair se quiser parar");
                cepDigitado = leitor.next();
            }catch (Exception e) {
                System.out.println(String.format("Ocorreu um erro: %s", e.getMessage()));
            }
        }while (!cepDigitado.equalsIgnoreCase("sair"));
        escrever.write(gson.toJson(lista.getListaRuas()));
        escrever.close();

        try{
            File arquivo = new File("ruas.json");
            Scanner lerArquivo = new Scanner(arquivo);

            while (lerArquivo.hasNextLine()){
                String linha = lerArquivo.nextLine();
                System.out.println(linha);
            }
            lerArquivo.close();
        }catch(Exception e){
            System.out.println("Aconteceu um erro ao ler um arquivo:"+ e.getMessage());
        }
    }
}
