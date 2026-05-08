package ni.edu.uam.controladores;

import ni.edu.uam.modelos.Producto;
import ni.edu.uam.servicios.CRUDInterface;

import java.util.ArrayList;
import java.util.List;

public abstract class ProductoController implements CRUDInterface {

    private List<Producto> productos= new ArrayList<>();
    @Override
    public void guardar(Producto objeto)
    {
        productos.add(objeto);


    }

    @Override
    public List obtenerTodos() {
        return productos;
    }



    @Override
    public void actualizar(long id, Producto objeto) {
        Producto producto = buscarID(id);

        if(producto!=null){
            producto.setNombre(objeto.getNombre());
        }

    }

    @Override
    public void eliminar(long id)
    {
        Producto producto= buscarID(id);
        if(producto!=null){
            productos.remove(producto);
        }

    }

    @Override
    public Object buscarID(long id) {
        for(Producto producto:productos){
            if(producto.getId()==id){
                return producto;
            }
        }return null;
    }
}
