package co.edu.poli.parcial2.vista;

import co.edu.poli.parcial2.model.*;
import co.edu.poli.parcial2.servicio.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorMuseo gestor = new GestorMuseo();

        // (1) Artistas predefinidos
        Artista artista1 = new Artista(1, "Fernando Botero", "Colombia");
        Artista artista2 = new Artista(2, "Auguste Rodin", "Francia");
        // Puedes usar siempre artista1 por requisito: "obviar creación por menú"
        Artista artistaPorDefecto = artista1;

        final String ARCHIVO = "obras_museo.dat";

        int opcion;
        do {
            System.out.println("\n===== MENÚ MUSEO (1..8) =====");
            System.out.println("1. Crear Pintura");
            System.out.println("2. Crear Escultura");
            System.out.println("3. Listar todas las obras");
            System.out.println("4. Listar obra por código");
            System.out.println("5. Modificar obra ");
            System.out.println("6. Eliminar obra ");
            System.out.println("7. Guardar en archivo");
            System.out.println("8. Cargar desde archivo");
            System.out.println("9. Salir");
            System.out.print("Elige opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> { // Crear Pintura
                    System.out.print("Código (int): "); int cod = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String titulo = sc.nextLine();
                    System.out.print("Fecha creación: "); String fecha = sc.nextLine();
                    System.out.print("Dimensiones: "); String dim = sc.nextLine();
                    System.out.print("Técnica: "); String tecnica = sc.nextLine();
                    gestor.create(new Pintura(cod, titulo, fecha, dim, artistaPorDefecto, tecnica));
                    System.out.println("✅ Pintura creada.");
                }
                case 2 -> { // Crear Escultura
                    System.out.print("Código (int): "); int cod = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String titulo = sc.nextLine();
                    System.out.print("Fecha creación: "); String fecha = sc.nextLine();
                    System.out.print("Dimensiones: "); String dim = sc.nextLine();
                    System.out.print("Material: "); String material = sc.nextLine();
                    gestor.create(new Escultura(cod, titulo, fecha, dim, artistaPorDefecto, material));
                    System.out.println("✅ Escultura creada.");
                }
                case 3 -> { // Listar todas
                    ObraArte[] todas = gestor.readAll();
                    if (todas == null || todas.length == 0) System.out.println("📭 No hay obras.");
                    else {
                        System.out.println("--- OBRAS EN MUSEO ---");
                        for (ObraArte o : todas) o.mostrarDetalle();
                    }
                }
                case 4 -> { // Listar por código
                    System.out.print("Código a buscar: "); int codB = sc.nextInt(); sc.nextLine();
                    ObraArte o = gestor.read(codB);
                    if (o == null) System.out.println("⚠ No encontrada.");
                    else o.mostrarDetalle();
                }
                case 5 -> { // Modificar (aquí sólo el título como ejemplo)
                    System.out.print("Código obra a modificar: "); int codM = sc.nextInt(); sc.nextLine();
                    ObraArte ex = gestor.read(codM);
                    if (ex == null) { System.out.println("⚠ No encontrada."); break; }
                    System.out.print("Nuevo título: "); String nuevo = sc.nextLine();
                    ex.setTitulo(nuevo);
                    boolean ok = gestor.update(codM, ex);
                    System.out.println(ok ? "✅ Actualizada." : "❌ Falló actualización.");
                }
                case 6 -> { // Eliminar
                    System.out.print("Código a eliminar: "); int codD = sc.nextInt(); sc.nextLine();
                    boolean borrado = gestor.delete(codD);
                    System.out.println(borrado ? "✅ Eliminada." : "⚠ No encontrada.");
                }
                case 7 -> { // Guardar
                    gestor.guardarArchivo(ARCHIVO);
                }
                case 8 -> { // Cargar
                    gestor.cargarDesdeArchivo(ARCHIVO);
                }
                case 9 -> {
                    System.out.println("👋 Saliendo.");
                }
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 9);

        sc.close();
    }
}
