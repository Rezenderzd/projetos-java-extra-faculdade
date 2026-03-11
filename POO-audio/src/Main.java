import br.com.alura.audiocast.classificacao.Musica;
import br.com.alura.audiocast.classificacao.Podcast;
import br.com.alura.audiocast.classificacao.Usuario;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Te vivo", "Luan Santana", "Sertanejo");
        musica1.curtir();
        musica1.reproduzir();
        musica1.reproduzir();
        musica1.darNota(9.5);
        musica1.darNota(8);
        System.out.println(musica1.mostrarDados());
        Usuario usuario1 = new Usuario();
        usuario1.minhasFavoritas(musica1);

        Podcast podCast1 = new Podcast("Tecnologia no cotidiano", "Tecnologia", "Guilherme");
        podCast1.reproduzir();
        podCast1.reproduzir();
        podCast1.curtir();
        podCast1.darNota(7.0);
        System.out.println("#####################################");
        System.out.println(podCast1.mostrarDados());
        usuario1.minhasFavoritas(podCast1);
    }
}
