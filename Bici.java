/**
 * La bicicleta no tiene placa, así que usamos la cédula como identificador.
 */

public class Bici extends Vehiculo {

    private String numeroIdentificacion;

    public Bici (String numeroIdentificacion){
        super("no aplica", 33.3); // Precio $ 2.000
        this.numeroIdentificacion=numeroIdentificacion;
    }

    @Override
    public String GetTipoVehiculo(){
        return "Bicicleta";
    }

    @Override
    public void MostrarInformacion(){
        super.MostrarInformacion();
        System.out.println("Numero de identificacion: " + this.numeroIdentificacion);
         System.out.println("Tipo de vehiculo: Bici");
        
    }
    
    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    @Override
    public String getPlaca() {
        return this.numeroIdentificacion;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio();
    }

    @Override
    public void setPrecio(double precio) {
        super.setPrecio(precio);
    }
    
}
