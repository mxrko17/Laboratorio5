import java.util.ArrayList;

public class Campeonato {
    public static void main (String[] args) {

        ArrayList<CocheDeCarreras> lista = new ArrayList<>();


        lista.add(new PropotipoLM("Mitsubishi", "Evo 9", 250, false));
        lista.add(new PropotipoLM("Toyota", "Yaris", 200, true));

        lista.add(new GranTurismo("Toyota", "Rav4", 210, 82));
        lista.add(new GranTurismo("Nissan", "Skyline gtr", 250, 45));


        for (CocheDeCarreras c : lista) {
            System.out.println(c);
            c.mostrarDatos();
            c.competir();
        }
    }
}
