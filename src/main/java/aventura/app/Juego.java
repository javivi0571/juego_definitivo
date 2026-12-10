package aventura.app;

import java.util.Locale;
import java.util.Scanner;

/**
 * Clase principal del juego "Tu Propia Aventura".
 * Esqueleto para la Misión 1 (UD1-UD3).
 * VUESTRO TRABAJO es rellenar todos los
 */
public class Juego {

    // --- NÚCLEO: Definición de Datos (FASE 1) ---
    // Esta parte os la damos HECHA. Es el "contrato" del núcleo.

    private static String descripcionJuego = "Despiertas con un dolor de cabeza del copón, notas el calor de una hoguera por detrás. " +
            "¡Parece que estás soñando!, no entiendes nada, solo quieres volver a casa y no sabes cómo. " +
            "¿Cómo has llegado ahí? ¿No estabas con tus amigos hace nada?";

    // El mapa de habitaciones.
    // TODO: (Skin) ¡Rellenad esto con vuestras descripciones!
    private static String[] epocas = {
            "PREHISTORIA: Estás en una cueva húmeda, llena de humo y con algunas pinturas rupestres.",  // Posición 0 Prehistoria
            "ANTIGUO EGIPTO: Estás dentro de una cámara de piedra con antorchas y jeroglíficos por todas las paredes.", // Posición 1 Egipto
            "EDAD MEDIA: Estás en el salón de un castillo en ruinas tras la muerte del Rey Bermudo IV.", // Posición 2 Edad Media
            "WHITEROOM: Todo el ruido desaparece. Estás en una habitación completamente blanca y vacía. Parece haber algo extraño en la pared.", // Posición 3 Sala blanca

            // Borra las habitaciones y escribe las tuyas
    };

    // Los objetos que hay en cada habitación.
    // TODO: (Skin) Rellenad esto con vuestros objetos
    private static String[][] objetosMapa = {
            {"Troglodita", "Carne", "Fogata", "Portal 1"},           // Objetos en Habitación 0 Prehistoria
            {"Momia", "Sarcófago", "Escarabajo Dorado", "Portal 1", "Portal 2"},           // Objetos en Habitación 1 Egipto
            {"Cofre", "Reloj", "Engranaje", "Portal 2", "Portal 3"},      // Objetos en Habitación 2 Edad Media
            {"Hueco de 3 piezas", "Portal 3", "Botón EXIT"},      // Objetos en Habitación 3 Sala blanca
    };

    // El inventario del jugador. Tamaño fijo.
    private static String[] inventario = new String[5];

    // Variable que guarda la posición actual del jugador
    private static int habitacionActual = 0; // Empezamos en la primera habitación

    // --- FIN DE LA DEFINICIÓN DE DATOS ---


