import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Enemigos {
    public int vida;
    public int nivel;
    public int ataque;
    public String dialogo;
    public int toleranciaMaxima;

    public Enemigos(int vida, int nivel, int ataque, String dialogo, int toleranciaMaxima){
        this.vida = vida;
        this.nivel = nivel;
        this.ataque = ataque;
        this.dialogo = dialogo;
        this.toleranciaMaxima = toleranciaMaxima;
    }

    public static Map<String, Enemigos> DiccionarioEnemigos = new HashMap<String, Enemigos>();

    static {

        //BELEN
        DiccionarioEnemigos.put("Pecador", new Enemigos(30, 2, 8, "Te encuentras con un pecador, aunque parece dispuesto a arrepentirse\n\n", 2));
        DiccionarioEnemigos.put("Guardia de Belen", new Enemigos(45, 2, 10, "Oh, te encuentras con un guardia comun que no te deja salir de Belen\n\n", 4));
        DiccionarioEnemigos.put("Demonio Debil", new Enemigos(80, 4, 14, "Te has encontrado con un pequeño demonio debil, no sera muy dificil reprenderlo\n\n", 4));
        DiccionarioEnemigos.put("Ladron", new Enemigos(35, 2, 9, "Un ladron te intenta robar, parece que lo necesita\n\n", 3));

        DiccionarioEnemigos.put("El Anticristo", new Enemigos(300, 10, 30, "Te acabas de encontrar al anticristo... :v, suerte, la vas a necesitar\n\n", 100));

        //ALDEAS DE GALILEA
        DiccionarioEnemigos.put("Soldado Hereje", new Enemigos(140, 5, 24, "Aparece un soldado que tiene intenciones de matarte por tu religion, derrotalo\n\n", 5));
        DiccionarioEnemigos.put("Falso Sacerdote", new Enemigos(110, 6, 16, "Este es un dizque sacerdote, pero profesa ideas anticristianas, evita que siga mintiendo\n\n", 4));
        DiccionarioEnemigos.put("Araña del Diablo", new Enemigos(70, 4, 30, "Te encontraste con una araña endemoniada, no parece ser muy resistente, pero cuidado con su daño\n\n", 100));
        DiccionarioEnemigos.put("Endemoniado", new Enemigos(120, 5, 22, "Un hombre poseido grita tu nombre, ¿Podrías liberarlo?\n\n", 5));

        //FENICIA
        DiccionarioEnemigos.put("Angel Caido", new Enemigos(260, 7, 30, "Este es un demonio o sea un angel que traiciono a Dios, reprendelo y devuelvelos al infierno\n\n", 5));
        DiccionarioEnemigos.put("Behemot", new Enemigos(330, 10, 34, "Te acabas de encontrar a una bestia gigante, parece que deberas derrotarlo\n\n", 100));
        DiccionarioEnemigos.put("La Muerte", new Enemigos(300, 13, 38, "La muerte, digo, no es cristiana pero tiene un daño tremendo, cuidate\n\n", 100));
        DiccionarioEnemigos.put("Sirena de Astarte", new Enemigos(240, 8, 28, "Una sirena canta para hundirte, resiste el hechizo\n\n", 5));

        //JERUSALEN
        DiccionarioEnemigos.put("Lucifer", new Enemigos(400, 20, 40, "Te acabas de encontrar al mismo Diablo, como te tiene miedo te tenta, no caigas ante su tentación\n\n", 100));
        DiccionarioEnemigos.put("Los Tres Jinetes", new Enemigos(440, 15, 38, "Ahhh, vinieron los jinetes del Apocalipsis, no es el Apocalipsis asi que devuelvelos por donde vinieron\n\n", 100));
        DiccionarioEnemigos.put("La Serpiente", new Enemigos(340, 18, 36, "La serpiente que tento a Adan te tenta, ¿caeras?\n\n", 6));
        DiccionarioEnemigos.put("Legion", new Enemigos(360, 17, 37, "Te hablan mil voces a la vez, dicen llamarse la Legion\n\n", 100));

    }

    public String escojerClave(String zona){
        ArrayList<String> claves = new ArrayList<String>();

        if(zona.equals("Belen")){
            claves.add("Pecador");
            claves.add("Guardia de Belen");
            claves.add("Demonio Debil");
            claves.add("Ladron");
        } else if (zona.equals("Galilea")){
            claves.add("Soldado Hereje");
            claves.add("Falso Sacerdote");
            claves.add("Araña del Diablo");
            claves.add("Endemoniado");
        } else if (zona.equals("Fenicia")){
            claves.add("Angel Caido");
            claves.add("Behemot");
            claves.add("La Muerte");
            claves.add("Sirena de Astarte");
        } else if (zona.equals("Jerusalen")){
            claves.add("Lucifer");
            claves.add("Los Tres Jinetes");
            claves.add("La Serpiente");
            claves.add("Legion");
        }

        if(Main.antiCristoVisto == false && !zona.equals("Belen")){
            Random azar = new Random();
            if(azar.nextInt(100) < 5){
                return "En Anticristo";
            }
        }

        Random random = new Random();
        return claves.get(random.nextInt(claves.size()));
    }

    public Enemigos escojerEnemigo(String clave){
        return DiccionarioEnemigos.get(clave);
    }
}
