public class GranTurismo extends CocheDeCarreras{

    private int pesoExtraLastre;
    public GranTurismo (String marca, String modelo, int velocidadMaxima, int pesoExtraLastre) {
        super(marca, modelo, velocidadMaxima);
        this.pesoExtraLastre = pesoExtraLastre;
    }

    @Override
    public void competir() {
        if (pesoExtraLastre >= 80) {
            System.out.println("el piloto lo hizo mal con ese peso " + pesoExtraLastre);
            System.out.println("----------------------------------");
        }
        if (pesoExtraLastre < 80) {
            System.out.println("el piloto lo hizo bien con ese peso " + pesoExtraLastre);
            System.out.println("----------------------------------");
        }
    }
}
