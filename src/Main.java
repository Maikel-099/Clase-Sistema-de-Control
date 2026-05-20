public class Main {
    public static void main(String[] args) {
        // Inicializamos el panel con capacidad estática para 5 alertas de IDs
        PanelControl panel = new PanelControl(5);

        // Instanciación de nodos IoT
        DispositivoIoT termostatoCocina = new SensorTemperatura("ST-01", "Cocina", 22.5);
        DispositivoIoT termostatoRack = new SensorTemperatura("ST-02", "Sala de Servidores", 42.8); // Alerta
        DispositivoIoT camaraPatio = new CamaraSeguridad("CS-01", "Patio Trasero", true);       // Alerta

        // Enlazar al sistema central
        panel.enlazarDispositivo(termostatoCocina);
        panel.enlazarDispositivo(termostatoRack);
        panel.enlazarDispositivo(camaraPatio);

        // Procesar datos y verificar arreglos
        panel.procesarRed();
        panel.mostrarReporteAlertas();
    }
}