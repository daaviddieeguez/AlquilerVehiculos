package org.example.controller;

import org.example.configuration.ConexionMariaDB;
import org.example.configuration.Configuracion;
import org.example.model.dao.impl.*;
import org.example.model.entity.*;
import org.example.view.AlquilerView;

import java.sql.Connection;
import java.util.List;

public class TestAlquiler {
    private Connection connection;
    private GeneralDAOImpl generalDAO;
    private AlquilerDAOImpl alquilerDAOTemporal;
    private ClienteDAOImpl clienteDAO;
    private VehiculoDAOImpl vehiculoDAO;
    private CategoriaVehiculoDAOImpl categoriaVehiculoDAO;
    private AlquilerView alquilerView;

    public TestAlquiler() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
        this.generalDAO = new GeneralDAOImpl();
        this.alquilerDAOTemporal = new AlquilerDAOImpl();
        this.clienteDAO = new ClienteDAOImpl();
        this.categoriaVehiculoDAO = new CategoriaVehiculoDAOImpl();
        this.vehiculoDAO = new VehiculoDAOImpl();
        this.alquilerView = new AlquilerView();

    }

    public static void main(String[] args) {
        TestAlquiler app = new TestAlquiler();
        Configuracion config = Configuracion.getInstance();
        String usuarioEsperado = config.getUser();
        String passwordEsperado = config.getPassword();

        CredencialesDTO credencialesDTO;
        do{
            credencialesDTO = app.alquilerView.pedirCredenciales();
            if(!credencialesDTO.getUsuario().equals(usuarioEsperado) || !credencialesDTO.getPassword().equals(passwordEsperado)){
                app.alquilerView.mostrar("Credenciales incorrectas. Vuelva a intentarlo.");
            }
        }while (!credencialesDTO.getUsuario().equals(usuarioEsperado) || !credencialesDTO.getPassword().equals(passwordEsperado));


        app.ejecutarBucleMenu();
    }

    public void ejecutarBucleMenu() {
        int opcion;
        do {
            alquilerView.mostrarMenuPrincipal();
            opcion = alquilerView.pedirOpcionMenu();
            switch (opcion) {
                case 0 -> alquilerView.mostrar("¡Adiós!");
                case 1 -> {
                    generalDAO.vaciarTablas();
                    alquilerView.mostrar("Todas las tablas vacias");
                }
                case 2 -> {
                    generalDAO.defaultCategorias();
                    alquilerView.mostrar("Tabla categoria rellena con valores por defecto");
                }
                case 3 -> {
                    generalDAO.ejecutarScript("datos.sql");
                    alquilerView.mostrar("Script ejecutado");
                }
                case 4 -> mostrarAlquileres("""
                        SELECT cliente.nombre, apellidos, marca, modelo, matricula, categoria_vehiculo.nombre, fechaContrato
                        FROM alquiler
                        JOIN vehiculo ON alquiler.idVehiculo = vehiculo.id
                        JOIN cliente ON alquiler.idCliente = cliente.id
                        JOIN categoria_vehiculo ON vehiculo.categoria = categoria_vehiculo.id
                        WHERE fechaContrato >= CURRENT_DATE
                        ORDER BY marca;
                        """);
                case 5 -> mostrarCategoria("""
                        SELECT vehiculo.marca, vehiculo.modelo, vehiculo.matricula
                        FROM vehiculo
                        JOIN categoria_vehiculo ON vehiculo.categoria = categoria_vehiculo.id
                        WHERE categoria_vehiculo.nombre = ?;
                        """);
                case 6 -> {
                    int opcionSubmenu;
                    do {
                        alquilerView.mostrarMenuAlquileres();
                        opcionSubmenu = alquilerView.pedirOpcionMenu();
                        switch (opcionSubmenu) {
                            case 0 -> alquilerView.mostrar("Volviste al menú principal");
                            case 1 -> {
                                listarAlquileres();
                            }
                            case 2 -> {
                                crearAlquiler();
                            }
                            case 3 -> {
                                eliminarAlquiler();
                            }
                        }
                    }while(opcionSubmenu != 0);
                }
                case 7 -> {
                    int opcionSubmenu;
                    do {
                        alquilerView.mostrarMenuClientes();
                        opcionSubmenu = alquilerView.pedirOpcionMenu();
                        switch (opcionSubmenu) {
                            case 0 -> alquilerView.mostrar("Volviste al menú principal");
                            case 1 -> {
                                listarClientes();
                            }
                            case 2 -> {
                                crearCliente();
                            }
                            case 3 -> {
                                eliminarCliente();
                            }
                        }
                    }while(opcionSubmenu != 0);
                }
                case 8 -> {
                    int opcionSubmenu;
                    do {
                        alquilerView.mostrarMenuVehiculos();
                        opcionSubmenu = alquilerView.pedirOpcionMenu();
                        switch (opcionSubmenu) {
                            case 0 -> alquilerView.mostrar("Volviste al menú principal");
                            case 1 -> {
                                listarVehiculos();
                            }
                            case 2 -> {
                                crearVehiculo();
                            }
                            case 3 -> {
                                eliminarVehiculo();
                            }
                        }
                    }while(opcionSubmenu != 0);
                }
                case 9 -> {
                    int opcionSubmenu;
                    do {
                        alquilerView.mostrarMenuCategorias();
                        opcionSubmenu = alquilerView.pedirOpcionMenu();
                        switch (opcionSubmenu) {
                            case 0 -> alquilerView.mostrar("Volviste al menú principal");
                            case 1 -> {
                                listarCategorias();
                            }
                            case 2 -> {
                                crearCategoria();
                            }
                            case 3 -> {
                                eliminarCategoria();
                            }
                        }
                    }while(opcionSubmenu != 0);
                }
                case 10 -> {
                    alquilerView.mostrar("Alquileres: ");
                    listarAlquileres();
                    alquilerView.mostrar("Clientes: ");
                    listarClientes();
                    alquilerView.mostrar("Vehiculos: ");
                    listarVehiculos();
                    alquilerView.mostrar("Categorias: ");
                    listarCategorias();
                }
                default -> alquilerView.mostrar("Opción no válida. Ingrese un número entre 0 y 10.");
            }
        } while (opcion != 0);
    }

    private void eliminarAlquiler() {
        if(listarAlquileres()){
            alquilerView.mostrar("Introduce el id del alquiler a eliminar");
            int idAlquiler = alquilerView.pedirOpcionMenu();
            if(alquilerDAOTemporal.deleteAlquiler(idAlquiler)){
                alquilerView.mostrar("El alquiler se ha eliminado");
            }else{
                alquilerView.mostrar("No se pudo eliminar el alquiler");
            }
        }
    }

    private void crearAlquiler() {
        int idCliente = -1;
        int idVehiculo = -1;
        if(listarClientes()){
            idCliente = alquilerView.pedirOpcionMenu();
        }else{
            alquilerView.mostrar("Tienes que crear antes un cliente");
        }
        if(listarVehiculos()){
            idVehiculo = alquilerView.pedirOpcionMenu();
        }else{
            alquilerView.mostrar("Tienes que crear antes un vehiculo");
        }
        if(listarClientes() && listarVehiculos()){
            AlquilerDTO alquiler = new AlquilerDTO(idVehiculo, idCliente);
            if(alquilerDAOTemporal.addAlquiler(alquiler)){
                alquilerView.mostrar("El alquiler se ha añadido correctamente");
            }else{
                alquilerView.mostrar("No se pudo añadir el alquiler");
            }
        }
    }

    private void eliminarCliente() {
        if(listarClientes()){
            alquilerView.mostrar("Introduce el Id del cliente a eliminar");
            int idCliente = alquilerView.pedirOpcionMenu();
            if(clienteDAO.deleteCliente(idCliente)){
                alquilerView.mostrar("El cliente se ha eliminado correctamente");
            }else{
                alquilerView.mostrar("No se pudo eliminar el cliente");
            }
        }
    }

    private void eliminarVehiculo() {
        List<VehiculoDTO> listaVehiculos = vehiculoDAO.getAllVehiculos();
        if(listarVehiculos()){
            alquilerView.mostrar("Introduce el id del vehiculo a eliminar");
            int idVehiculo = alquilerView.pedirOpcionMenu();
            if(vehiculoDAO.deleteVehiculo(idVehiculo)){
                alquilerView.mostrar("El vehiculo se ha eliminado correctamente");
            }else{
                alquilerView.mostrar("No se pudo eliminar el vehiculo");
            }
        }
    }

    private void crearVehiculo() {
        int idCategoria = -1;
        if(listarCategorias()){
            idCategoria = alquilerView.pedirOpcionMenu();
        }else{
            alquilerView.mostrar("Tienes que crear antes una categoria");
        }
        if(listarCategorias()){
            String marca = alquilerView.pedirDatos("Introduce la marca del vehiculo");
            String modelo = alquilerView.pedirDatos("Introduce la modelo del vehiculo");
            String matricula = alquilerView.pedirDatos("Introduce la matricula del vehiculo");
            VehiculoDTO vehiculo = new VehiculoDTO(marca, modelo, matricula, idCategoria);
            if(vehiculoDAO.addVehiculo(vehiculo)){
                alquilerView.mostrar("El vehiculo se ha añadido correctamente");
            }else{
                alquilerView.mostrar("No se pudo añadir el vehiculo");
            }
        }
    }

    private void crearCategoria() {
        String nombre = alquilerView.pedirDatos("Introduce el nombre");
        CategoriaVehiculoDTO categoria = new CategoriaVehiculoDTO(nombre);
        if(categoriaVehiculoDAO.addCategoriaVehiculo(categoria)){
            alquilerView.mostrar("La categoria se ha añadido correctamente");
        }else{
            alquilerView.mostrar("No se pudo añadir la categoria");
        }
    }

    private void eliminarCategoria() {
        if(listarCategorias()){
            alquilerView.mostrar("Introduce el id de la categoria a eliminar");
            int idCategoria = alquilerView.pedirOpcionMenu();
            if(categoriaVehiculoDAO.deleteCategoriaVehiculo(idCategoria)){
                alquilerView.mostrar("La categoria se ha eliminado correctamente");
            }else{
                alquilerView.mostrar("No se pudo eliminar la categoria");
            }
        }
    }

    private boolean listarCategorias() {
        boolean hayCategorias = false;
        List<CategoriaVehiculoDTO> listaCategorias = categoriaVehiculoDAO.getAllCategoriaVehiculo();

        if(!listaCategorias.isEmpty()){
            alquilerView.listar(listaCategorias);
            hayCategorias = true;
        }else{
            alquilerView.mostrar("La tabla categorias esta vacia");
        }

        return hayCategorias;
    }

    private boolean listarAlquileres() {
        boolean hayAlquileres = false;
        List<AlquilerDTO> listaAlquileres = alquilerDAOTemporal.getAllAlquileres();

        if(!listaAlquileres.isEmpty()){
            alquilerView.listar(listaAlquileres);
            hayAlquileres = true;
        }else{
            alquilerView.mostrar("La tabla alquileres esta vacía");
        }

        return hayAlquileres;
    }

    private boolean listarVehiculos() {
        boolean hayVehiculos = false;
        List<VehiculoDTO> listaVehiculos = vehiculoDAO.getAllVehiculos();

        if(!listaVehiculos.isEmpty()){
            alquilerView.listar(listaVehiculos);
            hayVehiculos = true;
        }else{
            alquilerView.mostrar("La tabla vehiculos esta vacía");
        }

        return hayVehiculos;
    }

    private boolean listarClientes() {
        boolean hayClientes = false;
        List<ClienteDTO> listaClientes = clienteDAO.getAllClientes();

        if(!listaClientes.isEmpty()){
            alquilerView.listar(listaClientes);
            hayClientes = true;
        }else{
            alquilerView.mostrar("La tabla clientes esta vacía");
        }

        return hayClientes;
    }

    private void crearCliente() {
        String nombre = alquilerView.pedirDatos("Introduce el nombre");
        String apellidos = alquilerView.pedirDatos("Introduce el apellido");
        ClienteDTO cliente = new ClienteDTO(nombre, apellidos);
        if(clienteDAO.addCliente(cliente)){
            alquilerView.mostrar("El cliente se ha añadido correctamente");
        }else{
            alquilerView.mostrar("No se pudo añadir el cliente");
        }
    }

    public void mostrarAlquileres(String sql) {
        String resultado = generalDAO.mostrarQuery(sql);
        alquilerView.mostrar(resultado);
    }

    public void mostrarCategoria(String sql) {
        String resultado = generalDAO.mostrarQuery(sql, alquilerView.pedirCategoria());
        alquilerView.mostrar(resultado);
    }
}
