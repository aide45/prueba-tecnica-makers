# Casos de Prueba — Módulo Funcional MakersPay

## Resumen
- **Total de casos de prueba:** 26
- **Casos positivos (flujo exitoso):** 5
- **Casos negativos (validación de reglas y errores):** 12
- **Casos de usabilidad/cosmética:** 1
- **Casos de concurrencia:** 1
- **Casos no funcionales:** 1
- **Casos de validación de supuestos (requisitos no especificados):** 2
- **Casos de rendimiento:** 1
- **Casos visuales/UI:** 1
- **Casos de estrés/carga:** 1

## Técnicas y tipos de prueba aplicados

| Técnica | Casos que la aplican |
|---|---|
| Partición de equivalencia | CP-02 a CP-05, CP-12, CP-13 |
| Análisis de valores límite | CP-02, CP-03, CP-04, CP-05 |
| Pruebas funcionales | CP-01, CP-06, CP-14, CP-15, CP-22 |
| Pruebas negativas | CP-03, CP-05, CP-07 a CP-13, CP-23 |
| Pruebas de regresión (UI) | CP-16 |
| Usabilidad | CP-17 |
| Concurrencia | CP-18 |
| No funcionales (conexión) | CP-19 |
| Validación de supuestos | CP-20, CP-21 |
| Rendimiento | CP-24 |
| Visual/UI | CP-25 |
| Estrés/carga | CP-26 |

> Las técnicas con un solo caso asociado (concurrencia, rendimiento, visual/UI, estrés/carga) 
> se incluyeron como prueba de concepto para demostrar el enfoque; en un ciclo de QA real, 
> cada una ameritaría un conjunto más amplio de casos y, en el caso de estrés/rendimiento, 
> herramientas dedicadas (ej. JMeter, k6) en vez de ejecución manual.

- **Nota:** Al ser MakersPay una aplicación ficticia (sin ambiente real disponible), las columnas "Resultado obtenido" y "Estado" se documentan como "Pendiente de ejecución"

## Módulo: Envío de dinero casos de prueba

