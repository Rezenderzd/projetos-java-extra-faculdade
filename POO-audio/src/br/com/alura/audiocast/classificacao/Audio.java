package br.com.alura.audiocast.classificacao;
import br.com.alura.audiocast.metodos.Metodos;

public class Audio implements Metodos{
    private String titulo;
    private int quantidadeCurtidas;
    private int quantidadeReproducoes;
    private double nota;
    private double somaNota;
    private int totalNotas;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getQuantidadeCurtidas() {
        return quantidadeCurtidas;
    }


    public int getQuantidadeReproducoes() {
        return quantidadeReproducoes;
    }


    public double getNota() {
        return nota;
    }

    public void curtir(){
        this.quantidadeCurtidas++;
    }

    public void reproduzir(){
        this.quantidadeReproducoes++;
    }

    public void darNota(double notaUsuario){
        totalNotas++;
        if(quantidadeReproducoes<totalNotas){
            System.out.println("Não é possível dar a nota sem reproduzir a música");
            totalNotas--;
            return;
        }
        this.somaNota+=notaUsuario;
        nota = somaNota/totalNotas;
    }
}
