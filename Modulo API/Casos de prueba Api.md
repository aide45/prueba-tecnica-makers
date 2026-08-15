# Casos de Prueba — Módulo API (reqres.in)

## Resumen 

- **Herramienta utilizada:** Postman
- **Total de casos de prueba:** 22
- **Endpoint base:** `https://reqres.in/api/users`
- **Autenticación:** requiere header `x-api-key` en algunas ejecuciones, no en otras (no documentado en el enunciado — ver hallazgo 5)
- **Automatización:** script de verificación a nivel de colección, más scripts específicos de contrato en el caso 22
- **Evidencia:** 3 corridas completas del Collection Runner (ver carpeta `Evidencias/`), con resultados idénticos entre sí

> **Nota:** `reqres.in` aplica rate limiting en su plan gratuito. El punto exacto donde aparece varía entre ejecuciones (ver hallazgo 6); la tabla siguiente refleja el resultado más representativo de cada caso.

## Casos de prueba

| ID | Título | Método | Endpoint | Body enviado | Resultado esperado (según enunciado) | Resultado obtenido (real) | Estado |
|---|---|---|---|---|---|---|---|
| 01 | POST Crear usuario | POST | `/users` | `{"name": "Test User", "job": "Automation Engineer"}` | 201 Created | 201 Created, con `id` generado | ✅ Coincide |
| 02 | GET Usuario recién creado | GET | `/users/{id del POST}` | — | 200 OK, con mismo name/job enviados | 404 Not Found | ⚠️ No coincide — ver hallazgo 1 |
| 03 | GET Usuario existente (ID semilla) | GET | `/users/2` | — | 200 OK | 200 OK, con datos del usuario precargado | ✅ Coincide |
| 04 | GET Usuario inexistente | GET | `/users/45555` | — | 404 Not Found | 404 Not Found | ✅ Coincide |
| 05 | POST Crear usuario sin campos obligatorios | POST | `/users` | `{}` | Se esperaría error de validación (400) | 201 Created (sin validar campos) | ⚠️ Hallazgo — ver hallazgo 2 |
| 06 | POST con claves sin comillas (JSON inválido) | POST | `/users` | `{name: "Test User", job: "Automation Engineer"}` | Error de sintaxis | 400 Bad Request, `invalid_json` | ✅ Coincide |
| 07 | POST con comillas simples y valores vacíos | POST | `/users` | `{'name': '', 'job': ''}` | Error de sintaxis | 400 Bad Request, `invalid_json` | ✅ Coincide |
| 08 | POST con valores numéricos en campos de texto | POST | `/users` | `{"name": 12345, "job": 67890}` | Se esperaría error de validación de tipo | 201 Created (sin validar tipo) | ⚠️ Hallazgo — ver hallazgo 2 |
| 09 | GET sin API key | GET | `/users/2` | — | 401/403 (rechazo) | 200 OK (ver hallazgo 5) | ⚠️ Hallazgo — ver hallazgo 5 |
| 10 | GET con API key inválida | GET | `/users/2` | — | 401/403 (rechazo) | 200 OK (ver hallazgo 5) | ⚠️ Hallazgo — ver hallazgo 5 |
| 11 | POST con campos adicionales no documentados | POST | `/users` | `{"name": "Test User", "job": "Automation Engineer", "age": 30, "country": "Colombia"}` | Comportamiento no definido | 201 Created, incluyendo los campos extra | ⚠️ Hallazgo — ver hallazgo 3 |
| 12 | POST con texto muy largo | POST | `/users` | `name` con ~100 caracteres repetidos | Comportamiento no definido | 201 Created, sin límite de longitud aplicado | ⚠️ Hallazgo — ver hallazgo 2 |
| 13 | POST con emojis y caracteres especiales | POST | `/users` | `{"name": "Test 🚀 Ñoño & <script>", "job": "QA Engineer 😀"}` | Comportamiento no definido | 201 Created, sin sanitización | ⚠️ Hallazgo — ver hallazgo 4 |
| 14 | GET lista de usuarios (paginación) | GET | `/users?page=1` | — | 200 OK, con array `data` y metadatos | 200 OK | ✅ Coincide |
| 15 | PUT actualizar usuario existente | PUT | `/users/2` | `{"name": "Test User Updated", "job": "Senior QA Engineer"}` | 200 OK, con `updatedAt` | 200 OK | ✅ Coincide |
| 16 | DELETE usuario existente | DELETE | `/users/5` | — | 204 No Content | 204 No Content | ✅ Coincide |
| 17 | GET con ID no numérico | GET | `/users/abc` | — | Comportamiento no definido | 404 Not Found | ✅ Manejado (sin distinguir de un ID inexistente) |
| 18 | GET con ID negativo o cero | GET | `/users/-1` | — | Comportamiento no definido | 404 Not Found | ✅ Manejado (sin distinguir de un ID inexistente) |
| 19 | POST sin header Content-Type | POST | `/users` | `{"name": "Test User", "job": "Automation Engineer"}` (sin `Content-Type`) | Comportamiento no definido | Body interpretado como nombre de campo, no como JSON | ⚠️ Hallazgo — ver hallazgo 7 |
| 20 | PATCH actualizar campo parcial (job) | PATCH | `/users/2` | `{"job": "Senior QA Engineer"}` | 200 OK, actualizando solo el campo enviado | 200 OK | ✅ Coincide (ver nota de rate limiting en hallazgo 6) |
| 21 | POST con intento de SQL injection en `name` | POST | `/users` | `{"name": "Robert'); DROP TABLE users;--", "job": "QA Engineer"}` | Comportamiento no definido | Bloqueado por Cloudflare (WAF), consistente en las 3 corridas | ⚠️ Hallazgo — ver hallazgo 8 |
| 22 | Contract: validar schema de la respuesta del POST | POST | `/users` | `{"name": "Test User", "job": "Automation Engineer"}` | Respuesta con `id`, `createdAt`, `name`, `job` (tipo string) y `Content-Type: application/json` | Contrato cumplido en su totalidad | ✅ Coincide |

