package edu.uees.facturacion;

/** Coordina la regla RF08 antes de generar una factura. */
public final class ServicioFacturacion {

    public void validarVenta(Venta venta) {
        if (venta == null) {
            throw new IllegalArgumentException("La venta es obligatoria");
        }
        venta.validarDatosObligatorios();
    }

    public Factura generarFactura(Venta venta, String numeroFactura) {
        validarVenta(venta);
        if (numeroFactura == null || numeroFactura.isBlank()) {
            throw new IllegalArgumentException("El número de factura es obligatorio");
        }
        venta.confirmar();
        return Factura.emitir(numeroFactura, venta);
    }
}
