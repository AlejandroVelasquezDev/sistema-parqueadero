/**
 * Clase base para todos los tipos de vehículos del sistema.
 * Contiene placa, precio por minuto e información general.
 */

public class Vehiculo {

    private final String placa;
    private double precio;
    

    public Vehiculo (String placa, double precio){
        this.placa=placa;
        this.precio= precio;
    }

    public String GetTipoVehiculo(){
        return "generico";
    }

    public void MostrarInformacion(){
        System.out.println("Placa: " + this.placa);

        System.out.println("Precio :" + this.precio);
    }

    public String getPlaca() {
        return placa;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }


}