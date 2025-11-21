package main;

import java.util.*;

public class TraductorEspIng {
    public static void main(String[] args) {
        // Diccionario de palabras
        Map<String, String> diccionario = new HashMap<>();
        diccionario.put("hola", "hello");
        diccionario.put("adiós", "goodbye");
        diccionario.put("gracias", "thank you");
        diccionario.put("por favor", "please");
        diccionario.put("sí", "yes");
        diccionario.put("no", "no");
        diccionario.put("casa", "house");
        diccionario.put("perro", "dog");
        diccionario.put("gato", "cat");
        diccionario.put("libro", "book");
        diccionario.put("agua", "water");
        diccionario.put("comida", "food");
        diccionario.put("amigo", "friend");
        diccionario.put("familia", "family");
        diccionario.put("trabajo", "work");
        diccionario.put("escuela", "school");
        diccionario.put("ciudad", "city");
        diccionario.put("país", "country");
        diccionario.put("tiempo", "time");
        diccionario.put("dinero", "money");

        // Convertir las claves (palabras en español) a una lista
        List<String> palabrasEsp = new ArrayList<>(diccionario.keySet());

        // Seleccionar 5 palabras al azar sin repetición
        Collections.shuffle(palabrasEsp);
        List<String> seleccionadas = palabrasEsp.subList(0, 5);

        // Leer entrada del usuario
        Scanner scanner = new Scanner(System.in);
        int correctas = 0;
        int incorrectas = 0;

        System.out.println("=== Traductor Español-Inglés ===");
        System.out.println("Traduce las siguientes 5 palabras al inglés:\n");

        for (String palabraEsp : seleccionadas) {
            String traduccionCorrecta = diccionario.get(palabraEsp);
            System.out.print("Traduce '" + palabraEsp + "': ");
            String respuestaUsuario = scanner.nextLine().trim().toLowerCase();

            // Comparar ignorando mayúsculas/minúsculas y espacios extra
            if (respuestaUsuario.equalsIgnoreCase(traduccionCorrecta)) {
                System.out.println("¡Correcto!\n");
                correctas++;
            } else {
                System.out.println("Incorrecto. La respuesta correcta es: " + traduccionCorrecta + "\n");
                incorrectas++;
            }
        }

        // Mostrar resultados finales
        System.out.println("=== Resultados ===");
        System.out.println("Respuestas correctas: " + correctas);
        System.out.println("Respuestas incorrectas: " + incorrectas);

        scanner.close();
    }
}