public class Ave implements Volador {
    private String nombre;

    public Ave(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void volar() {
        System.out.println(nombre + " bate sus alas y vuela.");
    }

    // No sobrescribo aterrizar(), uso el de por defecto de la interfaz
}
