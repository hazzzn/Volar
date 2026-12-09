public class Avion implements Volador {
    private String modelo;

    public Avion(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void volar() {
        System.out.println("El avión " + modelo + " vuela con sus motores.");
    }

    @Override
    public void aterrizar() {
        System.out.println("El avión " + modelo + " aterriza en la pista.");
    }
}