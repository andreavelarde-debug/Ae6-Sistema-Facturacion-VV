package edu.uees.facturacion;

import java.util.ArrayList;
import java.util.List;

/** Entidad mínima para comprobar la validación previa a emitir una factura. */
public final class Venta {
    private final String clienteId;
    private final List<DetalleVenta> detalles = new ArrayList<>();
    private boolean confirmada;

    public Venta(String clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteId() {
        return clienteId;
    }

    public boolean estaConfirmada() {
        return confirmada;
    }

    public void agregarDetalle(DetalleVenta detalle) {
        if (confirmada) {
            throw new IllegalStateException("La venta ya está confirmada");
        }
        detalles.add(detalle);
    }

    public void validarDatosObligatorios() {
        if (clienteId == null || clienteId.isBlank()) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (detalles.isEmpty()) {
            throw new IllegalArgumentException("La venta debe incluir al menos un producto");
        }
        for (DetalleVenta detalle : detalles) {
            if (detalle == null || detalle.codigoProducto() == null
                    || detalle.codigoProducto().isBlank()) {
                throw new IllegalArgumentException("El producto es obligatorio");
            }
            if (detalle.cantidad() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
            }
        }
    }

    public void confirmar() {
        validarDatosObligatorios();
        confirmada = true;
    }
}
