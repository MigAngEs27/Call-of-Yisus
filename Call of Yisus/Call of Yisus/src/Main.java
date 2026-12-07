import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.awt.Desktop;

public class Main{

    static int contador = 1;
    static int honor = 0;
    static boolean venganza = false;
    static int edad = 12;
    static boolean perder = false;
    static boolean ganar = false;
    static boolean redencion = false;
    static boolean[] Finales = new boolean[3];
    static Clip clip;
    static boolean antiCristoVisto = false;
    static int usos = 0;

    static void main(){
        Finales[0] = false;
        Finales[1] = false;
        Finales[2] = false;
        String ruta;

        ArrayList<String> nombresFinales = new ArrayList<String>();
        nombresFinales.add("Final bueno/canonico");
        nombresFinales.add("Final malo");
        nombresFinales.add("Final secreto");

        ArrayList<String> ciudades = new ArrayList<String>();
        String zona = "Belen";
        Enemigos seleccionar = new Enemigos(0, 0, 0, "", 0);
        int op = 67;
        Scanner scan = new Scanner(System.in);

        while(op == 67) {
            ciudades.clear();
            ciudades.add("Galilea");
            ciudades.add("Fenicia");
            ciudades.add("Jerusalen");
            reproducir("Call of Yisus\\Call of Yisus\\Música\\M-Menu.wav");
            IO.print("--- CALL OF YISUS ---\n\n1. Jugar\n2. Finales\n3. Creditos\n4. Salir\n\n");

            perder = false;
            Protagonista Jesus = new Protagonista(100, 20, 0, new Loot(0, "", "", 0, 0), 100);
            boolean tutorial = true;
            int desicion = scan.nextInt();
            scan.nextLine();
            ArrayList tipos = new ArrayList<String>();

            switch(desicion){
                case 1:
                    antiCristoVisto = false;
                    int cambiarZona = 0;
                    //PARTE DE BELEN
                    zona = "Belen";
                    reproducir("Call of Yisus\\Call of Yisus\\Música\\M-Belen.wav");
                    IO.print("Empiezas tu travesia como un Jesus de 12 años en Jerusalén, aun no tienes una ak 47, pero si tienes la gracia del señor, disfruta\n\n");
                    boolean PasarBoss = false;

                    while(perder != true){
                        if(cambiarZona >= 3){
                            if(zona.equals("Jerusalen")){
                                IO.print("\n--- JUICIO FINAL ---\n\nPoncio Pilato te pone al lado de barrabaz y dice que por la pascua se liberara a uno, pregunta a la gente que opina\n\n");
                                if(honor < 0){
                                    IO.print("La gente te ve como alguien a quien temer y otros admiran tu rudeza, asi que te perdonan, eres aceptado por la gente, mas en el bosque al que vas al irte Dios te habla");
                                    CombateJefe(zona, seleccionar, Jesus, venganza);
                                    Finales[1] = true;
                                    perder = true;
                                    break;
                                } else if(honor > 0){
                                    IO.print("Evangelizaste y predicaste con el amor, pero la gente te odia y deciden liberar a Barrabaz, Poncio se limpia las manos... esta bien, llevenselo\n");
                                }
                                IO.print("Estan de camino a crucificarte, Que escojer \n\na) Usar tu poder divino para castigarlos\nb) Aceptar tu tragico destino");
                                IO.print("\n\nPiensa tu respuesta puesto que puede cambiar el final\n\nDesicion: ");
                                String opcion = scan.nextLine();

                                switch(opcion){
                                    case "a)":
                                        IO.print("\nPerdonalos padre, ahorita te los mando");
                                        venganza = true;
                                        CombateJefe(zona, seleccionar, Jesus, venganza);
                                        PasarBoss = true;
                                        if(ganar == true){
                                            Finales[2] = true;
                                        }
                                        perder = true;
                                        break;
                                    case "b)":
                                        IO.print("\nPerdonalos padre, no saben lo que hacen");
                                        CombateJefe(zona, seleccionar, Jesus, venganza);
                                        PasarBoss = true;
                                        if(ganar == true){
                                            Finales[0] = true;
                                        }
                                        perder = true;
                                        break;
                                }
                                if(perder == true){
                                    break;
                                }
                            }
                            if(PasarBoss == false) {
                                CombateJefe(zona, seleccionar, Jesus, venganza);
                                PasarBoss = true;
                                if(perder == true){
                                    break;
                                }
                            }
                            cambiarZona = 0;
                            String zonaAnterior = zona;
                            zona = CambiodeMapa(ciudades, zona);

                            if (!zona.equals(zonaAnterior)) {
                                PasarBoss = false;
                            }

                            if(zona.equals("Galilea")){
                                IO.print("\n\nAvanzas hacia Galilea lento diez años despues a la edad de " + edad +  " seguro habra mas gente que te odia pero no sera de gran preocupacion\n\n");
                                ruta = "Call of Yisus\\Call of Yisus\\Música\\M-Galilea.wav";
                                reproducir(ruta);
                            }
                            if(zona.equals("Fenicia")){
                                IO.print("\n\nSigues tu camino hacia Fenicia diez años despues a la edad de " + edad + " aqui acechan bestias mas que humanos, pero... ahora tienes un ak47\n\n");
                                ruta = "Call of Yisus\\Call of Yisus\\Música\\M-Fenicia.wav";
                                reproducir(ruta);

                            }
                            if(zona.equals("Jerusalen")){
                                edad -= 9;
                                IO.print("\n\nEsta es tu ultima parada un año despues a la edad de " + edad + " llegas a Jerusalen. Sabes que te cruficaran\n\n");
                                ruta = "Call of Yisus\\Call of Yisus\\Música\\M-Jerusalen.wav";
                                reproducir(ruta);

                            }
                        }

                        if(tutorial == true){
                            Combate(zona, seleccionar, tutorial, Jesus);
                            tutorial = false;
                        } else {
                            if(perder != true) {

                                Combate(zona, seleccionar, tutorial, Jesus);
                                cambiarZona++;
                            }
                        }
                    }
                    break;

                case 2:
                    for(int i = 0; i < Finales.length; i++){
                        if(Finales[i] == true){
                            IO.print("Final " + i + " " + nombresFinales.get(i) + "\n");
                        } else {
                            IO.print("????????????????\n");
                        }
                    }
                    IO.print("\n");
                    break;

                case 3:
                    reproducir("Call of Yisus\\Call of Yisus\\Música\\M-JefeKratos.wav");
                    IO.print("\n\n--- CREDITOS ---\n\nPROGRAMADOR PRINCIPAL: Miguel Angel Saldaña Estevez\nMUSICO: Sayd Santiago Refugio Martinez Garcia\nCREADOR DE CINEMATICAS: Polo Gonzales Saucedo\n\n(Todos programaron)");
                    break;

                case 4:
                    op = 0;
            }
        }
    }

