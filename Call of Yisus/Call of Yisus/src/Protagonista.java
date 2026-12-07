import java.util.ArrayList;
import java.util.List;

public class Protagonista {
    public int vida = 100;
    public int ataque = 20;
    public int nivel = 0;
    public Loot Arma = new Loot(0, "", "", 0, 0);
    public int vidaMax = 100;

    public Protagonista (int vida, int ataque, int nivel, Loot Arma, int vidaMax) {
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.nivel = nivel;
        this.Arma = Arma;
    }

    public void subirStats(int nivel, Protagonista Jesus, int curacion, int ganados){

           vidaMax += 10 * ganados;
           Jesus.ataque += 2 * ganados;
           Jesus.vida = Math.min(vida + 10 * ganados, vidaMax);
    }

    List<Bendiciones> bendicionesObtenidas = new ArrayList<Bendiciones>();
}
