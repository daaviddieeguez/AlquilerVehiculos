package org.example.view;

import org.example.configuration.MyScanner;
import org.example.model.entity.CredencialesDTO;

import java.util.ArrayList;
import java.util.List;

public class AlquilerView {
    private MyScanner scanner;

    public AlquilerView() {
        this.scanner = MyScanner.getInstance();
    }

    public void mostrar(String text){
        System.out.println(text);
    }

    public CredencialesDTO pedirCredenciales(){
        String usuario = scanner.getString("Introduzca el usuario de la base de datos");
        String password = scanner.getString("Introduzca el password de la base de datos");

        return new CredencialesDTO(usuario, password);
    }

    public void mostrarMenuPrincipal(){
        System.out.println("1. Vaciar todas las tablas");
        System.out.println("2. Rellenar tabla categoría con valores por defecto");
        System.out.println("3. Cargar fichero script (datos.sql)");
        System.out.println("4. Mostrar todos los alquileres actuales.");
        System.out.println("5. Mostrar todos los vehículos por categoría.");
        System.out.println("6. Gestionar alquileres");
        System.out.println("7. Gestionar clientes");
        System.out.println("8. Gestionar vehiculos");
        System.out.println("9. Gestionar categorias");
        System.out.println("0. Salir");
    }

    public List<Object> pedirCategoria(){
        List<Object> lista = new ArrayList<>();
        String categoria = scanner.getString("Introduce la categoría");
        lista.add(categoria);

        return lista;
    }

    public String pedirDatos(String informacion){
        return scanner.getString(informacion);
    }

    public int pedirOpcionMenu(){
        return this.scanner.getInt("Elige una opción:");
    }

    public void mostrarMenuClientes(){
        System.out.println("1. Listar clientes");
        System.out.println("2. Crear cliente");
        System.out.println("3. Eliminar cliente");
        System.out.println("0. Volver al menú principal");
    }

    public void mostrarMenuAlquileres(){
        System.out.println("1. Listar alquileres");
        System.out.println("2. Crear alquiler");
        System.out.println("3. Eliminar alquiler");
        System.out.println("0. Volver al menu principal");
    }

    public void mostrarMenuVehiculos(){
        System.out.println("1. Listar vehiculos");
        System.out.println("2. Crear vehiculo");
        System.out.println("3. Eliminar vehiculo");
        System.out.println("0. Volver al menu principal");
    }

    public void mostrarMenuCategorias(){
        System.out.println("1. Listar categorias");
        System.out.println("2. Crear categoria");
        System.out.println("3. Eliminar categoria");
        System.out.println("0. Volver al menu principal");
    }

    public <T> void listar(List<T> lista){
        for(Object object : lista){
            System.out.println(object);
        }
    }
}
