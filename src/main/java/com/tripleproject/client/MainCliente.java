package com.tripleproject.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

/**
 * Cliente interactivo por consola en Java estándar (Java 11+)
 * Utiliza java.net.http.HttpClient para hacer peticiones HTTP a la API REST.
 * Gestiona tanto Autores como Libros.
 */
public class MainCliente {

    private static final String BASE_URL_AUTORES = "http://localhost:12345/api/autores";
    private static final String BASE_URL_LIBROS = "http://localhost:12345/api/libros";
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        System.out.println("======================================");
        System.out.println("  CLIENTE API REST - TRIPLE PROJECT   ");
        System.out.println("======================================");

        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestionar Autores");
            System.out.println("2. Gestionar Libros");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    menuAutores(scanner);
                    break;
                case "2":
                    menuLibros(scanner);
                    break;
                case "3":
                    System.out.println("Saliendo del cliente...");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida en menú principal.");
            }
        }

        scanner.close();
    }

    // ==========================================
    // MENÚ Y LÓGICA DE AUTORES
    // ==========================================

    private static void menuAutores(Scanner scanner) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- GESTIÓN DE AUTORES ---");
            System.out.println("1. Listar todos los autores (GET)");
            System.out.println("2. Obtener autor por ID (GET)");
            System.out.println("3. Crear nuevo autor (POST)");
            System.out.println("4. Actualizar autor (PUT)");
            System.out.println("5. Eliminar autor (DELETE)");
            System.out.println("6. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            try {
                switch (opcion) {
                    case "1":
                        listar(BASE_URL_AUTORES);
                        break;
                    case "2":
                        obtenerPorId(scanner, BASE_URL_AUTORES, "Autor");
                        break;
                    case "3":
                        crearAutor(scanner);
                        break;
                    case "4":
                        actualizarAutor(scanner);
                        break;
                    case "5":
                        eliminar(scanner, BASE_URL_AUTORES, "Autor");
                        break;
                    case "6":
                        volver = true;
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error de comunicación: " + e.getMessage());
            }
        }
    }

    private static void crearAutor(Scanner scanner) throws Exception {
        System.out.print("Nombre del autor: ");
        String nombre = scanner.nextLine();
        System.out.print("Nacionalidad del autor: ");
        String nacionalidad = scanner.nextLine();

        String jsonPayload = String.format("{\"nombre\":\"%s\",\"nacionalidad\":\"%s\"}", nombre, nacionalidad);
        enviarPost(BASE_URL_AUTORES, jsonPayload, "Autor creado");
    }

    private static void actualizarAutor(Scanner scanner) throws Exception {
        System.out.print("ID del autor a actualizar: ");
        String id = scanner.nextLine();
        System.out.print("NUEVO nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("NUEVA nacionalidad: ");
        String nacionalidad = scanner.nextLine();

        String jsonPayload = String.format("{\"nombre\":\"%s\",\"nacionalidad\":\"%s\"}", nombre, nacionalidad);
        enviarPut(BASE_URL_AUTORES + "/" + id, jsonPayload, "Autor actualizado");
    }

    // ==========================================
    // MENÚ Y LÓGICA DE LIBROS
    // ==========================================

    private static void menuLibros(Scanner scanner) {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- GESTIÓN DE LIBROS ---");
            System.out.println("1. Listar todos los libros (GET)");
            System.out.println("2. Obtener libro por ID (GET)");
            System.out.println("3. Crear nuevo libro asociado a un Autor (POST)");
            System.out.println("4. Actualizar libro (PUT)");
            System.out.println("5. Eliminar libro (DELETE)");
            System.out.println("6. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");

            String opcion = scanner.nextLine();

            try {
                switch (opcion) {
                    case "1":
                        listar(BASE_URL_LIBROS);
                        break;
                    case "2":
                        obtenerPorId(scanner, BASE_URL_LIBROS, "Libro");
                        break;
                    case "3":
                        crearLibro(scanner);
                        break;
                    case "4":
                        actualizarLibro(scanner);
                        break;
                    case "5":
                        eliminar(scanner, BASE_URL_LIBROS, "Libro");
                        break;
                    case "6":
                        volver = true;
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error de comunicación: " + e.getMessage());
            }
        }
    }

    private static void crearLibro(Scanner scanner) throws Exception {
        System.out.print("ID del Autor al que pertenece el libro: ");
        String autorId = scanner.nextLine();
        System.out.print("Título del libro: ");
        String titulo = scanner.nextLine();
        System.out.print("Año de publicación: ");
        String anio = scanner.nextLine();

        // El endpoint API en LibroController es POST /api/libros/autor/{autorId}
        String urlCreacion = BASE_URL_LIBROS + "/autor/" + autorId;
        String jsonPayload = String.format("{\"titulo\":\"%s\",\"anioPublicacion\":%s}", titulo, anio);

        enviarPost(urlCreacion, jsonPayload, "Libro creado y asociado al Autor " + autorId);
    }

    private static void actualizarLibro(Scanner scanner) throws Exception {
        System.out.print("ID del libro a actualizar: ");
        String id = scanner.nextLine();
        System.out.print("NUEVO título: ");
        String titulo = scanner.nextLine();
        System.out.print("NUEVO año de publicación: ");
        String anio = scanner.nextLine();

        String jsonPayload = String.format("{\"titulo\":\"%s\",\"anioPublicacion\":%s}", titulo, anio);
        enviarPut(BASE_URL_LIBROS + "/" + id, jsonPayload, "Libro actualizado");
    }

    // ==========================================
    // MÉTODOS HTTP GENÉRICOS DE AYUDA
    // ==========================================

    private static void listar(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        imprimirRespuesta(response);
    }

    private static void obtenerPorId(Scanner scanner, String baseUrl, String entidadDesc) throws Exception {
        System.out.print("Ingrese el ID del " + entidadDesc + ": ");
        String id = scanner.nextLine();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/" + id)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        imprimirRespuesta(response);
    }

    private static void eliminar(Scanner scanner, String baseUrl, String entidadDesc) throws Exception {
        System.out.print("Ingrese el ID del " + entidadDesc + " a eliminar: ");
        String id = scanner.nextLine();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/" + id)).DELETE().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("\n[RESPUESTA SERVER - Código " + response.statusCode() + "]");
        if (response.statusCode() == 204)
            System.out.println(entidadDesc + " eliminado correctamente.");
        else
            System.out.println("No se pudo eliminar (Puede que no exista).");
    }

    private static void enviarPost(String url, String jsonPayload, String msjExito) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("\n[RESPUESTA SERVER - Código " + response.statusCode() + "]");
        if (response.statusCode() == 201)
            System.out.println(msjExito + ":\n" + response.body());
        else
            System.out.println("Error en POST: " + response.body());
    }

    private static void enviarPut(String url, String jsonPayload, String msjExito) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("\n[RESPUESTA SERVER - Código " + response.statusCode() + "]");
        if (response.statusCode() == 200)
            System.out.println(msjExito + ":\n" + response.body());
        else
            System.out.println("Error en PUT: " + response.body());
    }

    private static void imprimirRespuesta(HttpResponse<String> response) {
        System.out.println("\n[RESPUESTA SERVER - Código " + response.statusCode() + "]");
        if (response.statusCode() == 404)
            System.out.println("Recurso no encontrado (404).");
        else
            System.out.println(response.body());
    }
}
