# Prueba Técnica QA — Makers

## 📌 Descripción

Repositorio correspondiente a la prueba técnica para la posición de **QA Full Stack**.

El objetivo de esta prueba es demostrar conocimientos y buenas prácticas en:

* Diseño y ejecución de casos de prueba.
* Análisis de escenarios funcionales.
* Identificación y documentación de defectos.
* Pruebas de APIs REST.
* Automatización de pruebas.
* Validación de resultados y evidencias.
* Organización y documentación de un proyecto de QA.

---

## 📂 Estructura del proyecto

El proyecto se encuentra organizado en tres módulos principales:

```text
prueba-tecnica-makers/
│
├── Modulo API/
│   ├── Evidencias/
│   ├── Casos de prueba Api.md
│   └── Modulo API - reqres.in.postman_collection.json
│
├── Modulo Funcional/
│   ├── Casos de prueba.md
│   ├── Escenarios de pruebas.md
│   └── Reporte de bugs.md
│
└── Modulo de Automatizacion/
    └── makers-smoke-test/
        ├── src/
        ├── Evidencia/
        ├── pom.xml
        └── resultado.txt
```

---

# 🔌 Módulo API

En este módulo se realizan pruebas sobre la API de **ReqRes**.

### Incluye:

* Diseño de casos de prueba.
* Validación de endpoints.
* Pruebas positivas y negativas.
* Validación de códigos de respuesta HTTP.
* Validación de estructura y contenido del response.
* Validación de datos.
* Evidencias de ejecución.
* Colección de Postman.

### Herramienta utilizada

* Postman

### Casos de prueba

Los casos de prueba se encuentran documentados en:

`Modulo API/Casos de prueba Api.md`

### Colección Postman

La colección utilizada para ejecutar las pruebas se encuentra en:

`Modulo API/Modulo API - reqres.in.postman_collection.json`

---

# 🧪 Módulo Funcional

Este módulo contiene el análisis funcional de la aplicación evaluada.

### Incluye:

* Identificación de escenarios de prueba.
* Diseño de casos de prueba.
* Casos positivos.
* Casos negativos.
* Validaciones funcionales.
* Identificación y documentación de bugs.

### Documentación

**Casos de prueba**

`Modulo Funcional/Casos de prueba.md`

**Escenarios de prueba**

`Modulo Funcional/Escenarios de pruebas.md`

**Reporte de bugs**

`Modulo Funcional/Reporte de bugs.md`

---

# 🤖 Módulo de Automatización

Este módulo contiene la implementación de pruebas automatizadas para validar los principales flujos de la aplicación (SauceDemo).

Proyecto:

`Modulo de Automatizacion/makers-smoke-test/`

### Objetivo

Automatizar los escenarios principales identificados durante el análisis funcional, priorizando los flujos críticos y de mayor impacto: login exitoso, login fallido y validación de campos obligatorios.

### Incluye

* Pruebas automatizadas con SerenityBDD.
* Assertions para validar resultados esperados.
* Validación de flujos principales.
* Smoke tests.
* Estructura orientada al mantenimiento y reutilización.

---

# 🛠️ Tecnologías y herramientas

| Área               | Herramienta   |
| ------------------ | ------------- |
| Gestión del código | Git           |
| Repositorio        | GitHub        |
| API Testing        | Postman       |
| Automatización     | SerenityBDD   |
| Lenguaje           | Java          |
| Gestor de build    | Maven         |
| Documentación      | Markdown      |

---

# 🏗️ Estructura de automatización

El proyecto de automatización utiliza SerenityBDD sobre Java y Maven.

La estructura principal es:

```text
makers-smoke-test/
├── src/test/
│   ├── java/com/makerspay/
│   │   ├── pages/            (interacciones con la aplicación)
│   │   ├── stepdefinitions/  (lógica de las pruebas)
│   │   └── runners/          (ejecución de la suite)
│   └── resources/
│       ├── features/         (escenarios en Gherkin)
│       └── serenity.conf
├── Evidencia/
├── pom.xml
└── resultado.txt
```

La automatización mantiene una separación entre la lógica de las pruebas (step definitions), las interacciones con la aplicación (page objects) y los escenarios (features en Gherkin).

---

# ▶️ Ejecución

## API Testing

1. Descargar o clonar el repositorio.

2. Abrir Postman.

3. Importar la colección ubicada en:

```text
Modulo API/Modulo API - reqres.in.postman_collection.json
```

4. Ejecutar los requests de la colección.

5. Revisar las validaciones configuradas en cada request.

---

## Automatización

Ingresar al proyecto:

```bash
cd "Modulo de Automatizacion/makers-smoke-test"
```

Ejecutar las pruebas con Maven:

```bash
mvn clean test
```

Al finalizar, el reporte de Serenity se genera en `target/site/serenity/index.html`. Una copia de este reporte (evidencia de la última ejecución) se encuentra ya disponible en:

```text
Modulo de Automatizacion/makers-smoke-test/Evidencia/index.html
```

---

# 📊 Evidencias

**Módulo API:** las evidencias de ejecución (3 corridas del Collection Runner de Postman) se encuentran en:

```text
Modulo API/Evidencias/
```

**Módulo de Automatización:** el reporte HTML generado por Serenity, con el detalle y resultado de cada test ejecutado, se encuentra en:

```text
Modulo de Automatizacion/makers-smoke-test/Evidencia/index.html
```

Estas evidencias permiten relacionar los resultados obtenidos con los casos de prueba documentados.

---

# 🐞 Reporte de defectos

Los defectos encontrados durante la ejecución de las pruebas funcionales se encuentran documentados en:

```text
Modulo Funcional/Reporte de bugs.md
```

Cada defecto contiene información relevante para facilitar su análisis y reproducción.

---

# 🎯 Estrategia de pruebas

La estrategia utilizada contempla diferentes niveles de validación:

```text
                    Prueba Técnica QA
                           │
             ┌─────────────┼─────────────┐
             │             │             │
          API Testing   Funcional    Automatización
             │             │             │
        Postman        Casos de       Smoke Tests
                       prueba         Assertions
             │             │             │
             └─────────────┼─────────────┘
                           │
                    Evidencias / Bugs
```

Se priorizaron los escenarios de mayor impacto para validar tanto el comportamiento funcional como la integración mediante APIs y la estabilidad de los flujos principales.

---

# 📋 Criterios considerados

Durante la ejecución se consideraron, entre otros, los siguientes aspectos:

* Comportamiento esperado.
* Flujos principales.
* Casos positivos y negativos.
* Validaciones de campos.
* Datos obligatorios.
* Datos inválidos.
* Casos límite.
* Respuestas HTTP.
* Integridad de la información.
* Mensajes de error.

---

# 👩‍💻 Autora

**Aide Zavala Torres**

Software Engineer | QA / Test Automation

Repositorio desarrollado como parte de una prueba técnica para **Makers**.
