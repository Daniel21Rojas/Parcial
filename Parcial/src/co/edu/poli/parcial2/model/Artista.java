package co.edu.poli.parcial2.model;

import java.io.Serializable;

/**
 * Representa a un artista que crea obras de arte.
 * Contiene información básica como su identificador, nombre y nacionalidad.
 * 
 * Implementa {@link Serializable} para permitir su almacenamiento en archivo.
 * 
 * @author Daniel
 * @version 1.0
 */
public class Artista implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Identificador único del artista */
    private int id;
    /** Nombre completo del artista */
    private String nombre;
    /** Nacionalidad del artista */
    private String nacionalidad;

    /**
     * Crea un nuevo artista con sus datos básicos.
     * 
     * @param id identificador del artista
     * @param nombre nombre del artista
     * @param nacionalidad nacionalidad o país de origen
     */
    public Artista(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }

    /** @return identificador del artista */
    public int getId() { return id; }

    /** @return nombre del artista */
    public String getNombre() { return nombre; }

    /** @return nacionalidad del artista */
    public String getNacionalidad() { return nacionalidad; }

    /**
     * Devuelve una representación textual del artista.
     * @return nombre y nacionalidad entre paréntesis.
     */
    @Override
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }
}
