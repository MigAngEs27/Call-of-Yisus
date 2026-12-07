import java.util.HashMap;
import java.util.Map;

public class Bosses {
    public int vida;
    public int ataque;
    public String dialogo;
    public int toleranciaMaxima;
    public String ruta;
    public String nombre;

    public String habilidad;
    public int turnoHabilidad;

    public Bosses(int vida, int ataque, String dialogo, int toleranciaMaxima, String ruta, String habilidad, int turnoHabilidad, String nombre){
        this.vida = vida;
        this.ataque = ataque;
        this.dialogo = dialogo;
        this.toleranciaMaxima = toleranciaMaxima;
        this.ruta = ruta;
        this.habilidad = habilidad;
        this.turnoHabilidad = turnoHabilidad;
        this.nombre = nombre;
    }

    public static Map<String, Bosses> Jefes = new HashMap<String, Bosses>();

    static {
        Jefes.put("Centurion Romano", new Bosses(70, 25, "Antes de que te fueras de Belen un Centurion Romano te alcanza", 5, "Call of Yisus\\Call of Yisus\\Música\\M.JefeCenturion.wav", "Escudo", 3, "Jefe de los Centuriones"));
        Jefes.put("Lider de los Fariseos", new Bosses(120, 40, "Estas por irte pero se te acerca el lider de los fariseos a tacharte de hereje y demonio", 30, "Call of Yisus\\Call of Yisus\\Música\\M-JefeFariseo.wav", "Debate", 5, "Jefe de los Fariseos"));
        Jefes.put("Leviatan de Melkart", new Bosses(400, 50, "Una mujer te pide que liberes a su hijo del espiritu de Melkart, que resulta ser un gran espectro de agua con forma de Leviatan", 20, "Call of Yisus\\Call of Yisus\\Música\\M-JefeLeviatan.wav", "Inundacion", 6, "Leviatan de Melkart"));
        Jefes.put("Kratos", new Bosses(700, 60, "Años después sientes el aura de alguien que se acerca, al verlo es alguien tatuado, con un tatuaje rojo que te reta y proclama que te matara", 30, "Call of Yisus\\Call of Yisus\\Música\\M-JefeKratos.wav", "Furia", 10, "Kratos"));
        Jefes.put("Dios", new Bosses(100000000, 30, "Hijo... estoy decepcionado de ti", 1000000, " ", "Resureccion", 5, "Dios"));
        Jefes.put("El Diablo", new Bosses(700, 35, "Bajas al infierno a salvar almas del infierno, Lucifer se acerca a ti. Finalmente puede dejar las tentaciones de lado", 50, "Call of Yisus\\Call of Yisus\\Música\\M-JefeDiablo.wav", "Fuego a quemadura", 4, "El Diablo"));
    }

    static Bosses seleccionarJefe(String zona, int honor, boolean venganza) {
        if (zona.equals("Belen")) {
            return Jefes.get("Centurion Romano");
        } else if (zona.equals("Galilea")) {
            return Jefes.get("Lider de los Fariseos");
        } else if (zona.equals("Fenicia")) {
            return Jefes.get("Leviatan de Melkart");
        } else if (zona.equals("Jerusalen")) {
            if (honor > 0 && venganza != true) {
                return Jefes.get("El Diablo");
            } else if (honor < 0 && venganza != true) {
                return Jefes.get("Dios");
            } else if (venganza == true) {
                return Jefes.get("Kratos");
            }
        }
        return null;
    }
}