    public static void main(String[] args) {
        // Puedes utilizar la clase MiEntradaSalida, que viviría en el paquete io
        Scanner scanner = new Scanner(System.in);
        boolean jugando = true;

        System.out.println("¡Bienvenido a 'TU PROPIA AVENTURA'!");
        System.out.println("------------------------------------------");
        int capacidadInventario = inventario.length;

        // TODO 1a: Muestra la descripción general del juego

        System.out.println(descripcionJuego);

        // TODO 1b: Muestra la descripción de la primera habitación
        // Pista: System.out.println(habitaciones[...]);
        System.out.println();
        System.out.println(epocas[habitacionActual]);


        // TODO 2: Iniciar el bucle principal del juego (game loop)
        while (jugando) {

            // TODO 3: Leer el comando del usuario por teclado
            String comando = scanner.nextLine();
            //String comando = ...;

            /*
            TODO 4: Crear un 'switch' o una estructura 'if-else if'
             para procesar el 'comando' del usuario.
             Debe gestionar como mínimo: "ayuda", "mirar", "inventario",
             "ir derecha", "ir izquierda", "coger [objeto]" y "salir".
             */

            switch (comando) {
                case "A":
                case "a":
                    System.out.println("COMANDOS PARA EJECUTAR");
                    System.out.println("==============================================");
                    System.out.println("M: Mirar la zona");
                    System.out.println("I: Mostrar Inventario");
                    System.out.println("C: Coger Objeto");
                    System.out.println("R: Siguiente época");
                    System.out.println("L: Época anterior");
                    System.out.println("S: Salir del juego");
                    System.out.println("==============================================");

                    break;

                case "M":
                case "m":
                    System.out.println("Aquí puedes ver:");
                    System.out.println("===============================================================================");

                    for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {

                        if (objetosMapa[habitacionActual][i] != null){
                            System.out.print(objetosMapa[habitacionActual][i] + "   ");
                        }
                    }
                    System.out.println();
                    System.out.println("===============================================================================");

                    break;

                case "I":
                case "i":

                    boolean inventarioVacio = true;

                    for (int i = 0; i < inventario.length; i++) {
                        if (inventario[i] != null) {
                            inventarioVacio = false;
                            System.out.println(inventario[i]);
                        }
                    }

                    if (inventarioVacio) {
                        System.out.println("El inventario está vacío");
                    }
                    break;

                case "C":
                case "c":
                    boolean existenObjetos = false;
                    for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                        if (objetosMapa[habitacionActual][i] != null) {
                            existenObjetos = true;
                        }
                    }

                    if (existenObjetos) {

                        if (capacidadInventario == 0) {
                            System.out.println("El inventario esta lleno");
                            break;
                        }

                        System.out.println("Que objeto deseas coger?");

                        System.out.println("==============================================");

                        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {
                            if (objetosMapa[habitacionActual][i] != null){
                                System.out.println(objetosMapa[habitacionActual][i]);
                            }
                        }

                        System.out.println("==============================================");

                        String objeto = scanner.nextLine();
                        boolean hayObjetoAqui = false;

                        for (int i = 0; i < objetosMapa[habitacionActual].length; i++) {

                            if (objeto.equalsIgnoreCase(objetosMapa[habitacionActual][i])) {

                                hayObjetoAqui = true;

                                for (int j = 0; j < inventario.length; j++) {

                                    if (inventario[j] == null) {
                                        inventario[j] = objeto;
                                        System.out.println("Se ha añadido a tu inventario");
                                        capacidadInventario--;
                                        objetosMapa[habitacionActual][i] = null;
                                        break;
                                    }

                                }
                            }
                        }

                        if (!hayObjetoAqui) {
                            System.out.println("Eso no esta en esta aquí");
                        }

                    } else {
                        System.out.println("No hay objetos que coger");
                    }
                    break;

                case "R":
                case "r":
                    if (habitacionActual < epocas.length - 1) {
                        habitacionActual++;
                        System.out.println(epocas[habitacionActual]);
                    } else {
                        System.out.println("Escuchas el murmullo de la gente y vuelve el sonido amortiguado de la música. Despiertas de rodillas en el suelo sucio de un baño, abrazado al váter y vomitando.");
                        System.out.println("A veces es mejor vivir en un juego, allí si puedes volver atrás.");
                        System.out.println("¡Has completado la misión!");
                        jugando = false;
                    }
                    break;

                case "L":
                case "l":
                    if (habitacionActual > 0) {
                        habitacionActual--;
                        System.out.println(epocas[habitacionActual]);
                    } else {
                        System.out.println("No puedes retroceder más");
                    }
                    break;

                case "S":
                case "s":
                    char confirmar;
                    do{
                        System.out.println("¿Está seguro que desea salir? [y/n]");
                        confirmar = scanner.nextLine().toLowerCase().charAt(0);
                    }while (confirmar != 'y' && confirmar != 'n');
                    if (confirmar == 'y'){
                        jugando = false;
                    } else {
                        System.out.println("Sigamos jugando");
                    }
                    break;
            }
            if (!comando.equals("a") && !comando.equals("A") && !comando.equals("m") && !comando.equals("M") && !comando.equals("i") && !comando.equals("I") && !comando.equals("l") && !comando.equals("L") && !comando.equals("r") && !comando.equals("R") && !comando.equals("s") && !comando.equals("S") && !comando.equals("c") && !comando.equals("C")) {
                System.out.println("Si necesitas ayuda pulsa A");
            }
        }

        System.out.println("¡Gracias por jugar!");
        scanner.close();
    }

    /*
    (Opcional - Buenas Prácticas)
    Si el 'switch' se vuelve muy grande, podéis crear métodos privados
    para organizar el código, por ejemplo:
    private static void procesarComandoCoger(String comando) { ... }
    private static void mostrarInfoHabitacion() { ... }
    */
}