# Agent Lab

Repositorio público para construir y documentar, paso a paso, un laboratorio de agentes con Java, Spring Boot y Spring AI.

## Sobre el proyecto

Este proyecto existe para practicar cómo diseñar agentes con una base más cercana a un producto real que a una demo rápida.

El objetivo no es solo "conectar un modelo y responder texto". El objetivo es trabajar de forma incremental una arquitectura que permita introducir nuevas capacidades sin romper el núcleo de la aplicación.

El laboratorio se centra en desarrollar criterio técnico sobre:

- diseño por capas
- desacoplamiento entre aplicación e infraestructura
- integración limpia con proveedores de IA
- decisiones de UX, latencia y costo
- evolución progresiva hacia capacidades más avanzadas

## Qué estoy construyendo

Este repositorio documenta la evolución de un agente backend construido con:

- Java 21
- Maven
- Spring Boot
- Spring AI
- OpenAI

La idea es comenzar con un flujo mínimo, entendible y desacoplado, y luego extenderlo por fases para incorporar streaming, selección de modelo, optimización de prompts, tools, RAG, memoria y otras capacidades.

## Enfoque arquitectónico

La regla principal del proyecto es:

**diseñar por capacidades, no por proveedor**

Eso significa que la lógica principal de la aplicación no debería depender directamente del proveedor de IA ni de su SDK, sino de contratos internos que representen capacidades del sistema.

Ejemplos de esas capacidades:

- generación de texto
- streaming de respuesta
- selección de modelo
- ejecución de tools
- retrieval / grounding
- memoria
- observabilidad

Con este enfoque, la infraestructura puede cambiar con el tiempo sin obligar a rehacer el núcleo.

## Estado actual

Actualmente el laboratorio ya incluye una base funcional para:

- chat síncrono vía HTTP
- chat con streaming
- selección simple de modelo por perfil (`fast` / `quality`)

La aplicación está organizada para separar:

- `api`: transporte HTTP y DTOs
- `application`: casos de uso
- `domain`: contratos y modelos internos
- `infrastructure`: integración con Spring AI y configuración

## Estructura base

```text
src/main/java/com/ca/agent
  api
    dto/
  application
  domain
    model/
    ports/
  infrastructure
    ai/
    config/
```

## Qué busca este repositorio

Este proyecto me sirve para explorar preguntas como:

- ¿cómo estructurar correctamente un agente en Java?
- ¿cómo evitar acoplar el núcleo al proveedor de IA?
- ¿cómo introducir nuevas capacidades sin rehacer la base?
- ¿cómo mejorar UX, latencia y costo de forma incremental?
- ¿cómo pasar de un chat simple a un agente más robusto?

## Roadmap

Las capacidades se están trabajando de forma progresiva. Algunas fases del laboratorio son:

1. base mínima de chat
2. streaming
3. selección de modelo por perfil
4. control de tamaño de prompt y contexto
5. control de longitud de salida
6. caché
7. feedback intermedio al usuario
8. routing entre implementaciones
9. tools
10. RAG
11. memoria
12. tracing y observabilidad
13. guardrails
14. realtime

## Ejecución local

Define la API key:

```bash
export OPENAI_API_KEY=tu_api_key
```

Inicia la aplicación:

```bash
./mvnw spring-boot:run
```

## Nota final

La prioridad de este repositorio no es velocidad ciega.

La prioridad es construir con claridad, entender cada decisión y dejar una base reutilizable para futuros proyectos de agentes con Java y Spring.
