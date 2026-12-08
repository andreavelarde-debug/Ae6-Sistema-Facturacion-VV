package edu.uees.facturacion;

/** Resultado mínimo de la emisión: no implementa impuestos ni persistencia. */
public final class Factura {
    private final String numeroFactura;
    private final String clienteId;

    private Factura(String numeroFactura, String clienteId) {
        this.numeroFactura = numeroFactura;
        this.clienteId = clienteId;
    }

    public static Factura emitir(String numeroFactura, Venta venta) {
        return new Factura(numeroFactura, venta.getClienteId());
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public String getClienteId() {
        return clienteId;
    }
}
