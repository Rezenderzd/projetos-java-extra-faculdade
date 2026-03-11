package br.com.alura.audiocast.classificacao;

public class Musica extends Audio{
    private String cantor;
    private String tipoMusica;

    public Musica(String titulo, String cantor, String tipoMusica){
        super(titulo);
        this.setCantor(cantor);
        this.setTipoMusica(tipoMusica);
    }

    public String getTipoMusica() {
        return tipoMusica;
    }

    private void setTipoMusica(String tipoMusica) {
        this.tipoMusica = tipoMusica;
    }

    public String getCantor() {
        return cantor;
    }

    private void setCantor(String cantor) {
        this.cantor = cantor;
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
                Nome da música: %s
                Cantor(a) do música: %s
                Tipo da música: %s
                Quantidade de curtidas: %d
                Quantidade de reproducoes: %d
                Nota: %.2f
                """,getTitulo(), getCantor(), getTipoMusica(), getQuantidadeCurtidas(), getQuantidadeReproducoes(), getNota());
        return dados;
    }
}
