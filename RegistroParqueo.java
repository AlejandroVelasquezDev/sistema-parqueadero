import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

/**
 * Representa un registro de entrada y salida de un vehículo.
 * Maneja tiempos, costos y generación de tiquetes/facturas.
 */

public class RegistroParqueo {

    private Vehiculo vehiculo;
    private LocalDate fechaIngreso;
    private LocalTime horaIngreso;
    private LocalDate fechaSalida;
    private LocalTime horaSalida;
    private double totalPago;
    private int tiquete;

    //Constructor activos
    public RegistroParqueo (Vehiculo vehiculo, int tiquete){
        this.vehiculo = vehiculo;
        this.fechaIngreso= LocalDate.now();
        this.horaIngreso= LocalTime.now();
        this.tiquete=tiquete;
    }


    //Constructor historial
    public RegistroParqueo (RegistroParqueo registro){
        this.vehiculo = registro.vehiculo;
        this.fechaIngreso=registro.fechaIngreso;
        this.horaIngreso=registro.horaIngreso;
        this.fechaSalida=LocalDate.now();
        this.horaSalida = LocalTime.now();
        this.totalPago = CalcularCosto();
    }

     /** Calcula el tiempo total de un vehiculo en el parqueadero */
    public int CalcularTiempo(){
        return (int)ChronoUnit.MINUTES.between(this.horaIngreso, this.horaSalida);
    }

    //** Calcula el costo total de un vehiculo por estar en el parqueadero */
    public double CalcularCosto (){
        return CalcularTiempo() * vehiculo.getPrecio();
    }


    //** Imprime el tiquete de ingreso de un vehiculo,se usa para hacer la salida del vehiculo */
    public void Tiquete (){
        System.out.println("--------------------");
        System.out.println(         "TIQUETE");
        System.out.println("--------------------");
        System.out.println("----Parqueadero ITM-----");
        System.out.println("NIT.900.900.900-9");
        System.out.println("Tiquete: " + tiquete);
        System.out.println("Fecha de ingreso:"+ this.fechaIngreso);
        System.out.println("Placa: "+ this.vehiculo.getPlaca());
        System.out.println("Tipo vehiculo: "+ this.vehiculo.GetTipoVehiculo());
        System.out.println("Hora ingreso: "+ this.horaIngreso.truncatedTo(ChronoUnit.SECONDS));
        System.out.println("------------------------------------------------");
        System.out.println("Presente este tiquete para reclamar su vehiculo");
        System.out.println("------------------------------------------------");
    }

    //** Imprime  factura de un vehiculo por el uso del parqueadero */
    public void Factura(RegistroParqueo registroParqueo){
        RegistroParqueo registro = new RegistroParqueo(registroParqueo);
        System.out.println("-----------------------");
        System.out.println("Factura");
        System.out.println();
        System.out.println("NIT.900.900.900-9");
        System.out.println("Fecha de ingreso: " + registro.getFechaIngreso());
        System.out.println("Hora de ingreso: " + registro.getHoraIngreso().truncatedTo(ChronoUnit.SECONDS));
        System.out.println("Fecha de salida "+ registro.getFechaSalida());
        System.out.println("Hora de salida "+ registro.getHoraSalida());
        System.out.println();
        System.out.println("Total a pagar: "+ String.format("%.2f", registro.CalcularCosto()));
        System.out.println();
        
    }

    public double getTotalPago() {
        return totalPago;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    public LocalTime getHoraIngreso() {
        return horaIngreso;
    }

    public LocalTime getHoraSalida() {
        return horaSalida.truncatedTo(ChronoUnit.SECONDS);
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public void setHoraIngreso(LocalTime horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public int getTiquete() {
        return tiquete;
    }

}



