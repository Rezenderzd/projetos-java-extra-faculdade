package br.com.alura.audiocast.classificacao;

public class Podcast extends Audio{
    private String autor;
    private String tema;

    public Podcast(String titulo, String tema, String autor){
        super(titulo);
        this.setTema(tema);
        this.setAutor(autor);
    }

    public String getAutor() {
        return autor;
    }

    private void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTema() {
        return tema;
    }

    private void setTema(String tema) {
        this.tema = tema;
    }

//    @Override
//    public void reproduzir() {
//        int reproducoes = getQuantidadeReproducoes();
//        setQuantidadeReproducoes(reproducoes+1);
//    }
//
//    @Override
//    public void curtir() {
//        int curtidas = getQuantidadeCurtidas();
//        setQuantidadeCurtidas(curtidas+1);
//    }


    public String mostrarDados(){
        String dados = String.format("""
                Autor do Podcast: %s
                Tema do Podcast: %s
                Quantidade de curtidas: %d
                Quantidade de reproducoes: %d
                Nota: %.2f
                """, getAutor(), getTema(), getQuantidadeCurtidas(), getQuantidadeReproducoes(), getNota());
        return dados;
    }
}
