package co.edu.poli.parcial2.servicio;

import co.edu.poli.parcial2.model.ObraArte;

public interface OperacionCRUD {
    void create(ObraArte obra);
    ObraArte[] readAll();
    ObraArte read(int codigo);
    boolean update(int codigo, ObraArte nueva);
    boolean delete(int codigo);
}
