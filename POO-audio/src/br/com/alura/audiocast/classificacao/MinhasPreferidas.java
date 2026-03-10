package br.com.alura.audiocast.classificacao;

public class MinhasPreferidas {

    public void minhasFavoritas(Audio audio){
        if(audio.getNota()>8){
            System.out.println(String.format("%s está entre as preferidas!", audio.getTitulo()));
            return;
        }
        System.out.println(String.format("Os usuários costumam escutar %s depois.", audio.getTitulo()));
    }
}
