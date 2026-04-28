# Sistema de Figuras Geométricas Dinámicas - Spring Boot + Groovy

## Descripción

Este proyecto implementa un sistema de figuras geométricas utilizando **Java + Spring Boot**, aplicando principios de Programación Orientada a Objetos (POO), reflexión, carga dinámica de clases y compilación en tiempo de ejecución con **Groovy**.

La aplicación permite:

* Instanciar figuras geométricas a partir del nombre de la clase
* Enviar parámetros dinámicamente en tiempo de ejecución
* Calcular automáticamente área y perímetro
* Cargar nuevas figuras mediante scripts Groovy sin recompilar el proyecto
* Simular consumo de un servicio externo que devuelve nuevas figuras dinámicas

---

# Arquitectura del Sistema

## Flujo de resolución de figuras

Cuando llega una solicitud como:

```json
{
  "clase": "Circulo",
  "parametros": {
    "radio": 5
  }
}
```

el sistema sigue este orden:

### Paso 1

Busca si existe como clase Java nativa

→ `Circulo`, `Cuadrado`, `Rectangulo`, `Triangulo`

---

### Paso 2

Busca si existe como archivo:

```text
resources/scripts/Pentagono.groovy
```

---

### Paso 3

Consulta un servicio externo simulado

```text
GET /api/externo/figura/{nombre}
```

y compila el código Groovy recibido

---

### Paso 4

Si no existe, devuelve error controlado

---

# Figuras Disponibles

## Figuras Java Nativas

* Cuadrado
* Circulo
* Rectangulo
* Triangulo

---

## Figuras Groovy Externas Simuladas

* Pentagono
* Hexagono
* Rombo

---

# Endpoints Disponibles

---

## GET `/api/health`

Verifica que la API está funcionando

### Respuesta

```json
{
  "estado": "OK",
  "mensaje": "Sistema de Figuras Geométricas funcionando"
}
```

---

## GET `/api/figuras`

Lista todas las figuras disponibles

### Respuesta

```json
{
  "figuras": [
    "Cuadrado",
    "Circulo",
    "Rectangulo",
    "Triangulo",
    "Pentagono",
    "Hexagono",
    "Rombo"
  ],
  "total": 7
}
```

---

## POST `/api/figura/calcular`

Calcula área y perímetro dinámicamente

### Request

```json
{
  "clase": "Circulo",
  "parametros": {
    "radio": 5
  }
}
```

---

### Response

```json
{
  "figura": "Circulo (radio=5.0)",
  "perimetro": 31.42,
  "area": 78.54,
  "origen": "JAVA_NATIVO"
}
```

---

## GET `/api/externo/figuras`

Lista figuras externas disponibles

---

## GET `/api/externo/figura/{nombre}`

Devuelve el código Groovy de una figura externa

Ejemplo:

```text
/api/externo/figura/Pentagono
```

---

---
