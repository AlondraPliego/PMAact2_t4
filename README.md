# PMAact2_t4

**Instituto Tecnológico de Oaxaca**

Spring MVC - Vistas con Thymeleaf, DTOs y Manejo de Peticiones

**Materia**: Programación Web

**Profesora**: Adelina Martinez Nieto

**Alumna**: Pliego Mendez Alondra


## Objetivo

Que el estudiante comprenda el patrón MVC en Spring Boot usando Thymeleaf para renderizar vistas del lado del servidor, estructure datos con clases DTO, maneje parámetros de distintas formas (@RequestParam, @PathVariable, @ModelAttribute), configure valores externos con @Value, y pruebe peticiones POST con Postman — construyendo sobre una copia de su proyecto de la Actividad 1, sin modificar el original.

## Tecnologías

- JDK 25
- Spring Boot 4.1.0
- Maven
- Thymeleaf para el despliegue de páginas HTML

## Despliegue
- **Proyecto desplegado en VPS (Actividad 2):** http://165.22.6.118:8086/albumes/lista
- **Confirmación Actividad 1 sigue activa:** el proyecto de la Actividad 1 sigue corriendo en su puerto original (8083), sin modificaciones, funcionando en paralelo con esta Actividad 2 en el puerto 8086: http://165.22.6.118:8083/index

## DTO
Para la realización del proyecto opte por crear un DTO sobre Albumes que maneja los siguientes atributos:
1. titulo
2. artista
3. genero
4. cancion_principal
5. año
6. num_canciones
7. id

## 🔗 Endpoints

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/albumes/lista` | Muestra la lista completa de álbumes |
| GET | `/albumes/filtrar?genero=Kpop` | Filtra los álbumes por género |
| GET | `/albumes/añadir` | Muestra el formulario para registrar un álbum |
| POST | `/albumes/añadir` | Recibe y guarda los datos enviados desde el formulario |
| GET | `/albumes/detalle/{id}` | Muestra el detalle de un álbum utilizando su posición en la lista |
| POST | `/api/albumes/solicitud` | Recibe un álbum en formato JSON |

## Capturas de pantalla

### 1. Vista con listado (th:each funcionando)
Vista que recorre la lista de álbumes usando el objeto `Model` y la directiva `th:each`.

_![Listado de álbumes](img/Lista.png)_

### 2. Formulario con @ModelAttribute
Vista con formulario para capturar los datos de un nuevo álbum, procesados con `@ModelAttribute`.

**Formulario vacío:**

_![Formulario vacío](img/formEmpty.png)_

**Formulario después de enviarlo (mensaje de confirmación):**

_![Formulario enviado](img/formSend.png)_

**Datos almacenados localmente**

_![Corroborar datos](img/elementNuevo.png)_


### 3. Endpoint con @RequestParam
Resultado de filtrar la lista de álbumes por género usando `@RequestParam`.

_![Filtro por género](/img/Genero.png)_

### 4. Endpoint con @PathVariable
Vista de detalle de un álbum específico, obtenido mediante `@PathVariable`.

_![Detalle de álbum](/img/Detalles.png)_

### 5. Petición POST probada en Postman
Endpoint REST que recibe un objeto `AlbumDTO` vía `@RequestBody` y regresa JSON.

_![Petición POST en Postman](img/PostmanPrueba.png)_

**Codigo implementado**

_![DTO](img/CodePost.png)_

## Links endpoints GET

- http://165.22.6.118:8086/albumes/lista
- http://165.22.6.118:8086/albumes/a%C3%B1adir
- http://165.22.6.118:8086/albumes/filtrar?genero=Kpop
- http://165.22.6.118:8086/albumes/detalle/1

## Links endpoint POST

- http://165.22.6.118:8086/api/albumes/solicitud

### Formato para probar el envio de la solicitud

```json
{
  "titulo": "Wings",
  "artista": "BTS",
  "genero": "K-Pop",
  "cancion_principal": "Blood Sweat & Tears",
  "anio": 2016,
  "num_canciones": 15
}
```

---

