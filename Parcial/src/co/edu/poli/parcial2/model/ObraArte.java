package co.edu.poli.parcial2.model;

import java.io.Serializable;

public abstract class ObraArte implements Serializable {
    private static final long serialVersionUID = 1L;
    private int codigo;
    private String titulo;
    private String fechaCreacion;
    private String dimensiones;
    private Artista artista;

    public ObraArte(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.fechaCreacion = fechaCreacion;
        this.dimensiones = dimensiones;
        this.artista = artista;
    }

    public int getCodigo() { return codigo; }
    public String getTitulo() { return titulo; }
    public String getFechaCreacion() { return fechaCreacion; }
    public String getDimensiones() { return dimensiones; }
    public Artista getArtista() { return artista; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setFechaCreacion(String fecha) { this.fechaCreacion = fecha; }
    public void setDimensiones(String d) { this.dimensiones = d; }
    public void setArtista(Artista artista) { this.artista = artista; }

    public abstract void mostrarDetalle();
}
