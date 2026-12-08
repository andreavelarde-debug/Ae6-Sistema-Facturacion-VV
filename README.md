# Ae6 — Verificación y Validación del requisito RF08

**Asignatura:** Ingeniería de Software I (UCOM304), UEES, Semana 7.  
**Proyecto académico:** Sistema de Facturación.  
**Requisito verificado:** RF08 — Validar los datos obligatorios antes de emitir una factura.

## Alcance real del código

Esta carpeta contiene una **implementación Java mínima de apoyo** para verificar RF08. Las clases `Venta`, `DetalleVenta`, `Factura` y `ServicioFacturacion` representan únicamente las validaciones necesarias para los escenarios de prueba. **No es el Sistema de Facturación completo ni el proyecto base oficial de la asignatura.**

La consigna establece que, si el proyecto propio no está desarrollado en Java, **se debe utilizar el proyecto base de la asignatura**. La compatibilidad o integración con ese proyecto permanece **pendiente de confirmar**.

### Relación con los modelos previos

- CU01 — Registrar venta.
- Diagrama SEQ01 — Registrar venta.
- Operaciones `Venta.validarDatosObligatorios()` y `ServicioFacturacion.validarVenta()`.
- Modelos Ae5: [repositorio de diagramas UML](https://github.com/andreavelarde-debug/Ae5-Sistema-Facturacion).

## Ejecución de pruebas JUnit 5

Se requieren **JDK 17 o superior** y **Maven**. Desde la carpeta donde se encuentra `pom.xml`, ejecutar:

```bash
mvn test
```

La ejecución de esta implementación de apoyo se realizó el **8 de diciembre de 2026 en Google Colab**. Resultado observado:

```text
Running edu.uees.facturacion.ValidacionVentaTest
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

**Evidencia visual real:** [`evidencias/ejecucion_JUnit5_Colab_2026-12-08.png`](evidencias/ejecucion_JUnit5_Colab_2026-12-08.png)

La captura corresponde a la ejecución realizada en Google Colab y se adjunta como evidencia. Los archivos XML/TXT generados en `target/surefire-reports/` no se incluyen en este paquete porque **no se descargaron del entorno de Colab**; se pueden añadir después como evidencia adicional real.

## Matriz breve de trazabilidad

| Requisito | CA | Caso de prueba | Método JUnit 5 | Resultado observado |
|---|---|---|---|---|
| RF08 | CA-01 | CP-01 | `cp01_ventaValidaPermiteEmitirFactura()` | Aprobado |
| RF08 | CA-02 | CP-02 | `cp02_sinClienteSeRechaza()` | Aprobado |
| RF08 | CA-03 | CP-03 | `cp03_cantidadCeroSeRechaza()` | Aprobado |
| RF08 | CA-04 | CP-04 | `cp04_sinProductosSeRechaza()` | Aprobado |
| RF08 | CA-03 | CP-05 | `cp05_cantidadNegativaSeRechaza()` | Aprobado |

La prueba CP-03 contempla un defecto **hipotético** identificado como `DEF-01` (aceptar cantidades cero). **No se reprodujo en la implementación evaluada**, por lo tanto no se declara un fallo confirmado ni una corrección realizada.

## Pendientes y limitaciones

- La validación con stakeholder (vendedor o cajero) está **propuesta, aún no realizada**.
- Las reglas mínimas de cliente obligatorio, al menos un producto y cantidades mayores a cero son **supuestos de prueba** que requieren confirmación del stakeholder.
- No se valida aquí persistencia, autorización, impuestos, precios, ni la unicidad de numeración de facturas.
- Las cinco pruebas aprobadas verifican **este módulo de apoyo**, no todo el producto ni el proyecto base oficial.

## Organización

```text
pom.xml
src/main/java/edu/uees/facturacion/
  Venta.java
  DetalleVenta.java
  Factura.java
  ServicioFacturacion.java
src/test/java/edu/uees/facturacion/
  ValidacionVentaTest.java
evidencias/
  ejecucion_JUnit5_Colab_2026-12-08.png
README.md
```
