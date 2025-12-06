public class Moto extends Vehiculo {

    public Moto (String placa){
        super(placa, 58.3); //Precio hora $3.500
    }

    @Override
    public String GetTipoVehiculo(){
        return "Moto";
    }

    @Override
    public void MostrarInformacion(){
        super.MostrarInformacion();
        System.out.println("Tipo de vehiculo: Moto");
    }

    @Override
    public String getPlaca() {
        return super.getPlaca();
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
