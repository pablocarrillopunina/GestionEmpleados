import view.VentanaPrincipal;

/**
 * La clase `MainApp` es la clase principal que inicia la aplicación.
 */
public class MainApp {
    /**
     * El método `main` es el punto de entrada de la aplicación.
     * Crea una nueva instancia de `VentanaPrincipal` y la hace visible.
     *
     * @param args Los argumentos de la línea de comandos (no se utilizan en esta aplicación).
     */
    public static void main(String[] args) {
        new VentanaPrincipal().setVisible(true);
    }
}
