
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase encargada de gestionar toda la lógica del sistema:
 * Entradas, salidas, validaciones, historial y búsquedas.
 */
public class Parqueadero {

    final int capacidadMaxima;
    private ArrayList<RegistroParqueo> activos;
    private ArrayList<RegistroParqueo> historial;
    private int contadorTiquete;

    public Parqueadero (int capacidadMaxima,ArrayList<RegistroParqueo> activos, ArrayList<RegistroParqueo> historial){
        this.capacidadMaxima= capacidadMaxima;
        this.activos= new ArrayList<>();
        this.historial=new ArrayList<>();
        this.contadorTiquete=1;
    }

    public ArrayList<RegistroParqueo> getActivos() {
        return activos;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public ArrayList<RegistroParqueo> getHistorial() {
        return historial;
    }

    //** Verifica si hay espacio disponible en el parqueadero */
    public boolean EspacioParqueadero(){
        return activos.size() < capacidadMaxima;
    }


    public RegistroParqueo RegistrarCarro(){
        Scanner sc = new Scanner(System.in);
        String placa;
        System.out.println("Cual es la placa del Vehiculo");
        placa = sc.next();
        boolean placaValidada = ValidarPlacaVehiculo(placa);
        if(!placaValidada){
            System.out.println("La placa no es valida ingrese una placa de 6 caracteres");
            System.out.println("Ejemplo: ABC345");
            System.out.println();
            return null;
        }
        RegistroParqueo entradaVehiculo;
        if(BuscarVehiculo(placa) == null){
            Vehiculo carro = new Carro(placa);
            contadorTiquete++;
            entradaVehiculo = new RegistroParqueo(carro,contadorTiquete);
            activos.add(entradaVehiculo);
            System.out.println("-------------------");
            System.out.println("Registro guardado");
            System.out.println("-------------------");
           return entradaVehiculo;
            
        }else{
            System.out.println("La placa "+ placa + "esta activa en el parqueadero");
            return null;
        }
    }

    //** Valida el formato de la placa */
    public boolean ValidarPlacaVehiculo(String placa){
        String validarPlaca = placa.toUpperCase();
       return validarPlaca.matches("[A-Z0-9]{6}");
       
    }

    public RegistroParqueo RegistrarMoto(){
        Scanner sc = new Scanner(System.in);
        String placa;
        System.out.println("Cual es la placa de la moto");
        placa = sc.next();
        boolean placaValidada = ValidarPlacaVehiculo(placa);
        if(!placaValidada){
            System.out.println("La placa no es valida ingrese una placa de 6 caracteres");
            System.out.println("Ejemplo: ABC345");
            System.out.println();
            return null;
        }
        RegistroParqueo entradaVehiculo;
        if(BuscarVehiculo(placa) == null){
            Vehiculo moto = new Moto(placa);
            contadorTiquete++;
            entradaVehiculo = new RegistroParqueo(moto,contadorTiquete);
            activos.add(entradaVehiculo);
            System.out.println("-------------------");
            System.out.println("Registro guardado");
            System.out.println("-------------------");
           return entradaVehiculo;
            
        }else{
            System.out.println("La placa "+ placa + " esta activa en el parqueadero");
            return null;
        }
    }

    //** Valida el formato de la cedula */
    public boolean ValidarCedula(String cedula){
        return cedula.matches("[0-9]{5,10}");
        
    }

    public RegistroParqueo RegistrarBicicleta(){
        Scanner sc = new Scanner(System.in);
        String placa;
        System.out.println("Ingrese la cedula del propietario de la Bicicleta");
        placa = sc.next();
        boolean placaValidada = ValidarCedula(placa);
        if(!placaValidada){
            System.out.println("La cedula no es valida ingrese una cedula de maximo 10 caracteres y con solo numeros");
            System.out.println("Ejemplo: 1234567890");
            System.out.println();
            return null;
        }
        RegistroParqueo entradaVehiculo;
        if(BuscarVehiculo(placa) == null){
            Vehiculo bici = new Bici(placa);
            contadorTiquete++;
            entradaVehiculo = new RegistroParqueo(bici,contadorTiquete);
            activos.add(entradaVehiculo);
            System.out.println("-------------------");
            System.out.println("Registro guardado");
            System.out.println("-------------------");
           return entradaVehiculo;
            
        }else{
            System.out.println("La placa "+ placa + "esta activa en el parqueadero");
            return null;
        }
    }

    public void RegistrarEntrada(){

        boolean parqueoDisponible = EspacioParqueadero();
        if(!parqueoDisponible){
            System.out.println("Parquedadero lleno");
        }
            Scanner sc = new Scanner(System.in);
            boolean salidaSistema = false;
            do{
                System.out.println();
                System.out.println("Registrar entrada");
                System.out.println();
                System.out.println("1.Carro" + " " + "2.Moto" + " " + "3.Bici" + " 0.Salir");
                String input = sc.next();

                if(!input.matches("\\d+")){
                    System.out.println("Ingrese un valor numerico del menu");
                    continue;
                }

                int opcion = Integer.parseInt(input);
                String placa;
                RegistroParqueo entrada;
                RegistroParqueo registroVehiculo;
                switch(opcion){
                   
                    case 1:
                        registroVehiculo =RegistrarCarro();
                        if(registroVehiculo == null){
                            System.out.println("No se puede registrar vehiculo");
                        }else{
                            registroVehiculo.Tiquete();
                        }
                        break;
                    case 2:
                        registroVehiculo = RegistrarMoto();
                        if(registroVehiculo == null){
                            System.out.println("No se puede registrar vehiculo");
                        }else{
                            registroVehiculo.Tiquete();
                        }
                        break;
                    case 3:
                        registroVehiculo = RegistrarBicicleta();
                        if(registroVehiculo == null){
                            System.out.println("No se puede registrar vehiculo");
                        }else{
                            registroVehiculo.Tiquete();
                        }
                        break;
                    case 0:
                        salidaSistema = true;
                        break;
                    default:
                        System.out.println();
                        System.out.println("Ingrese una opcion del menu");
                        System.out.println();
                        break;    
                }

            }while(!salidaSistema);
        
        }
           
           
    //** Obtiene el numero total de celdas disponibles */
    public int ObtenerPlazasDisponibles (){
        return  this.capacidadMaxima - activos.size();
    }

    //** Busca si una placa esta registrada en el la lista de activos */
    public RegistroParqueo BuscarVehiculo(String placa){
        System.out.println();
        System.out.println("Buscar vehiculo");
        System.out.println();
        for(RegistroParqueo registro : this.activos){
            if(registro.getVehiculo().getPlaca().equalsIgnoreCase(placa)){
                return registro;
        }else{
            System.out.println("la placa no fue encontrada");
        }
    }
        return null;

    }
    
    /** Registra salida del vehículo y genera factura */
    public void RegistrarSalida() {
        Scanner sc = new Scanner(System.in);
        boolean salidaSistema = false;

        do{
            System.out.println();
            System.out.println("Registro de salida");
            System.out.println();
            System.out.println("1.Ingresar placa "+ " 2.Salir");
            String input = sc.next();
            if(!input.matches("\\d++")){
                System.out.println();
                System.out.println("Por favor ingrese un valor numerico del menu");
                System.out.println();
                continue;
            }

            int opcion = Integer.parseInt(input);

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la placa/identificacion del vehiculo");
                    String placa = sc.next();
                    RegistroParqueo registroSalida = BuscarVehiculo(placa);
                    if(registroSalida == null){
                        System.out.println("La placa "+ placa +" No existe en el sistema");
                    }else{
                        activos.remove(registroSalida);
                        RegistroParqueo registroHistorial = new RegistroParqueo(registroSalida);
                        historial.add(registroHistorial);
                        System.out.println("Registro de salida exitoso");
                        registroSalida.Factura(registroHistorial);
                        
                    }
                    break;
                case 2:
                    salidaSistema = true;
                    break;    
                    
                default:
                    System.out.println("Ingrese una opcion del menu");
                    break;
            }

        }while(salidaSistema);
    }

