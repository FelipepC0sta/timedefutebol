import futebol.Jogador;
import futebol.Premiacao;
import futebol.TimeDeFutebol;

public class Main {

    public static void main(String[] args) {

        TimeDeFutebol gremio = new TimeDeFutebol("Gremio");

        gremio.adicionarJogador(new Jogador("Luis Suarez", 9, "Atacante"));
        gremio.adicionarJogador(new Jogador("Cristaldo", 10, "Meia"));
        gremio.adicionarJogador(new Jogador("Geromel", 3, "Zagueiro"));

        gremio.adicionarPremiacao(new Premiacao("Libertadores", 1983));
        gremio.adicionarPremiacao(new Premiacao("Libertadores", 1995));

        TimeDeFutebol inter = new TimeDeFutebol("Internacional");

        inter.adicionarJogador(new Jogador("Alan Patrick", 10, "Meia"));
        inter.adicionarJogador(new Jogador("Valencia", 9, "Atacante"));
        inter.adicionarJogador(new Jogador("Vitao", 4, "Zagueiro"));

        inter.adicionarPremiacao(new Premiacao("Libertadores", 2006));
        inter.adicionarPremiacao(new Premiacao("Mundial de Clubes", 2006));

        gremio.exibir();
        inter.exibir();
    }
}
