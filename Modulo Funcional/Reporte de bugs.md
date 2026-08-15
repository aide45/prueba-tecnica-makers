# Reporte de Bugs — MakersPay

> **Nota importante:** MakersPay es una aplicación ficticia, sin ambiente real disponible para ejecución.
> Los bugs documentados a continuación son **hipotéticos/ilustrativos**, construidos a partir de los vacíos
> de especificación detectados durante el diseño de los casos de prueba (ver sección
> "Supuestos y preguntas abiertas" en `Casos de prueba.md`). Su objetivo es demostrar el formato,
> nivel de detalle y criterio que se aplicaría en un reporte de bugs real, sobre un producto en ejecución.

---

## BUG-01: Posible pérdida de precisión al enviar montos con decimales

| Campo | Detalle |
|---|---|
| **ID** | BUG-01 |
| **Proyecto** | MakersPay |
| **Título** | El sistema podría aceptar montos con decimales sin una política clara de redondeo |
| **Módulo** | Envío de dinero |
| **Plataforma/Tecnología** | Web |
| **Ambiente/Fase** | QA (detectado durante diseño de pruebas, previo a ejecución) |
| **Severidad** | Alta |
| **Prioridad** | Alta |
| **Caso de prueba relacionado** | CP-20, CP-21 |
| **Reportado por** | Aide Zavala — QA |
| **Descripción** | Las reglas de negocio no especifican si el campo de monto acepta valores decimales. Si el sistema los acepta sin definir una política de redondeo (truncar, redondear hacia arriba/abajo, o rechazar), podría generar inconsistencias entre el monto descontado al remitente y el monto acreditado al destinatario |
| **Pasos para reproducir** | 1. Iniciar sesión con saldo suficiente. 2. Ir a "Enviar dinero". 3. Ingresar un monto con decimales, ej. $50.000,33. 4. Confirmar el envío. 5. Comparar el saldo descontado al remitente contra el saldo acreditado al destinatario |
| **Resultado esperado** | El sistema debe manejar el monto de forma consistente y exacta entre ambas cuentas, sin pérdida ni ganancia de valor por redondeo |
| **Resultado obtenido (simulado)** | El monto descontado al remitente ($50.000,33) podría no coincidir exactamente con el monto acreditado al destinatario si existiera algún tipo de redondeo interno no documentado |
| **Evidencia** | No aplica (ambiente ficticio) |
| **Estado** | Abierto (hipotético) |

---

## BUG-02: Riesgo de doble descuento de saldo ante pérdida de conexión

| Campo | Detalle |
|---|---|
| **ID** | BUG-02 |
| **Proyecto** | MakersPay |
| **Título** | Posible descuento de saldo sin confirmación exitosa de la transacción del lado del servidor |
| **Módulo** | Envío de dinero |
| **Plataforma/Tecnología** | Web |
| **Ambiente/Fase** | QA (detectado durante diseño de pruebas, previo a ejecución) |
| **Severidad** | Crítica |
| **Prioridad** | Alta |
| **Caso de prueba relacionado** | CP-19 |
| **Reportado por** | Aide Zavala — QA |
| **Descripción** | Ante una pérdida de conexión justo durante la confirmación de un envío, existe el riesgo de que el saldo se descuente localmente en la app sin que el servidor haya confirmado la transacción, dejando al usuario con saldo descontado pero sin que el destinatario reciba el dinero |
| **Pasos para reproducir** | 1. Iniciar sesión con saldo suficiente. 2. Completar los datos de un envío válido. 3. Desactivar la conexión a internet justo antes de confirmar. 4. Dar clic en "Confirmar". 5. Restaurar la conexión y verificar el saldo y el historial |
| **Resultado esperado** | Si la transacción no se confirma en el servidor, el saldo del remitente no debe modificarse bajo ninguna circunstancia |
| **Resultado obtenido (simulado)** | El saldo podría mostrarse descontado en la app localmente, sin que exista un mecanismo claro de reversión (rollback) si la transacción nunca llegó a completarse en el servidor |
| **Evidencia** | No aplica (ambiente ficticio) |
| **Estado** | Abierto (hipotético) |

---

## BUG-03: Posible inconsistencia de saldo ante envíos consecutivos rápidos

| Campo | Detalle |
|---|---|
| **ID** | BUG-03 |
| **Proyecto** | MakersPay |
| **Título** | Condición de carrera al realizar múltiples envíos en un lapso muy corto |
| **Módulo** | Envío de dinero |
| **Plataforma/Tecnología** | Backend / API (validación de saldo concurrente) |
| **Ambiente/Fase** | QA (detectado durante diseño de pruebas, previo a ejecución) |
| **Severidad** | Alta |
| **Prioridad** | Media |
| **Caso de prueba relacionado** | CP-18 |
| **Reportado por** | Aide Zavala — QA |
| **Descripción** | Si el sistema valida el saldo disponible antes de procesar cada transacción sin un bloqueo adecuado, dos envíos realizados casi simultáneamente podrían validarse ambos contra el mismo saldo inicial, permitiendo que la suma de envíos supere el saldo real disponible |
| **Pasos para reproducir** | 1. Iniciar sesión con saldo de $60.000. 2. Iniciar dos envíos de $50.000 cada uno de forma casi simultánea (ej. en dos pestañas o solicitudes rápidas). 3. Confirmar ambos envíos | |
| **Resultado esperado** | Solo una de las dos transacciones debe procesarse exitosamente; la segunda debe rechazarse por saldo insuficiente |
| **Resultado obtenido (simulado)** | Ambas transacciones podrían procesarse si el sistema no valida el saldo de forma atómica/bloqueante, dejando el saldo en negativo |
| **Evidencia** | No aplica (ambiente ficticio) |
| **Estado** | Abierto (hipotético) |

---

## Plantilla de reporte de bugs (para uso en ambiente real)

| Campo | Detalle |
|---|---|
| **ID** | |
| **Proyecto** | |
| **Título** | |
| **Módulo** | |
| **Plataforma/Tecnología** | Web / App móvil / Backend / API |
| **Ambiente/Fase** | Desarrollo / QA / Staging / Producción |
| **Severidad** | Crítica / Alta / Media / Baja |
| **Prioridad** | Alta / Media / Baja |
| **Caso de prueba relacionado** | |
| **Reportado por** | |
| **Descripción** | |
| **Pasos para reproducir** | |
| **Resultado esperado** | |
| **Resultado obtenido** | |
| **Evidencia** | (captura de pantalla, video, log) |
| **Estado** | Abierto / En progreso / Resuelto / Cerrado / No es bug |
