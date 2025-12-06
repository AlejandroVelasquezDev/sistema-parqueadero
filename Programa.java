import java.util.ArrayList;
import java.util.Scanner;

public class Programa {

    public static void main(String[] args) {
        
        Parqueadero parqueadero = new Parqueadero(30, new ArrayList<>(), new ArrayList<>());

        Scanner sc = new Scanner(System.in);
        boolean salidaSistema = false;
        int opcion;
       
        do {
            System.out.println(); 
            System.out.println("----Bienvenido al gestor del parqueadero-----");
            System.out.println();
            System.out.println("Seleccione una opcion");
            System.out.println("1. Registrar entrada");
            System.out.println("2. Registrar salida");
            System.out.println("3. Buscar Vehiculo");
            System.out.println("4. Ver plazas disponibles");
            System.out.println("5. Eliminar registro de activos");
            System.out.println("6. Ver todos los vehiculo activos");
            System.out.println("7. Ver todos los vehiculos en historial");
            System.out.println("0. Salir de sistema");
            System.out.print("Ingrese una opcion --->");
           
            String input = sc.next();

            if(!input.matches("\\d+")){
                System.out.println();
                System.out.println("Por favor ingrese un valor numerico del menu");
                System.out.println();
                continue;
            }

            

            opcion = Integer.parseInt(input);
            String placa;

            switch (opcion) {
                case 1:
                    parqueadero.RegistrarEntrada();
                    break;
                case 2:
                    parqueadero.RegistrarSalida();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Buscar vehiculo");
                    System.out.println();
                    System.out.println("Ingrese la placa del vehiculo");
                    placa = sc.next();
                    RegistroParqueo vehiculoBuscado =parqueadero.BuscarVehiculo(placa);
                    if(vehiculoBuscado == null){
                        System.out.println("Vehiculo no encontrado");
                    }else{
                        vehiculoBuscado.getVehiculo().MostrarInformacion();
                    }
                    break;
                case 4:
                    System.out.println("Las plazas disponibles son: "+ parqueadero.ObtenerPlazasDisponibles());
                    break;
                case 5:
                    System.out.println();
                    System.out.println("Eliminar Registro");
                    System.out.println();
                    System.out.println("Ingrese la placa del vehiculo");
                    placa = sc.next();
                    parqueadero.EliminarRegistro(placa);
                    break;
                case 6:
                    parqueadero.VerVehiculoActivos();
                    break;
                case 7:
                    parqueadero.VerVehiculosHistorial();
                    break;            
                case 0:
                    salidaSistema = true;
                    break;             
                default:
                    System.out.println();
                    System.out.println("Ingrese una opcion del menu");
                    System.out.println();
            }  

        } while (!salidaSistema);
        
        sc.close();

        }

        
    }

