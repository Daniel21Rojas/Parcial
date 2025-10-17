package co.edu.poli.parcial2.servicio;

import co.edu.poli.parcial2.model.ObraArte;

import java.io.*;

public class ImplementacionOperacionCRUD implements OperacionCRUD, Serializable {
    private static final long serialVersionUID = 1L;

    private ObraArte[] obras;
    private int contador;

    public ImplementacionOperacionCRUD() {
        this.obras = new ObraArte[10]; // tamaño inicial
        this.contador = 0;
    }

    // inserta en primer null de izquierda a derecha; si no hay espacio, agranda el arreglo
    @Override
    public void create(ObraArte obra) {
        // buscar primer null
        for (int i = 0; i < obras.length; i++) {
            if (obras[i] == null) {
                obras[i] = obra;
                if (i >= contador) contador = i + 1;
                return;
            }
        }
        // si no hay espacio, duplicar tamaño (todavía uso arrays estáticos)
        ObraArte[] nuevo = new ObraArte[obras.length * 2];
        for (int i = 0; i < obras.length; i++) nuevo[i] = obras[i];
        nuevo[obras.length] = obra;
        contador = obras.length + 1;
        obras = nuevo;
    }

    @Override
    public ObraArte[] readAll() {
        // retornar copia con sólo los no-null (para facilitar listados)
        ObraArte[] copia = new ObraArte[contador];
        int k = 0;
        for (int i = 0; i < obras.length && k < copia.length; i++) {
            if (obras[i] != null) {
                copia[k++] = obras[i];
            }
        }
        return copia;
    }

    @Override
    public ObraArte read(int codigo) {
        for (int i = 0; i < obras.length; i++) {
            if (obras[i] != null && obras[i].getCodigo() == codigo) return obras[i];
        }
        return null;
    }

    @Override
    public boolean update(int codigo, ObraArte nueva) {
        for (int i = 0; i < obras.length; i++) {
            if (obras[i] != null && obras[i].getCodigo() == codigo) {
                obras[i] = nueva;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(int codigo) {
        for (int i = 0; i < obras.length; i++) {
            if (obras[i] != null && obras[i].getCodigo() == codigo) {
                // eliminar y desplazar izquierda
                for (int j = i; j < obras.length - 1; j++) obras[j] = obras[j + 1];
                obras[obras.length - 1] = null;
                // recalcular contador
                int c = 0;
                for (int t = 0; t < obras.length; t++) if (obras[t] != null) c++;
                contador = c;
                return true;
            }
        }
        return false;
    }

    // serializar todo el objeto ImplementacionOperacionCRUD (incluye arreglo)
    public void serializar(String rutaArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(this);
            System.out.println("✅ Archivo guardado: " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("❌ Error guardando archivo: " + e.getMessage());
        }
    }

    // deserializar y devolver una instancia (método estático de utilidad)
    public static ImplementacionOperacionCRUD deserializarDesde(String rutaArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            Object obj = ois.readObject();
            if (obj instanceof ImplementacionOperacionCRUD) {
                System.out.println("📂 Archivo cargado: " + rutaArchivo);
                return (ImplementacionOperacionCRUD) obj;
            } else {
                System.out.println("❌ Archivo no contiene datos esperados.");
            }
        } catch (FileNotFoundException fnf) {
            System.out.println("⚠ Archivo no encontrado: " + rutaArchivo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("❌ Error cargando archivo: " + e.getMessage());
        }
        return null;
    }
}



