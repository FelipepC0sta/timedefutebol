package futebol;

import java.util.ArrayList;
import java.util.List;

public class TimeDeFutebol {

    private String nome;
    private List<Jogador> jogadores;
    private List<Premiacao> premiacoes;

    public TimeDeFutebol(String nome) {
        this.nome = nome;
        this.jogadores = new ArrayList<>();
        this.premiacoes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionarJogador(Jogador jogador) {
        jogadores.add(jogador);
    }

    public void adicionarPremiacao(Premiacao premiacao) {
        premiacoes.add(premiacao);
    }

    public void exibir() {
        System.out.println("Time:" + nome);
        System.out.println("Jogadores:");
        for (Jogador j : jogadores) {
            System.out.println(j);
        }
        System.out.println("Titulos:");
        for (Premiacao p : premiacoes) {
            System.out.println(p);
        }
        System.out.println();
    }
}
