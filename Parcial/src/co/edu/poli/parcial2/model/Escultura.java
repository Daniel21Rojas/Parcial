package co.edu.poli.parcial2.model;

public class Escultura extends ObraArte {
    private static final long serialVersionUID = 1L;
    private String material;

    public Escultura(int codigo, String titulo, String fechaCreacion, String dimensiones, Artista artista, String material) {
        super(codigo, titulo, fechaCreacion, dimensiones, artista);
        this.material = material;
    }

    public String getMaterial() { return material; }
    public void setMaterial(String m) { this.material = m; }

    @Override
    public void mostrarDetalle() {
        System.out.println("🗿 Escultura {codigo=" + getCodigo() + ", titulo=" + getTitulo() +
                ", fecha=" + getFechaCreacion() + ", dim=" + getDimensiones() +
                ", material=" + material + ", artista=" + getArtista() + "}");
    }
}
