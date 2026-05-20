import java.util.ArrayList;

public class PanelControl {
    // Estructura dinámica para los objetos completos
    private ArrayList<DispositivoIoT> redDispositivos;

    // Estructura estática para almacenar solo los IDs en alerta (Requisito de examen)
    private String[] historialIdsAlerta;
    private int contadorAlertas;

    public PanelControl(int maxAlertas) {
        this.redDispositivos = new ArrayList<>();
        this.historialIdsAlerta = new String[maxAlertas]; // Arreglo estático con tamaño fijo
        this.contadorAlertas = 0;
    }

    // Agregar elemento a la colección dinámica
    public void enlazarDispositivo(DispositivoIoT disp) {
        redDispositivos.add(disp);
    }

    // Recorrido del ArrayList y llenado del arreglo estático empleando Polimorfismo
    public void procesarRed() {
        System.out.println("=== ESCANEANDO RED DE DISPOSITIVOS IoT ===");

        for (DispositivoIoT disp : redDispositivos) {
            // Polimorfismo: invoca analizarEstado() del hijo correspondiente
            if (disp.analizarEstado()) {
                System.out.println("[⚠️ CRÍTICO] Dispositivo " + disp.getId() + " en " + disp.getHabitacion() + " requiere atención.");

                // Guardar el ID en el arreglo estático
                if (contadorAlertas < historialIdsAlerta.length) {
                    historialIdsAlerta[contadorAlertas] = disp.getId(); // Uso del getter
                    contadorAlertas++;
                }
            } else {
                System.out.println("[✓ NORMAL] Dispositivo " + disp.getId() + " operando correctamente.");
            }
        }
    }

    // Recorrido clásico para el arreglo estático
    public void mostrarReporteAlertas() {
        System.out.println("\n=== ARREGLO ESTÁTICO DE IDs EN ALERTA ===");
        if (contadorAlertas == 0) {
            System.out.println("No se registraron alertas en este ciclo.");
        } else {
            for (int i = 0; i < contadorAlertas; i++) {
                System.out.println("Índice [" + i + "] -> ID con falla: " + historialIdsAlerta[i]);
            }
        }
    }
}