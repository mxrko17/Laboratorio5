public class PropotipoLM extends CocheDeCarreras{

    private boolean sistemaHibrido;

    public PropotipoLM (String marca, String modelo, int velocidadMaxima, boolean sistemaHibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido == true) {
            System.out.println("El vehiculo es hibrido");
            System.out.println("-----------------------------");
        }else{
            System.out.println("El vehiculo es de combustion");
            System.out.println("-----------------------------");
        }
    }
}
