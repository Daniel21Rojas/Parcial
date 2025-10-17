package co.edu.poli.parcial2.model;

public class Pintura extends ObraArte {
    private String tecnica;

    public Pintura(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista, String tecnica) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.tecnica = tecnica;
    }

    public String getTecnica() { return tecnica; }
    public void setTecnica(String tecnica) { this.tecnica = tecnica; }

    @Override
    public void mostrarDetalle() {
        System.out.println("Pintura: " + getTitulo() + " (" + getFechaCreacion() + "), Técnica: " + tecnica +
                ", Artista: " + getArtista().getNombre());
    }
}
