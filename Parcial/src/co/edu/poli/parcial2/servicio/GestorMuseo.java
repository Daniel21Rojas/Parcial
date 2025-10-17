package co.edu.poli.parcial2.servicio;

import co.edu.poli.parcial2.model.ObraArte;

public class GestorMuseo {
    private ImplementacionOperacionCRUD crud;

    public GestorMuseo() {
        this.crud = new ImplementacionOperacionCRUD();
    }

    public GestorMuseo(ImplementacionOperacionCRUD impl) {
        this.crud = impl;
    }

    public void create(ObraArte obra) { crud.create(obra); }
    public ObraArte[] readAll() { return crud.readAll(); }
    public ObraArte read(int codigo) { return crud.read(codigo); }
    public boolean update(int codigo, ObraArte nueva) { return crud.update(codigo, nueva); }
    public boolean delete(int codigo) { return crud.delete(codigo); }
    public void guardarArchivo(String ruta) { crud.serializar(ruta); }
    public void cargarDesdeArchivo(String ruta) {
        ImplementacionOperacionCRUD loaded = ImplementacionOperacionCRUD.deserializarDesde(ruta);
        if (loaded != null) this.crud = loaded;
    }
}