    static void MostrarImagen(String rutaImagen, String titulo){
        File ArchivoImg = new File(rutaImagen);
        if(ArchivoImg.exists()){
            ImageIcon icono = new ImageIcon(rutaImagen);
            JOptionPane.showMessageDialog(null, "", titulo, JOptionPane.PLAIN_MESSAGE, icono);
        } else {
            IO.print("No se encontro la imagen");
        }
    }

    static void ReproducirVideo(String rutaVideo){
        try{
            if(clip != null && clip.isRunning()){
                clip.stop();
                clip.close();
            }

            File ArchivoVideo = new File(rutaVideo);
            if(ArchivoVideo.exists()){
                Desktop.getDesktop().open(ArchivoVideo);
            } else {
                IO.print("No se encontro el video");
            }
        } catch (Exception e){
            IO.print("Error al abrir el video: " + e.getMessage() + "\n");
        }
    }

    static void reproducir(String rutaCancion){
        try {

            if(clip != null && clip.isRunning()){
                clip.stop();
                clip.close();
            }

            File archivoMusica = new File(rutaCancion);

            if(archivoMusica.exists()) {
                AudioInputStream Audio = AudioSystem.getAudioInputStream(archivoMusica);
                clip = AudioSystem.getClip();
                clip.open(Audio);
                clip.start();
            } else {
                IO.print("No se encontro la ruta especificada. ERROR");
            }
        } catch (Exception e) {
            IO.print("Error al reproducir el audio: " + e.getMessage());
        }
    }

    static Enemigos duplicate(Enemigos EnemigoActual) {
        Enemigos RialEnemigo = new Enemigos(0, 0, 0, "", 0);

        RialEnemigo.ataque = EnemigoActual.ataque;
        RialEnemigo.nivel = EnemigoActual.nivel;
        RialEnemigo.dialogo = EnemigoActual.dialogo;
        RialEnemigo.vida = EnemigoActual.vida;
        RialEnemigo.toleranciaMaxima = EnemigoActual.toleranciaMaxima;

        return RialEnemigo;
    }

