package edu.uees.facturacion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Trazabilidad: RF08 -> CA-01..CA-04 -> CP-01..CP-05. */
class ValidacionVentaTest {
    private final ServicioFacturacion servicio = new ServicioFacturacion();

    @Test
    void cp01_ventaValidaPermiteEmitirFactura() { // CA-01: positivo
        Venta venta = new Venta("C001");
        venta.agregarDetalle(new DetalleVenta("P001", 2));
        Factura factura = assertDoesNotThrow(() -> servicio.generarFactura(venta, "F-001"));
        assertEquals("F-001", factura.getNumeroFactura());
        assertEquals("C001", factura.getClienteId());
        assertTrue(venta.estaConfirmada());
    }

    @Test
    void cp02_sinClienteSeRechaza() { // CA-02: negativo
        Venta venta = new Venta(null);
        venta.agregarDetalle(new DetalleVenta("P001", 2));
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.generarFactura(venta, "F-002"));
        assertEquals("El cliente es obligatorio", error.getMessage());
        assertFalse(venta.estaConfirmada());
    }

    @Test
    void cp03_cantidadCeroSeRechaza() { // CA-03: límite
        Venta venta = new Venta("C001");
        venta.agregarDetalle(new DetalleVenta("P001", 0));
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.generarFactura(venta, "F-003"));
        assertEquals("La cantidad debe ser mayor que cero", error.getMessage());
        assertFalse(venta.estaConfirmada());
    }

    @Test
    void cp04_sinProductosSeRechaza() { // CA-04: excepción
        Venta venta = new Venta("C001");
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.generarFactura(venta, "F-004"));
        assertEquals("La venta debe incluir al menos un producto", error.getMessage());
        assertFalse(venta.estaConfirmada());
    }

    @Test
    void cp05_cantidadNegativaSeRechaza() { // CA-03: adicional
        Venta venta = new Venta("C001");
        venta.agregarDetalle(new DetalleVenta("P001", -1));
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> servicio.generarFactura(venta, "F-005"));
        assertEquals("La cantidad debe ser mayor que cero", error.getMessage());
        assertFalse(venta.estaConfirmada());
    }
}
