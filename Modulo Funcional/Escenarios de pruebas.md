# Escenarios de Prueba — Módulo Funcional MakersPay

Este documento presenta los escenarios de prueba de alto nivel identificados para el módulo de
envío de dinero de MakersPay. Cada escenario agrupa uno o más casos de prueba detallados
(ver `Casos de prueba.md`), que describen paso a paso cómo se valida cada escenario.

## Resumen

- **Total de escenarios:** 14
- **Total de casos de prueba asociados:** 26 (todos los casos están cubiertos por al menos un escenario)

---

## E-01: Envío exitoso de dinero

Validar que un usuario autenticado pueda enviar dinero correctamente a un destinatario válido,
bajo distintas condiciones de saldo.

**Casos de prueba asociados:** CP-01, CP-06

---

## E-02: Validación de límites de monto (mínimo y máximo)

Validar que el sistema respete correctamente los límites de monto por transacción definidos
en las reglas de negocio ($5.000 - $2.000.000 COP), incluyendo los valores límite exactos.

**Casos de prueba asociados:** CP-02, CP-03, CP-04, CP-05

---

## E-03: Validación de saldo disponible

Validar que el sistema no permita enviar un monto mayor al saldo disponible del usuario.

**Casos de prueba asociados:** CP-07

---

## E-04: Validación de reglas de negocio sobre el destinatario

Validar las restricciones relacionadas con el destinatario de la transferencia: que no se
permitan autoenvíos y que el destinatario exista y esté registrado en el sistema.

**Casos de prueba asociados:** CP-08, CP-09

---

## E-05: Validación de campos obligatorios

Validar que el sistema exija el diligenciamiento de los campos requeridos (número de celular
y monto) antes de permitir continuar con la transacción.

**Casos de prueba asociados:** CP-10, CP-11

---

## E-06: Validación de formato de datos ingresados

Validar que el sistema rechace datos con formato inválido en los campos de monto y número de
celular del destinatario (texto, símbolos, valores negativos, longitud incorrecta).

**Casos de prueba asociados:** CP-12, CP-13, CP-23

---

## E-07: Registro correcto en el historial de movimientos

Validar que las transacciones exitosas queden correctamente registradas en el historial de
movimientos, tanto del remitente como del destinatario, con fecha, hora y saldo exactos.

**Casos de prueba asociados:** CP-14, CP-15, CP-22

---

## E-08: Comportamiento ante interacciones anómalas de UI

Validar que el sistema maneje correctamente interacciones inesperadas del usuario en la
interfaz (por ejemplo, doble clic en el botón de confirmación) sin generar transacciones
duplicadas.

**Casos de prueba asociados:** CP-16

---

## E-09: Calidad y consistencia de la interfaz

Validar la calidad general de los textos y el diseño visual mostrados en la interfaz
(ortografía, redacción, consistencia de terminología y layout en distintas resoluciones).

**Casos de prueba asociados:** CP-17, CP-25

---

## E-10: Comportamiento ante concurrencia y conexión inestable

Validar que el sistema se comporte de forma segura y consistente ante escenarios de múltiples
transacciones simultáneas o pérdida de conexión durante una transacción en curso.

**Casos de prueba asociados:** CP-18, CP-19

---

## E-11: Comportamiento ante datos no especificados en los requisitos

Validar el comportamiento del sistema ante entradas cuyo tratamiento no está definido
explícitamente en las reglas de negocio (montos con decimales y su posible redondeo),
documentando los hallazgos como supuestos a confirmar con el equipo de producto.

**Casos de prueba asociados:** CP-20, CP-21

---

## E-12: Rendimiento de la transacción

Validar que el sistema responda dentro de un tiempo aceptable al procesar una transacción
bajo condiciones normales de red.

**Casos de prueba asociados:** CP-24

---

## E-13: Consistencia visual en distintos dispositivos y resoluciones

Validar que la interfaz mantenga un diseño consistente, legible y sin errores de layout al
visualizarse en distintos tamaños de pantalla.

**Casos de prueba asociados:** CP-25

---

## E-14: Comportamiento del sistema bajo carga alta (estrés)

Validar la estabilidad, tiempo de respuesta y consistencia de saldos del sistema cuando un
número elevado de usuarios realiza transacciones de forma simultánea.

**Casos de prueba asociados:** CP-26

---

## Trazabilidad escenario → casos de prueba

| Escenario | Casos de prueba |
|---|---|
| E-01 | CP-01, CP-06 |
| E-02 | CP-02, CP-03, CP-04, CP-05 |
| E-03 | CP-07 |
| E-04 | CP-08, CP-09 |
| E-05 | CP-10, CP-11 |
| E-06 | CP-12, CP-13, CP-23 |
| E-07 | CP-14, CP-15, CP-22 |
| E-08 | CP-16 |
| E-09 | CP-17, CP-25 |
| E-10 | CP-18, CP-19 |
| E-11 | CP-20, CP-21 |
| E-12 | CP-24 |
| E-13 | CP-25 |
| E-14 | CP-26 |