    static void Combate(String zona, Enemigos seleccionar, boolean tutorial, Protagonista Jesus) {

        int curacion = 30;

        Loot seleccionarLoot = new Loot(0, "", "", 0, 0);
        int tolerancia = 0;

        Scanner scan = new Scanner(System.in);
        String clave = "";
        Enemigos EnemigoActual = new Enemigos(0, 0, 0, "", 0);

        if (tutorial != true) {
            clave = seleccionar.escojerClave(zona);
            EnemigoActual = duplicate(seleccionar.escojerEnemigo(clave));
        } else {
            clave = "Guardia de Belen";
            EnemigoActual = duplicate(Enemigos.DiccionarioEnemigos.get("Guardia de Belen"));
            ;
        }

        boolean Finalizado = false;
        while (Finalizado != true) {
            if (Jesus.vida <= 0) {
                IO.print("Te desmayas, has perdido. Mala suerte");
                Finalizado = true;
                perder = true;
                break;
            }
            IO.print(clave + ": De nivel " + EnemigoActual.nivel + "\n\t" + "Vida: " + EnemigoActual.vida + "\n\n");
            IO.print("Jesus: " + "Nivel " + Jesus.nivel + "\n\tVida " + Jesus.vida + "\n\n1. Golpe normal\t  2. Usar arma\t3. Evangelizar\t4. Rezar\n\n¿Que haras ahora? ");

            int desicion = scan.nextInt();
            scan.nextLine();

            switch (desicion) {
                case 1:
                    EnemigoActual.vida -= Jesus.ataque;
                    if (EnemigoActual.vida <= 0) {
                        IO.print("Lo dejado inconsiente, bien hecho\n\n");
                        honor -= 1;
                        Finalizado = true;
                    }
                    break;
                case 2:

                    if (Jesus.Arma.nombre != "") {
                        EnemigoActual.vida -= Jesus.ataque + Jesus.Arma.ataque;
                        usos++;
                    } else {
                        IO.print("No cuentas con un arma, obten una para poder usar esta funcion\n\n");
                    }

                    if(usos >= Jesus.Arma.usos){
                        IO.print("Se te rompio el arma, mala suerte. Tendras que conseguir otra");
                        Jesus.Arma.nombre = "";
                        usos = 0;
                    }

                    if (EnemigoActual.vida <= 0) {
                        IO.print("Lo has matado, bien hecho\n\n");
                        honor -= 2;
                        Finalizado = true;
                    }
                    break;
                case 3:
                    IO.print("Le has tirado tremendo versiculo de la Biblia... ");
                    if (tolerancia >= EnemigoActual.toleranciaMaxima) {
                        IO.print("De hecho lo has evangelizado\n\n");
                        honor += 1;
                        Finalizado = true;
                    } else {
                        IO.print("Aunque parece no importarle");
                        tolerancia += 1;
                    }
                    break;
                case 4:
                    IO.print("Rezas un padre nuestro y te curas");
                    Jesus.vida = Math.min(Jesus.vida + Jesus.vidaMax / 4, Jesus.vidaMax);
            }

            if(Finalizado != true) {
                Jesus.vida -= EnemigoActual.ataque;
            }

        }

        if (perder != true) {
            boolean quiereCambiar = true;
            boolean salir = false;

            if (!Jesus.Arma.nombre.equals("")){
                while(salir != true) {

                    IO.print("Quieres cambiar tu " + Jesus.Arma.nombre + " por el loot del enemigo: Si/No\n\n");
                    String accion = scan.nextLine();

                    if (accion.equals("Si")) {
                        quiereCambiar = true;
                        salir = true;
                    } else if (accion.equals("No")) {
                        quiereCambiar = false;
                        salir = true;
                    } else {
                        IO.print("Lo escribiste mal, te repetire la pregunta");
                    }
                }
                IO.print("\n");
            }

            List<Loot> recompensas = seleccionarLoot.DejarLoot();
            if (recompensas.size() > 0 && quiereCambiar == true) {
                IO.print("El enemigo ha soltado una o varias cosas las cuales son: ");

                for (int i = 0; i < recompensas.size(); i++) {
                    IO.print("\n" + (i + 1) + " " + recompensas.get(i).nombre);
                }

                IO.print("\n\nCual te llevas: ");
                int desicionArma = scan.nextInt();
                scan.nextLine();
                Jesus.Arma = new Loot(recompensas.get(desicionArma - 1).ataque, recompensas.get(desicionArma - 1).descripcion, recompensas.get(desicionArma - 1).nombre, recompensas.get(desicionArma - 1).numAtaques, recompensas.get(desicionArma - 1).usos);
            }

            int ganados = Math.round(EnemigoActual.nivel / 2);

            if(clave.equals("El Anticristo")){
                Main.antiCristoVisto = true;
                IO.print("\nDERROTASTE AL ANTICRISTO, Ganas 3 niveles extra\n\n");
                ganados += 3;
            }

            IO.print("\nHas subido " + ganados + " niveles\n\n");
            Jesus.nivel += ganados;
            Jesus.subirStats(Jesus.nivel, Jesus, curacion, ganados);
        }
    }

    static String nombreZona(String zona){
        if(zona.equals("Galilea")){
            return "Aldeas de Galilea (Facil)";
        } else if (zona.equals("Fenicia")){
            return "Fenicia (Dificil)";
        } else if (zona.equals("Jerusalen")){
            return "Jerusalen (Final del Juego)";
        }
        return "Belen";
    }

