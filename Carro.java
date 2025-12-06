public class Carro extends Vehiculo {

    public Carro (String placa){
        super(placa, 83.3); // precio hora $5.000
    }

    @Override
    public String GetTipoVehiculo(){
        return "Carro";
    }

    @Override
    public void MostrarInformacion(){
        super.MostrarInformacion();
         System.out.println("Tipo de vehiculo: Carro");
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
