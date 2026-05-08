package ni.edu.uam.servicios;

import java.util.List;

public interface CRUDInterface<T>
{
    public void guardar(T objeto);
    public List<T> obtenerTodos();
    public void actualizar(long id, T objeto);
    public void eliminar(long id);
    public T buscarID(long id);
}
