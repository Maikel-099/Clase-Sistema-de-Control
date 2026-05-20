public class CamaraSeguridad extends DispositivoIoT {
    private boolean movimientoDetectado;

    public CamaraSeguridad(String id, String habitacion, boolean movimientoDetectado) {
        super(id, habitacion);
        this.movimientoDetectado = movimientoDetectado;
    }

    // Getter y Setter
    public boolean isMovimientoDetectado() { return movimientoDetectado; }
    public void setMovimientoDetectado(boolean movimientoDetectado) { this.movimientoDetectado = movimientoDetectado; }

    // Sobrescritura: Retorna true (Alerta) si detecta intrusos
    @Override
    public boolean analizarEstado() {
        return this.movimientoDetectado;
    }
}