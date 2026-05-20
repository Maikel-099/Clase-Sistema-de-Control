public class SensorTemperatura extends DispositivoIoT {
    private double temperatura;

    public SensorTemperatura(String id, String habitacion, double temperatura) {
        super(id, habitacion); // Obligatorio: Primera línea del constructor
        this.temperatura = temperatura;
    }

    // Getter y Setter
    public double getTemperatura() { return temperatura; }
    public void setTemperatura(double temperatura) { this.temperatura = temperatura; }

    // Sobrescritura: Retorna true (Alerta) si la temperatura supera los 35°C
    @Override
    public boolean analizarEstado() {
        return this.temperatura > 35.0;
    }
}