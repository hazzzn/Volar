public class MainVolador {
    public static void main(String[] args) {
        Volador[] voladores = new Volador[2];
        voladores[0] = new Ave("Águila");
        voladores[1] = new Avion("Boeing 737");

        for (Volador v : voladores) {
            v.despegar();
            v.volar();
            v.aterrizar();
            System.out.println("---");
        }

        System.out.println(Volador.descripcion());
        System.out.println("Altura máxima: " + Volador.ALTURA_MAXIMA_METROS + " metros");
    }
}