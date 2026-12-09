public interface Volador {
    int ALTURA_MAXIMA_METROS = 12000;

    void volar();

    default void aterrizar() {
        System.out.println(">>> Aterrizando suavemente...");
    }

    default void despegar() {
        System.out.println(">>> Despegando...");
    }

    static String descripcion() {
        return "Un Volador es cualquier cosa capaz de volar, " +
                "como un ave o un avión. Altura máxima: " + ALTURA_MAXIMA_METROS + " metros.";
    }
}