| ID | Escenario | Precondiciones | Pasos | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|---|---|
| CP-01 | Envío exitoso con monto válido | Usuario autenticado con saldo de $100.000. Destinatario registrado y válido, distinto al remitente | 1. Ir a "Enviar dinero". 2. Ingresar número de celular del destinatario. 3. Ingresar monto $50.000. 4. Confirmar envío | Transacción exitosa. Saldo remitente: $50.000. Saldo destinatario incrementado. Movimiento registrado en el historial de ambos | Pendiente de ejecución | Pendiente |
| CP-02 | Monto igual al mínimo permitido ($5.000) | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $5.000. 4. Confirmar | Transacción exitosa (el mínimo es inclusive) | Pendiente de ejecución | Pendiente |
| CP-03 | Monto por debajo del mínimo ($4.999) | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $4.999. 4. Confirmar | Error: "El monto mínimo es $5.000 COP". Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-04 | Monto igual al máximo permitido ($2.000.000) | Usuario autenticado con saldo suficiente (≥ $2.000.000) | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $2.000.000. 4. Confirmar | Transacción exitosa (el máximo es inclusive) | Pendiente de ejecución | Pendiente |
| CP-05 | Monto por encima del máximo ($2.000.001) | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $2.000.001. 4. Confirmar | Error: "El monto máximo es $2.000.000 COP". Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-06 | Envío del saldo exacto disponible | Usuario autenticado con saldo de $50.000 | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $50.000 (saldo total). 4. Confirmar | Transacción exitosa. Saldo final: $0 | Pendiente de ejecución | Pendiente |
| CP-07 | Envío mayor al saldo disponible | Usuario autenticado con saldo de $50.000 | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar monto $50.001. 4. Confirmar | Error: "Saldo insuficiente". Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-08 | Envío al mismo número del remitente | Usuario autenticado | 1. Ir a "Enviar dinero". 2. Ingresar el propio número de celular como destinatario. 3. Ingresar un monto válido. 4. Confirmar | Error: "No se permiten envíos a tu propio número". Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-09 | Envío a número no registrado | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar un número no registrado en el sistema. 3. Ingresar un monto válido. 4. Confirmar | Error claro indicando que el destinatario no existe. Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-10 | Campo de número de celular vacío | Usuario autenticado | 1. Ir a "Enviar dinero". 2. Dejar el campo destinatario vacío. 3. Confirmar | Error: "El número de celular es obligatorio" | Pendiente de ejecución | Pendiente |
| CP-11 | Campo de monto vacío | Usuario autenticado | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Dejar el campo monto vacío. 4. Confirmar | Error: "El monto es obligatorio" | Pendiente de ejecución | Pendiente |
| CP-12 | Monto con formato inválido (letras/caracteres especiales) | Usuario autenticado | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar "abc" o "$$$" en el campo monto. 4. Confirmar | Error de formato: solo se permiten valores numéricos. No permite continuar | Pendiente de ejecución | Pendiente |
| CP-13 | Monto negativo | Usuario autenticado | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar -$10.000. 4. Confirmar | Error de validación. No permite continuar | Pendiente de ejecución | Pendiente |
| CP-14 | Verificar actualización del historial del remitente | Transacción exitosa previa (ej. CP-01) | 1. Ir a "Historial de movimientos". 2. Ubicar la transacción reciente | El envío aparece registrado con fecha, monto y destinatario | Pendiente de ejecución | Pendiente |
| CP-15 | Verificar actualización del historial del destinatario | Transacción exitosa previa (ej. CP-01) | 1. Iniciar sesión como destinatario. 2. Ir a "Historial de movimientos" | La recepción aparece registrada con fecha, monto y remitente | Pendiente de ejecución | Pendiente |
| CP-16 | Doble clic / envío duplicado accidental | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Completar datos válidos. 3. Dar doble clic rápido en "Confirmar" | Solo se procesa una transacción; no se duplica el descuento de saldo | Pendiente de ejecución | Pendiente |
| CP-17 | Revisión ortográfica y de redacción en toda la interfaz | Ninguna | 1. Navegar por cada pantalla del flujo (login, dashboard, envío, historial). 2. Revisar textos de etiquetas, botones, mensajes de error y confirmación. 3. Verificar tildes, mayúsculas, coherencia de términos | No se encuentran errores ortográficos, de tildes, ni inconsistencias de terminología en ningún texto visible de la interfaz | Pendiente de ejecución | Pendiente |
| CP-18 | Múltiples envíos consecutivos en un lapso corto (menor a 5 minutos) | Usuario autenticado con saldo de $200.000. Múltiples destinatarios válidos | 1. Ir a "Enviar dinero". 2. Realizar un envío de $50.000. 3. Inmediatamente, realizar otro envío de $50.000. 4. Repetir 2 veces más en menos de 5 minutos totales. 5. Verificar saldo final e historial | Cada transacción se procesa correctamente y de forma independiente. Saldo final: $0. El historial muestra las 4 transacciones sin duplicados ni pérdidas. No se permite que la suma de envíos supere el saldo disponible en ningún momento | Pendiente de ejecución | Pendiente |
| CP-19 | Pérdida de conexión a internet durante el envío de dinero | No funcional / Resiliencia | Usuario autenticado con saldo suficiente. Conexión a internet disponible al iniciar el flujo | 1. Ir a "Enviar dinero". 2. Completar los datos del envío (destinatario y monto válidos). 3. Desactivar la conexión a internet justo antes o durante la confirmación. 4. Dar clic en "Confirmar" | La aplicación muestra un mensaje claro de error de conexión. La transacción NO se procesa. El saldo del remitente no se modifica. Al restaurar la conexión, no queda ninguna transacción duplicada ni "colgada" | Pendiente de ejecución | Pendiente |
| CP-20 | Ingreso de monto con decimales | Negativa / Validación de supuesto (requisito no especificado) | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar destinatario válido. 3. Ingresar un monto con decimales (ej. $50.000,50). 4. Confirmar | **Comportamiento esperado no está definido en los requisitos.** Se documenta el comportamiento real del sistema (¿rechaza el decimal? ¿lo trunca? ¿lo redondea?) para validar consistencia y reportarlo como hallazgo si el manejo no es claro o predecible para el usuario | Pendiente de ejecución | Pendiente |
| CP-21 | Verificar que el sistema no realice redondeos de decimales en las transacciones | Negativa / Validación de supuesto (requisito no especificado) | Usuario autenticado con saldo que incluya decimales (si el sistema los permite) o saldo entero | 1. Ir a "Enviar dinero". 2. Realizar un envío con un monto que, de aceptarse decimales, pudiera generar redondeo (ej. $50.000,33). 3. Confirmar. 4. Verificar el saldo resultante del remitente y destinatario | **Comportamiento esperado no está definido en los requisitos.** Se debe validar que el saldo resultante sea exacto (sin redondeos automáticos hacia arriba o abajo que alteren el valor real de la transacción) y documentar el comportamiento real como hallazgo si genera pérdida o ganancia de valor por redondeo | Pendiente de ejecución | Pendiente |
| CP-22 | Verificar exactitud de fecha/hora y saldo registrado en cada transacción del historial | Funcional / Integridad de datos | Usuario autenticado. Se realizan una o más transacciones exitosas | 1. Realizar una transacción de envío exitosa, registrando la hora exacta del sistema en ese momento. 2. Ir a "Historial de movimientos". 3. Ubicar la transacción recién realizada. 4. Comparar la fecha/hora mostrada contra la hora real de ejecución. 5. Verificar que el saldo resultante mostrado coincida con el saldo real tras la transacción | La fecha y hora registradas coinciden con el momento real de la transacción (con margen de segundos, no de minutos/horas). El saldo mostrado en el historial es exacto y consistente con el saldo actual de la cuenta. No hay discrepancias entre transacciones sucesivas | Pendiente de ejecución | Pendiente |
| CP-23 | Envío con número de celular en formato inválido (alfanumérico) | Negativa / Validación de formato | Usuario autenticado con saldo suficiente | 1. Ir a "Enviar dinero". 2. Ingresar un número de celular que mezcle letras y números (ej. "31A2345678") o con longitud incorrecta. 3. Ingresar un monto válido. 4. Confirmar | Error de formato: "Ingrese un número de celular válido". No permite continuar. Saldo no se modifica | Pendiente de ejecución | Pendiente |
| CP-24 | Verificar que la transacción se complete dentro de un tiempo de respuesta aceptable | Rendimiento | Usuario autenticado con saldo suficiente. Condiciones normales de red | 1. Ir a "Enviar dinero". 2. Completar datos válidos. 3. Confirmar el envío. 4. Medir el tiempo desde la confirmación hasta la respuesta del sistema | La transacción se completa y muestra confirmación en un tiempo razonable (SLA a definir con el equipo de producto, ej. menor a 3 segundos). No se genera timeout bajo condiciones normales de red | Pendiente de ejecución | Pendiente |
| CP-25 | Prueba visual: consistencia de diseño en distintos tamaños de pantalla | Visual / UI | Ninguna | 1. Abrir la aplicación en distintos tamaños de pantalla (móvil, tablet, escritorio). 2. Revisar cada pantalla del flujo de envío. 3. Verificar alineación, legibilidad y que ningún elemento se corte, superponga o desborde | Todos los elementos (campos, botones, textos) se muestran correctamente alineados, legibles y sin errores de layout en cada resolución evaluada | Pendiente de ejecución | Pendiente |
| CP-26 | Prueba de estrés: múltiples usuarios enviando dinero simultáneamente | Estrés / Carga | Ambiente de pruebas de carga disponible. Múltiples usuarios y saldos de prueba configurados | 1. Simular 100 o más usuarios concurrentes realizando envíos de dinero al mismo tiempo. 2. Monitorear tiempo de respuesta, tasa de errores y consistencia de saldos durante la prueba | El sistema mantiene un tiempo de respuesta aceptable y no genera inconsistencias de saldo bajo carga alta. Se documenta el punto de degradación (si lo hay) para definir límites de capacidad | Pendiente de ejecución | Pendiente |


## Supuestos y preguntas abiertas

- Las reglas de negocio no especifican si el sistema acepta montos con decimales (ej. $50.000,50) o solo números enteros. Se recomienda aclarar con el equipo de producto si el peso colombiano (COP) debe manejarse únicamente en unidades enteras, dado que es la convención habitual en Colombia.
- No se especifica el comportamiento del sistema ante redondeos si llegaran a aceptarse decimales. Se recomienda definir una política clara (truncar, redondear, o rechazar) para evitar inconsistencias en los saldos.
- No se especifica el comportamiento esperado ante pérdida de conexión durante una transacción en curso. Se recomienda definir un mecanismo de confirmación/rollback que garantice que nunca se descuente saldo sin que la transacción se haya completado exitosamente del lado del servidor.