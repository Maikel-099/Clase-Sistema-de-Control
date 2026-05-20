public abstract class DispositivoIoT {
    // Atributos privados
    private String id;
    private String habitacion;

    // Constructor
    public DispositivoIoT(String id, String habitacion) {
        this.id = id;
        this.habitacion = habitacion;
    }

    // --- GETTERS Y SETTERS ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getHabitacion() { return habitacion; }
    public void setHabitacion(String habitacion) { this.habitacion = habitacion; }

    // Método abstracto: cada dispositivo se analiza de forma distinta
    public abstract boolean analizarEstado();
}