    //**ELimina un registro de la lista de activos */
    public void EliminarRegistro (String placa){
        RegistroParqueo registro = BuscarVehiculo(placa);
        if(registro==null){
            System.out.println("No se puede eliminar el registro");
        }else{
            activos.remove(registro);
            System.out.println("Registro eliminado con exito");
        }
    
    }

    //** Muestra todos los vehiculos activos en el parqueadero */
    public void VerVehiculoActivos(){
        System.out.println("Ver registros activos");
        for (RegistroParqueo registroParqueo : activos) {
            System.out.println();
            System.out.println("-------Registro-------");
            System.out.println("Placa"+registroParqueo.getVehiculo().getPlaca());
            System.out.println("Fecha de ingreso: "+ registroParqueo.getFechaIngreso());
            System.out.println("Hora de ingreso: "+ registroParqueo.getHoraIngreso().truncatedTo(ChronoUnit.SECONDS));
            System.out.println();
        }
    }

    //**Muestra todos los vehiculos que han salido del parqueadero */
    public void VerVehiculosHistorial(){
        System.out.println();
        System.out.println("----Registros de Historial-----");
        System.out.println();
        for(RegistroParqueo registroParqueo : historial){
            System.out.println();
            System.out.println("Placa: "+ registroParqueo.getVehiculo().getPlaca());
            System.out.println("Fecha de ingreso: "+ registroParqueo.getFechaIngreso());
            System.out.println("Hora de ingreso: " + registroParqueo.getHoraIngreso());
            System.out.println("Fecha de salida: "+ registroParqueo.getFechaSalida());
            System.out.println("Hora de salida: "+ registroParqueo.getHoraSalida());
            System.out.println("Costo total: "+ registroParqueo.getTotalPago());
            System.out.println();
        }
    }
}



    

