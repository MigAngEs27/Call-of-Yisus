import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Loot {
    public int ataque;
    public String descripcion;
    public String nombre;
    public double numAtaques;
    public int usos;

    public Loot(int ataque, String descripcion, String nombre, double numAtaques, int usos){
        this.ataque = ataque;
        this.descripcion = descripcion;
        this.nombre = nombre;
        this.numAtaques = numAtaques;
        this.usos = usos;
    }

    public static Map<String, Loot> Armas = new HashMap<String, Loot>();

    static {
        Armas.put("Ak47", new Loot(45, "le disparas una rafaga", "Ak47", 3, 8));
        Armas.put("Francotirador", new Loot(70, "le das un balazo preciso", "Francotirador", 3, 5));
        Armas.put("Espada", new Loot(25, "le das un tajo", "Espada", 1.5, 10));
        Armas.put("Daga", new Loot(10, "le clavas una daga", "Daga", 1, 12));
        Armas.put("Baculo", new Loot(5, "le das un golpe con el palo", "Baculo", 0.5, 15));
        Armas.put("Espada oxidada", new Loot(14, "le das un tajo que no corta", "Espada oxidada", 1, 8));
        Armas.put("Escopeta", new Loot(60, "le disparas tremendo disparo", "Escopeta", 3, 6));
        Armas.put("Honda", new Loot(8, "le lanzas una piedra con la honda", "Honda", 0.5, 12));
        Armas.put("Lanza romana", new Loot(30, "Le clavas la lanza", "Lanza romana", 1.5, 8));
        Armas.put("Ballesta", new Loot(32, "le disparas un virote", "Ballesta", 2, 8));
        Armas.put("Revolver", new Loot(40, "le vacias medio tambor", "Revolver", 2, 10));
        Armas.put("Subfusil", new Loot(52, "le sueltas una lluvia de balas", "Subfusil", 3, 7));
        Armas.put("Minigun", new Loot(72, "le sueltas la mayor rafaga de la historia de balas", "Minigun", 3, 5));
        Armas.put("Lanzacohetes", new Loot(80, "le disparas un cohetazo", "Lanzacohetes", 3, 4));
    }

    public List<Loot> DejarLoot() {
        List<Loot> Loot = new ArrayList<Loot>();
        Random random = new Random();
        int numeroLoot = random.nextInt(3) + 1;

        for(int i = 0; i < numeroLoot; i++){
            Random randomArma = new Random();
            int numeroArma = randomArma.nextInt(Armas.size());
            String clave = Armas.keySet().toArray(new String[0])[numeroArma];

            Loot.add(Armas.get(clave));
        }

        return Loot;
    }
}
