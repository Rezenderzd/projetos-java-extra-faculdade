import br.com.alura.audiocast.classificacao.MinhasPreferidas;
import br.com.alura.audiocast.classificacao.Musica;
import br.com.alura.audiocast.classificacao.PodCast;

public class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica();
        musica1.setTitulo("Te vivo");
        musica1.setCantor("Luan Santana");
        musica1.setTipoMusica("Sertanejo");
        musica1.curtir();
        musica1.reproduzir();
        musica1.reproduzir();
        musica1.darNota(9.5);
        musica1.darNota(8);
        System.out.println(musica1.mostrarDados());
        MinhasPreferidas minhaLista = new MinhasPreferidas();
        minhaLista.minhasFavoritas(musica1);

        PodCast podCast1 = new PodCast();
        podCast1.setTitulo("Tecnologia no cotidiano");
        podCast1.setAutor("Guilherme");
        podCast1.setTema("Tecnologia");
        podCast1.reproduzir();
        podCast1.reproduzir();
        podCast1.curtir();
        podCast1.darNota(7.0);
        System.out.println("#####################################");
        System.out.println(podCast1.mostrarDados());
        minhaLista.minhasFavoritas(podCast1);
    }
}