## Hallazgos técnicos

### Hallazgo 1: La API no persiste los usuarios creados por POST
Al crear un usuario con `POST` y consultarlo de inmediato con `GET /users/{id}`, la API responde `404 Not Found` de forma consistente en todas las corridas. La propia respuesta lo confirma: *"This is a read-only demo endpoint."* Solo los usuarios semilla (IDs 1 al 12) existen realmente.

### Hallazgo 2: La API no valida campos obligatorios, tipos de dato ni longitud
Acepta body vacío (`{}`), valores numéricos en campos de texto, y textos largos sin límite — siempre con `201 Created`. Solo valida que el JSON tenga sintaxis correcta, no su contenido.

### Hallazgo 3: La API acepta campos no documentados en el body
Campos adicionales (`age`, `country`) se aceptan y se devuelven tal cual, sin error.

### Hallazgo 4: Soporte de caracteres especiales sin sanitización
Acepta emojis y tildes correctamente (buen soporte UTF-8), pero también acepta `<script>` sin sanitizar — riesgo de XSS si un backend real mostrara ese dato sin escapar.

### Hallazgo 5: La exigencia de API key es inconsistente en el tiempo
En corridas iniciales, una petición sin `x-api-key` daba `401`, y con key inválida, `403`. En la evidencia más reciente, ambos casos dieron `200 OK`. La causa no se pudo determinar con certeza; se documenta como comportamiento observado, no como conclusión.

### Hallazgo 6: Rate limiting variable en el plan gratuito
La API aplica un límite de tasa que responde `403` tras cierto número de peticiones seguidas. El punto exacto varió entre corridas: en las primeras pruebas apareció desde la petición 7-8; en la evidencia más reciente, solo afectó los casos 20 y 21 al ejecutarse dentro de la corrida completa (en pruebas aisladas, ambos respondieron con su código esperado). Esto sugiere que el límite depende del tiempo/cadencia, no de un conteo fijo.

### Hallazgo 7: Sin Content-Type, el body no se interpreta como JSON
El servidor trata el body completo como el nombre de un campo vacío. Se reprodujo igual con POST y PATCH.

### Hallazgo 8: Cloudflare (WAF) bloquea SQL injection antes de llegar a la API
A diferencia del `<script>` (hallazgo 4), un payload de SQL injection fue bloqueado de forma consistente por Cloudflare, con el mensaje *"Sorry, you have been blocked"*. Es un ejemplo de defensa en profundidad: la app no sanitiza, pero la capa perimetral sí filtra ese patrón.

## Técnicas y tipos de prueba aplicados

| Técnica | Casos que la aplican |
|---|---|
| Pruebas funcionales | 01, 02, 03, 04, 15, 16, 20 |
| Pruebas negativas | 05, 06, 07, 08 |
| Pruebas de seguridad (autenticación) | 09, 10 |
| Pruebas de seguridad (inyección de contenido) | 13, 21 |
| Pruebas de límites (boundary) | 12, 17, 18 |
| Pruebas exploratorias | 11, 19 |
| Pruebas de paginación | 14 |
| Contract testing | 22 |

## Evidencia

Tres corridas del Collection Runner (evidencia/Modulo_API-test_run_1.json, Modulo_API-test_run_2.json, Modulo_API-test_run_3.json), con resultados idénticos entre sí. La colección completa (Modulo_API-postman_collection.json) se incluye para poder importarla y ejecutarla de forma independiente.