    static String CambiodeMapa(ArrayList<String> ciudades, String zona){
        Scanner scan = new Scanner(System.in);
        boolean respuesta = false;

        while(respuesta == false) {

            IO.print("\n\nQuieres empezar tu peregrinacion: Si/No\n\n");
            String peregrinacion = scan.nextLine();

            if (peregrinacion.equals("Si")) {

                contador++;
                for(int i = 0; i < ciudades.size(); i++){
                    IO.print("\n" + (i + 1) + " " + ciudades.get(i));
                }

                IO.print("\n\nA que ciudad viajas: ");
                int avance = scan.nextInt();
                scan.nextLine();
                String ciudadElegida = ciudades.get(avance - 1);

                edad += 10;
                IO.print("\n\n_______________________________________________________");
                IO.print("\nCAPÍTULO " + contador + ": " + nombreZona(ciudadElegida));
                IO.print("\n_______________________________________________________");
                ciudades.remove(avance - 1);

                respuesta = true;

                return ciudadElegida;

            } else if (peregrinacion.equals("No")) {
                IO.print("Has decidido quedarte un poco más, cada tres combates se te dara la opción de empezar la peregrinacion");
                respuesta = true;
                return zona;

            } else {
                IO.print("Creo que escribiste mal. Estem escribe la desicion de nuevo por favor");
                respuesta = false;
            }
        }
        return null;
    }

