package br.com.alura.listatelefonica;

public class Contato {
    private String nome;
    private String numero;

    public Contato (String nome, String numero){
        this.setNome(nome);
        this.setNumero(numero);
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    private void setNumero(String numero) {
        this.numero = numero;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }
}