    static void CombateJefe(String zona, Enemigos seleccionar, Protagonista Jesus, boolean venganza) {
        Scanner scan = new Scanner(System.in);
        Bosses JefeActual = Bosses.seleccionarJefe(zona, honor, venganza);
        int turno = 1;
        ganar = false;

        reproducir(JefeActual.ruta);
        IO.print("\n\n" + JefeActual.dialogo);

        String tipo = JefeActual.habilidad;
        switch(tipo){
            case "Escudo":
                int pena = 0;
                IO.print("\n\n--- " + JefeActual.nombre + " ---");
                IO.print("\nTe retan a un duelo con tu arma: ");

                while(ganar == false && perder == false) {

                    if (JefeActual.vida <= 0) {
                        IO.print("Has derrotado en el duelo al centurion, Ganaste");
                        ganar = true;
                    }

                    if (pena >= 2) {
                        IO.print("Dios se enorgullese de ti y manda truenos que asustan al centurion");
                        ganar = true;
                        honor += 4;
                    }

                    if (Jesus.vida <= 0) {
                        IO.print("Te desmayas, has perdido, mala suerte. Saca tu ak47 para la proxima");
                        perder = true;
                    }

                    if (ganar != true || perder == true) {

                        IO.print("\n\na) No tengo un arma/No pienso usarla\nb) Sacar tu arma\n\n");
                        String desicion = scan.nextLine();

                        switch (desicion) {
                            case "a)":
                                Jesus.vida -= JefeActual.ataque;
                                IO.print("\n\nEl centurion te insulta, como responderas");
                                pena++;
                                break;
                            case "b)":
                                IO.print("\n\nSacas tu " + Jesus.Arma.nombre + " rapidamente");
                                IO.print("\n\nLa pelea comienza");
                                int vidaJesus = 0;
                                int vidaCenturion = 0;

                                while(ganar != true && perder != true){

                                    if(vidaCenturion >= 3){
                                        IO.print("\nDerrotaste al Centurion en un combate, bien hecho");
                                        ganar = true;
                                    } else if(vidaJesus >= 3){
                                        IO.print("\nEl Centurion te atraviesa con su espada, para la siguiente peleas mejor\n\n");
                                        perder = true;
                                    }

                                    if(ganar != true && perder != true){

                                    Random rand = new Random();

                                    ArrayList<String> posiciones = new ArrayList<String>();
                                    posiciones.add("Atacar");
                                    posiciones.add("Defender");
                                    posiciones.add("Finta");

                                    int i = rand.nextInt(posiciones.size());

                                    IO.print("\n\nEl centurion se prepara para atacar\n\n1.Atacar\n2.Defender\n3.Esperar\n\nQue haces: ");
                                    int ataque = scan.nextInt();
                                    scan.nextLine();

                                    switch(ataque) {
                                        case 1:
                                            if (posiciones.get(i).equals("Atacar")) {
                                                IO.print("\nTu " + Jesus.Arma.nombre + " choca con la espada del centurion. Nadie hace daño");
                                            } else if (posiciones.get(i).equals("Defender")) {
                                                IO.print("\n" + Jesus.Arma.descripcion + " pero desvia tu ataque, despues te da una estocada");
                                                vidaJesus++;
                                            } else if (posiciones.get(i).equals("Finta")) {
                                                IO.print("\nParece que va a atacar asi que sigues tu ataque, pero retrocede la espada y " + Jesus.Arma.descripcion);
                                                vidaCenturion += Jesus.Arma.numAtaques;
                                            }
                                            break;
                                        case 2:
                                            if (posiciones.get(i).equals("Atacar")) {
                                                IO.print("\nTe ataca pero desvias su espada con tu " + Jesus.Arma.nombre + " y " + Jesus.Arma.descripcion);
                                                vidaCenturion += Jesus.Arma.numAtaques;
                                            } else if (posiciones.get(i).equals("Defender")) {
                                                IO.print("\nNinguno ataca, ambos se quedaron esperando el ataque del otro");
                                            } else if (posiciones.get(i).equals("Finta")) {
                                                IO.print("\nVa a atacar, pero defiendes. En realidad ¡Era una finta!, justo despues lanza un tajo que no puedes defender");
                                                vidaJesus++;
                                            }
                                            break;
                                        case 3:
                                            if (posiciones.get(i).equals("Atacar")) {
                                                IO.print("\nTe da una estocada limpia");
                                                vidaJesus++;
                                            } else if (posiciones.get(i).equals("Defender")) {
                                                IO.print("\nVes como adopta una posicion defensiva");
                                            } else if (posiciones.get(i).equals("Finta")) {
                                                IO.print("\nLanza un ataque, aunque te mantienes firme, era una finta asi que justo despues " + Jesus.Arma.descripcion);
                                                vidaCenturion += Jesus.Arma.numAtaques;
                                            }
                                            break;
                                        default:
                                            IO.print("\nElige una opcion correcta");
                                            break;
                                        }
                                    }
                                }
                        }
                    }
                }
                break;

            case "Debate":
                int ganarPuntuacion = 0;
                IO.print("\n\n--- " + JefeActual.nombre + " ---");
                IO.print("\nTe reta a un debate para comprobar si realmente eres el hijo de Dios");

                ArrayList<String> preguntas = new ArrayList<String>();
                Random random = new Random();
                preguntas.add("Si eres el hijo de Dios, ¿por que comes con pecadores?");
                preguntas.add("¿Con que autoridad sacas gente del templo tu?");
                preguntas.add("Que prueba tienes tu de que eres el hijo de Dios sin solo tu testimonio");

                ArrayList<String> respuestas = new ArrayList<String>();
                respuestas.add("\n\na) Ante ojos del altisimo todos sois pecadores\nb) La gracia del Señor es mas grande que la mancha del pecado\nc) No son sanos los que necesitan un medico, son los enfermos");
                respuestas.add("\n\na) La autodidad de los hombres no es necesaria para limpiar la casa de mi padre\nb) Respondedme primero, el bautismo de Juan provino de los hombres o del cielo\nc) La misma que daba poder a los antiguos profetas");
                respuestas.add("\n\na) La luz no necesita testimonio para ver que brilla\nb) Escrito esta que se necesitan dos testigos, yo el primero, y Dios el segundo\nc) Pregunta al ciego que ve y el cojo que camina, ellos son mis testigos");

                ArrayList<String> objeciones = new ArrayList<String>();
                objeciones.add("\nSi para ti el justo y el pecador valen lo mismo. No vienes de un Dios santo, solo buscas una excusa para tu impureza");
                objeciones.add("\nQue audacia si hasta el Sumo Sacerdote debe purificarse para entrar a la Iglesia, y tu te crees inmune. Si bebes con pecadores te conviertes en uno de ellos");
                objeciones.add("\nOid, Asi que actuas por encima de la ley de Moises ¿Desde cuando ha mandado Dios a alguien que destruya su propia casa?");
                objeciones.add("\nLos verdaderos profetas vinieron a honrar la Ley de Dios, no ha escupirla. Si eres un profeta mas no tienes derecho a comportarte como te comportas");
                objeciones.add("\nBellas palabras Galileo, pero La Ley de Moises no se rige por metaforas bonitas. Sino por datos. Si no los tienes eres un impostor blasfemo");
                objeciones.add("\nSi pretendes que los mendigos ignorantes sustituya la Ley. Eso solo demuestra que sabes manipular a los mendigos");

                ArrayList<String> respuestaCorrecta = new ArrayList<String>();
                respuestaCorrecta.add("c)");
                respuestaCorrecta.add("b)");
                respuestaCorrecta.add("b)");

                for(int i = 0; i < preguntas.size(); i++){
                    IO.print("\n\n" + preguntas.get(i));
                    IO.print("\n" + respuestas.get(i) + "\n\n");

                    String contestacion = scan.nextLine();
                    if(contestacion.equals(respuestaCorrecta.get(i))) {
                        ganarPuntuacion++;
                        IO.print("La gente te vitorea y el Fariseo se queda callado");
                    } else {
                        if(i == 0){
                            if(contestacion.equals("a)")){
                                IO.print(objeciones.get(0));
                            } else if(contestacion.equals("b)")){
                                IO.print(objeciones.get(1));
                            }
                        } else if (i == 1){
                            if(contestacion.equals("a)")){
                                IO.print(objeciones.get(2));
                            } else if(contestacion.equals("c)")){
                                IO.print(objeciones.get(3));
                            }
                        } else if (i == 2){
                            if(contestacion.equals("a)")){
                                IO.print(objeciones.get(4));
                            } else if(contestacion.equals("c)")){
                                IO.print(objeciones.get(5));
                            }
                        }
                        ganarPuntuacion -= 1;
                        IO.print("\nLa gente te abuchea");
                    }
                }

                if(ganarPuntuacion > 0){
                    ganar = true;
                    IO.print("\nLa gente queda callada y despues de un rato de pensar... has ganado el debate la gente de alrededor empieza a aplaudirte");
                } else if(ganarPuntuacion < 0){
                    perder = true;
                    IO.print("\nLa gente queda callada y despues de un rato de pensar... el lider de los fariseos te derroto y el publico de abuchea");
                }
                break;

            case "Inundacion":

                int balance = 0;
                int alturaBarca = 2;
                int calma = 0;
                Random randMar = new Random();

                IO.print("\n\n--- " + JefeActual.nombre + " ---");

                while(ganar == false && perder == false) {

                    if (JefeActual.vida <= 0) {
                        IO.print("\n\nMataste al Leviatan y la tempestad se calma, liberando al hijo de la mujer");
                        ganar = true;
                    }

                    if (calma >= 3) {
                        IO.print("\n\nAnte tu lealtad pacifista Dios manda calmar la tormenta y el leviatan huye despavorido, liberando al hijo de la mujer");
                        ganar = true;
                        honor += 4;
                    }

                    if (Jesus.vida <= 0) {
                        IO.print("\n\nTe ahogaste y el leviatan te comio, hubieras usado tu ak 47");
                        perder = true;
                    }

                    String balanceNombre = "";

                    if (ganar != true && perder != true) {

                        if(balance == 0){
                            balanceNombre = "Equilibrado";
                        } else if(balance == 1) {
                            balanceNombre = "Balanceado";
                        } else if(balance == 2){
                            balanceNombre = "Poco volteado";
                        } else if(balance == 3){
                            balanceNombre = "Casi volteado";
                        }


                        int alturaJefe = randMar.nextInt(3) + 1;

                        IO.print("\n\nVIDAS: Vida Leviatan: " + JefeActual.vida + "\tTu Vida: " + Jesus.vida);
                        IO.print("\n\nALTURAS DEL LEVIATAN: Altura del Leviatan: " + alturaJefe + " (1=Abajo, 2=Medio, 3=Arriba)");
                        IO.print("\n\nTU BALSA: Altura de tu balsa: " + alturaBarca + "\tBalance: " + balanceNombre);
                        IO.print("\n\n1. Subir ola\n2. Bajar ola\n3. Estabilizar balsa\n4. Atacar con " + Jesus.Arma.nombre + "\n5. Calmar tormenta\n\nQue haces: ");

                        int accion = scan.nextInt();
                        scan.nextLine();

                        switch(accion) {
                            case 1:
                                if (alturaBarca < 3) {
                                    alturaBarca++;
                                    IO.print("\nRemas hacia arriba de la ola");
                                } else {
                                    IO.print("\nYa estas hasta arriba, no puedes volar");
                                }
                                break;

                            case 2:
                                if (alturaBarca > 1) {
                                    alturaBarca--;
                                    IO.print("\nBajas con la marea");
                                } else {
                                    IO.print("\nYa estas hasta abajo, no eres submarino");
                                }
                                break;

                            case 3:
                                balance = 0;
                                IO.print("\nTe agarras fuerte y enderezas la balsa");
                                break;

                            case 4:
                                if (Jesus.Arma.nombre.equals("")) {
                                    IO.print("\nNo traes arma, solo golpeas al aire");
                                } else if (alturaBarca == alturaJefe) {
                                    IO.print("\nLe diste de lleno, " + Jesus.Arma.descripcion);
                                    JefeActual.vida -= Jesus.Arma.ataque + Jesus.ataque;
                                } else if (alturaBarca > alturaJefe) {
                                    IO.print("\nEstas mas arriba asi que solo lo rozas");
                                    JefeActual.vida -= (Jesus.Arma.ataque + Jesus.ataque) / 2;
                                } else {
                                    IO.print("\nEsta muy alto y fallas el golpe");
                                }
                                break;

                            case 5:
                                if (balance == 0) {
                                    calma++;
                                    IO.print("\nLe dices al mar que baje su tempestad... ");
                                    if(calma < 3){
                                        IO.print("aunque no parece servir");
                                    } else if(calma >= 3){
                                        IO.print("y. SE CALMA el mar baja la tempestad");
                                        honor += 6;
                                    }
                                } else {
                                    IO.print("\nLa balsa esta desbalanceada, casi te caes por estar rezando sin agarrarte");
                                }
                                break;

                            default:
                                IO.print("\nElige una opcion correcta");
                                break;
                        }

                        if (JefeActual.vida > 0 && calma < 3) {
                            balance++;
                            IO.print("\nEl Leviatan mueve el agua y tu balsa se inclina");

                            if (balance >= 4) {
                                IO.print("\n¡Te volteaste! Caes al agua, te muerde, aunque te agarras de la lanza con dificultad y te montas");
                                Jesus.vida -= JefeActual.ataque;
                                balance = 0;
                                alturaBarca = 2;
                            } else if (alturaBarca == alturaJefe) {
                                IO.print("\nComo estabas a su altura te mete un coletazo");
                                Jesus.vida -= (JefeActual.ataque / 2);
                            }
                        }
                    }
                }
                break;

            case "Resureccion":

                if(redencion == true){
                    IO.print("Has vuelto a venir... eso solo significa que me has vuelto a decepcionar\nUn rayo de luz te quema y desgarra\n\nTu posibilidad de redencion se ha hecho cenizas... como tu");
                    perder = true;
                    break;
                }

                ReproducirVideo("Call of Yisus\\Call of Yisus\\Imágenes\\I-Malo.jpeg");

                int fase = 1;
                IO.print("\n\n--- " + JefeActual.nombre + " ---");

                while(ganar == false && perder == false) {

                    IO.print("\n\nVida Dios: INFINITA\tTu Vida: " + Jesus.vida);

                    if (fase == 1) {
                        IO.print("\n\n1. Golpear\t2. Usar arma\t3. Rezar\t4. Pedir perdon\n\nQue haces: ");
                        int accionD = scan.nextInt();
                        scan.nextLine();

                        switch (accionD) {
                            case 1:
                                IO.print("\nLanzas un golpe pero atraviesas solo luz");
                                break;
                            case 2:
                                IO.print("\nIntentas usar tu " + Jesus.Arma.nombre + " Pero al llegar hacia Dios se hace polvo y cae como cenizas en tus manos");
                                Jesus.Arma.nombre = "";
                                break;
                            case 3:
                                IO.print("\nIntentas rezar... pero ¿a quien le rezas si estas peleando contra El?");
                                break;
                            case 4:
                                IO.print("Si asi lo crees hijo, ya estas perdonado. Te devolvere al menu para que enmiendes las muertes que provocaste. Confio en ti hijo mio\n\n");
                                ganar = true;
                                redencion = true;
                                break;
                            default:
                                IO.print("\nTiemblas ante su presencia");
                                break;
                        }

                        if (ganar != true) {
                            IO.print("\n\nDios chasquea los dedos y sientes como tu poder divino desaparece");
                            Jesus.vida = 50;
                            fase = 2;
                        }

                    } else if (fase == 2) {
                        IO.print("\n\n1. Intentar atacar con tus manos\n2. Gritar de rabia\n\nQue haces: ");
                        int accionD = scan.nextInt();
                        scan.nextLine();

                        if (accionD == 1) {
                            IO.print("\nCorres hacia la luz pero una fuerza invisible te avienta lejos");
                        } else {
                            IO.print("\nTu grito se pierde en el silencio del universo");
                        }

                        IO.print("\n\nQuedas desterrado de mi reino para siempre");
                        Jesus.vida = 1;
                        fase = 3;

                    } else if (fase == 3) {
                        IO.print("\n\n1. Aceptar tu destierro\n\nQue haces: ");
                        int accionD = scan.nextInt();
                        scan.nextLine();

                        IO.print("\n\nCaes desde los cielos como un rayo hacia el abismo...\n\n");
                        Jesus.vida = 0;
                        perder = true;
                    }
                }
                break;

            case "Fuego a quemadura":
                int fe = honor;
                IO.print("\n\n--- " + JefeActual.nombre + " ---");

                if (redencion == true) {
                    IO.print("\nVas a pelear... pero una luz ciega todo el infierno. Tu Padre cumplió su promesa: tu arrepentimiento fue real.");
                    IO.print("\nEl Diablo retrocede quemado por tu gracia y desaparece entre cenizas.\n\n");
                    ganar = true;
                    redencion = false;
                    break;
                }

                IO.print("\n\nDurante todo el juego tus acciones buenas sumaron puntos de fe que podras usar, acumulaste: " + fe + " de fe");

                while(ganar == false && perder == false) {

                    if (JefeActual.vida <= 0) {
                        IO.print("\n\nLe metiste el ultimo golpe y lo mandaste de regreso al abismo, Ganaste.\n\n");
                        ganar = true;
                    }

                    if (fe < 0) {
                        IO.print("\n\nCaiste en sus tentaciones y perdiste todo tu honor. Ahora tu alma le pertenece.\n\n");
                        perder = true;
                    }

                    if (Jesus.vida <= 0) {
                        IO.print("\n\nNo aguantaste el castigo del infierno. Has muerto.\n\n");
                        perder = true;
                    }

                    if (ganar != true && perder != true) {
                        IO.print("\n\nVida Diablo: " + JefeActual.vida + "\tTu Vida: " + Jesus.vida + "\tTu Fe: " + fe);
                        IO.print("\n\n1. Atacar con " + Jesus.Arma.nombre);
                        IO.print("\n2. Aceptar trato oscuro (Te cura 1/4 de tu vida)");
                        IO.print("\n3. Sacrificar tu sangre (Pierdes 15 de vida pero le haces DAÑO CRÍTICO)");
                        IO.print("\n\nQue haces: ");

                        int accionDiablo = scan.nextInt();
                        scan.nextLine();

                        switch(accionDiablo) {
                            case 1:
                                if (!Jesus.Arma.nombre.equals("")) {
                                    IO.print("\nAtacas al Diablo, " + Jesus.Arma.descripcion);
                                    JefeActual.vida -= Jesus.Arma.ataque;
                                } else {
                                    IO.print("\nNo traes arma, le tiras agua bendita");
                                    JefeActual.vida -= 10;
                                }
                                break;

                            case 2:
                                IO.print("\nEl Diablo se rie. Recuperas vida pero manchas tu alma.");
                                Jesus.vida += Jesus.vidaMax / 4;
                                fe -= 3;
                                break;

                            case 3:
                                IO.print("\nOfreces tu propio dolor como sacrificio. Un rayo divino parte al Diablo");
                                Jesus.vida -= 15;
                                JefeActual.vida -= (Jesus.ataque + Jesus.Arma.ataque) * 3 / 2;
                                fe += 1;
                                break;

                            default:
                                IO.print("\nDudas ante sus mentiras y pierdes el turno.");
                                break;
                        }

                        if (JefeActual.vida > 0 && honor >= 0) {
                            IO.print("\nEl Diablo te lanza fuego infernal directo al pecho.");
                            Jesus.vida -= JefeActual.ataque;
                        }
                    }
                }
                break;

            case "Furia":

                if (redencion == true) {
                    IO.print("Has vuelto a venir... eso solo significa que me has vuelto a decepcionar\nUn rayo de luz te quema y desgarra\n\nTu posibilidad de redencion se ha hecho cenizas... como tu\n\n");
                    perder = true;
                    break;
                }

                Random randKratos = new Random();
                ArrayList<String> TeclasQTE = new ArrayList<String>();
                TeclasQTE.add("a");
                TeclasQTE.add("s");
                TeclasQTE.add("d");
                TeclasQTE.add("f");

                IO.print("\n\n--- " + JefeActual.nombre + " ---");
                IO.print("\nOtro dios en mi lista");
                ReproducirVideo("Call of Yisus\\Call of Yisus\\Cinemáticas\\V-IKratos");

                while(ganar == false && perder == false) {

                    if (JefeActual.vida <= 0) {
                        IO.print("\n\nDerrotas al Fantasma de Esparta. Pero antes de que se vaya decides hacer lo siguiente\n\n");
                        ReproducirVideo("Call of Yisus\\Call of Yisus\\Cinemáticas\\V-FKratos.mp4");
                        ganar = true;
                        honor += 10;
                    }

                    if (Jesus.vida <= 0) {
                        IO.print("\n\nTe salio un circulo rojo encima de la cabeza.\n\n");
                        perder = true;
                    }

                    if (ganar != true && perder != true) {
                        IO.print("\n\nVida Kratos: " + JefeActual.vida + "\tTu Vida: " + Jesus.vida);
                        IO.print("\n\n1. Golpear\t2. Usar tu arma\t3. Rezar\n\nQue haces: ");

                        int accionK = scan.nextInt();
                        scan.nextLine();

                        switch(accionK) {
                            case 1:
                                JefeActual.vida -= Jesus.ataque;
                                break;
                            case 2:
                                if (!Jesus.Arma.nombre.equals("")) {
                                    IO.print("\n" + Jesus.Arma.descripcion);
                                    JefeActual.vida -= Jesus.Arma.ataque;
                                } else {
                                    IO.print("\nNo traes arma, le tiras una piedra");
                                    JefeActual.vida -= 5;
                                }
                                break;
                            case 3:
                                IO.print("\nRezas rapido");
                                Jesus.vida += 30;
                                break;
                            default:
                                IO.print("\nTe quedaste viendo sus cadenas");
                                break;
                        }

                        if (JefeActual.vida > 0) {
                            String boton = TeclasQTE.get(randKratos.nextInt(TeclasQTE.size()));
                            IO.print("\n\n¡KRATOS SE LANZA CON LAS ESPADAS DEL CAOS!");
                            IO.print("\nESCRIBE " + boton + " RAPIDO: ");

                            long inicio = System.currentTimeMillis();
                            String respuestaQTE = scan.nextLine();
                            long fin = System.currentTimeMillis();
                            long tiempoTardado = fin - inicio;

                            if (respuestaQTE.equals(boton) && tiempoTardado <= 2000) {
                                IO.print("\nPARRY PERFECTO, logras desviar sus cadenas");
                            } else if (respuestaQTE.equals(boton) && tiempoTardado > 2000) {
                                IO.print("\nMUY LENTO, te golpean");
                                Jesus.vida -= JefeActual.ataque;
                            } else {
                                IO.print("\nTe equivocaste de boton, te golpea con maestria");
                                Jesus.vida -= JefeActual.ataque;
                            }
                        }
                    }
                }
                break;
        }
    }
}
