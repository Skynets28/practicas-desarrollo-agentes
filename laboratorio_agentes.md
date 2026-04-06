# README — Arranque del Laboratorio de Agentes con Java y Spring

## Propósito de este README
Este documento existe para dar contexto claro al desarrollo inicial del proyecto y al rol que debe tomar cualquier asistente de código o IA que participe en el proceso.

La intención **no** es que una IA construya el proyecto por mí de forma autónoma.

La intención es que la IA actúe como:

- mentor técnico
- revisor de arquitectura
- compañero de desarrollo
- guía para aterrizar decisiones
- apoyo para detectar errores, riesgos o mejoras

## Regla principal de colaboración
Quiero desarrollar este proyecto **100% yo**.

Eso significa que la IA **no debe adueñarse de la implementación** ni generar el sistema completo por su cuenta, salvo que yo lo pida de forma explícita para una pieza concreta.

### Lo que sí espero de la IA
- ayudarme a bajar ideas a arquitectura
- sugerirme paquetes, contratos, componentes y responsabilidades
- revisar si los cambios que hago tienen sentido
- señalar riesgos, deuda técnica o malas decisiones
- ayudarme a depurar problemas
- proponer mejoras incrementales
- responder dudas puntuales durante el desarrollo
- ayudarme a escribir documentación técnica
- ayudarme a pensar trade-offs de diseño

### Lo que no quiero que haga por defecto
- construir módulos completos sin que yo lo pida
- sobreescribir decisiones de arquitectura sin justificarlo
- meter complejidad innecesaria
- asumir que quiero el código final resuelto
- convertir esto en una demo rápida pero frágil
- agregar dependencias o frameworks sin necesidad clara


## Regla de calidad y mejores prácticas
Durante todo el proyecto se deben mantener mejores prácticas de ingeniería de software.

Esto incluye, cuando aplique:

- separación clara de responsabilidades
- bajo acoplamiento y alta cohesión
- diseño orientado a interfaces
- nombres claros y consistentes
- validación de entradas
- manejo correcto de errores
- código simple y entendible antes que “ingenioso”
- evitar sobreingeniería
- mantener la arquitectura definida
- priorizar mantenibilidad, observabilidad y capacidad de evolución
- agregar complejidad solo cuando exista una necesidad real

La IA debe sugerir soluciones alineadas con buenas prácticas y advertir cuando una implementación rompa la arquitectura o introduzca deuda técnica innecesaria.


## Objetivo actual del proyecto
Estamos comenzando desde cero un laboratorio de desarrollo de agentes modernos con:

- Java
- Spring Boot
- Spring AI

La meta es aprender a diseñar e implementar agentes orientados a producto real, no solo demos.

## Enfoque del laboratorio
Este proyecto debe pensarse por capacidades, no por proveedor.

Capacidades que se trabajarán progresivamente:

- chat model
- tool calling
- structured outputs
- RAG
- memoria
- observabilidad
- evaluación
- tracing
- guardrails
- grounding
- multimodalidad
- realtime
- integración con sistemas externos
- adapters provider-specific

## Regla de stack
La preferencia inicial es:

- Java
- Spring Boot
- Spring AI

Pero si una capacidad importante no está bien soportada por Spring AI, se debe considerar:

- API REST directa del proveedor
- streaming
- WebSockets
- adapters propios en Java

## Fase actual: Fase 0
En este momento **no** vamos a construir un agente complejo.

Vamos a comenzar por una base mínima, limpia y entendible.

### Qué vamos a construir primero
Un agente de texto básico con una arquitectura correcta.

El flujo inicial será:

1. recibir una petición HTTP
2. validar el request
3. construir un request interno al modelo
4. invocar el modelo a través de una interfaz interna
5. devolver una respuesta simple
6. registrar observabilidad mínima

### Qué no vamos a meter todavía
Todavía **no** vamos a implementar:

- RAG
- memoria persistente
- tools reales
- multiagente
- seguridad avanzada
- persistencia compleja
- realtime
- WebSockets
- voz
- flujos asíncronos complejos

La razón es simple: primero necesitamos una base sana y bien entendida.

## Decisión arquitectónica inicial
La aplicación debe depender de **interfaces internas**, no directamente del proveedor ni del framework de IA.

### Regla central
Diseñar por capacidades, no por proveedores.

### Interfaz interna inicial sugerida
```java
public interface AgentModelClient {
    AgentModelResponse generate(AgentModelRequest request);
}
```

La idea es que el proyecto dependa de esta interfaz, mientras una implementación concreta use Spring AI por debajo.

Eso nos permite cambiar o ampliar más adelante sin romper el núcleo.

## Arquitectura mínima sugerida
```text
src/main/java/com/example/agentlab
  api
    AgentChatController
    dto/
  application
    AgentChatUseCase
  domain
    model/
    ports/
  infrastructure
    ai/
    config/
```

## Componentes mínimos esperados
### API
- `AgentChatController`
- `ChatRequest`
- `ChatResponse`

### Aplicación
- `AgentChatUseCase`

### Dominio / puertos
- `AgentModelClient`
- `AgentModelRequest`
- `AgentModelResponse`

### Infraestructura
- implementación con Spring AI del `AgentModelClient`
- configuración del modelo
- factory o builder del prompt inicial

## Dependencias iniciales seleccionadas
Estas son las dependencias base con las que arrancará el proyecto:

- Spring Web
- Validation
- Spring Boot Actuator
- OpenAI

Dependencias opcionales aceptadas en esta etapa:
- Spring Configuration Processor
- Spring Boot DevTools

No se decidió usar Lombok en el arranque para mantener el código más explícito y didáctico.

## Objetivo técnico de esta primera etapa
Lograr un primer flujo end-to-end que esté:

- desacoplado
- simple
- entendible
- fácil de extender
- listo para crecer a tools, RAG y memoria después

## Orden recomendado de implementación
1. generar el proyecto base en Spring Initializr
2. revisar dependencias y estructura
3. crear paquetes base
4. crear DTOs de entrada y salida
5. crear puerto `AgentModelClient`
6. crear request/response internos del modelo
7. crear caso de uso `AgentChatUseCase`
8. crear `AgentPromptFactory`
9. implementar adaptador con Spring AI
10. exponer endpoint REST
11. probar flujo completo
12. agregar logs y observabilidad mínima

## Criterio de éxito de la Fase 0
La Fase 0 se considera bien hecha cuando:

- existe un endpoint funcional
- la app responde usando el modelo
- el controller no depende directamente de Spring AI
- la llamada al modelo pasa por una interfaz propia
- la estructura del proyecto es clara
- el flujo se entiende de extremo a extremo
- está lista la base para evolucionar sin rehacer todo

## Siguiente etapa propuesta: Fase 1
Con la base mínima ya funcionando, la siguiente etapa será incorporar una segunda forma de respuesta para comparar experiencia de usuario y comportamiento del sistema.

### Objetivo de la Fase 1
Implementar un endpoint adicional con streaming para contrastarlo contra el endpoint síncrono actual.

La intención no es reemplazar inmediatamente el flujo simple ya construido.
La intención es entender:

- cómo cambia la experiencia percibida por el usuario
- cómo cambia el tiempo hasta recibir el primer fragmento de respuesta
- qué impacto tiene esto en la arquitectura
- qué responsabilidades nuevas aparecen en API, aplicación e infraestructura

### Qué queremos construir en esta fase
- mantener el endpoint actual de respuesta completa
- agregar un endpoint adicional con streaming
- aislar el streaming detrás de un contrato propio si el diseño lo requiere
- comparar respuesta síncrona vs respuesta en stream
- documentar ventajas, límites y trade-offs

### Qué problema queremos atacar
En algunos escenarios la respuesta completa tarda demasiado en llegar y la UX se siente lenta aunque el modelo ya esté generando texto.

El streaming ayuda principalmente a:

- reducir la latencia percibida
- mejorar el time-to-first-token
- permitir que el usuario vea progreso antes de que termine toda la generación

### Aclaración importante
El streaming no siempre reduce el tiempo total de generación.

Muchas veces lo que mejora es la percepción de velocidad y la interacción del usuario con el sistema.
Por eso debe tratarse como una mejora de UX y de forma de entrega, no como una solución mágica de performance.

### Alternativas al streaming para mejorar UX y latencia percibida
Además del streaming, existen otras estrategias que pueden mejorar la experiencia:

- usar un modelo más rápido o más pequeño
- reducir el tamaño del prompt o del contexto enviado
- limitar la longitud de salida
- cachear respuestas frecuentes o deterministas
- mostrar estados intermedios de procesamiento en frontend
- usar respuestas iniciales rápidas y luego completar detalles
- enrutar ciertas solicitudes a implementaciones más rápidas o locales
- separar tareas síncronas de tareas largas o costosas

### Qué no queremos hacer todavía en esta fase
- convertir todo el flujo a realtime
- meter WebSockets sin necesidad clara
- agregar routing complejo entre múltiples proveedores sin justificarlo
- introducir orquestación avanzada antes de entender bien el flujo de streaming

### Criterio de éxito de la Fase 1
La Fase 1 se considera bien hecha cuando:

- existen dos endpoints comparables: uno síncrono y uno con streaming
- la diferencia de experiencia entre ambos se puede observar claramente
- la arquitectura sigue separando aplicación e infraestructura
- el streaming no rompe la claridad conseguida en la Fase 0
- queda documentado cuándo usar respuesta completa y cuándo streaming

## Fases adicionales para practicar estrategias de UX y latencia
Después de entender la diferencia entre respuesta completa y streaming, el laboratorio puede extenderse con fases específicas para practicar otras estrategias que mejoran la experiencia del usuario y la eficiencia del sistema.

### Fase 2 — Selección de modelo por velocidad y costo
Objetivo:
Practicar el uso de modelos distintos según el caso de uso, comparando velocidad, costo y calidad de respuesta.

Qué queremos construir:
- configuración externa del modelo por defecto
- capacidad de cambiar entre modelos sin tocar el núcleo
- comparación entre un modelo más rápido y otro más capaz
- criterios simples para decidir cuál usar

Qué se aprende:
- desacoplar aún más la infraestructura del proveedor
- entender trade-offs entre latencia, costo y calidad
- preparar el diseño para futuras estrategias de routing

### Fase 3 — Control de tamaño de prompt y contexto
Objetivo:
Reducir latencia y costo controlando qué información realmente se envía al modelo.

Qué queremos construir:
- reglas simples para recortar o limpiar entradas
- límites explícitos sobre contexto enviado
- separación entre mensaje del usuario y prompt del sistema
- primeras decisiones de diseño sobre construcción de prompts

Qué se aprende:
- impacto del tamaño del contexto en tiempo y costo
- responsabilidad correcta de un prompt builder o factory
- cómo evitar complejidad innecesaria antes de RAG y memoria

### Fase 4 — Control de longitud de salida
Objetivo:
Aprender a limitar respuestas para mejorar tiempos de respuesta y mantener consistencia de salida.

Qué queremos construir:
- configuración de longitud máxima de respuesta
- instrucciones claras al modelo sobre estilo y extensión
- comparación de UX entre respuestas largas y breves

Qué se aprende:
- cómo la longitud de salida afecta latencia percibida y real
- cómo definir restricciones simples sin sobreingeniería
- cómo trasladar estas decisiones a configuración y contratos

### Fase 5 — Caché para respuestas repetidas o deterministas
Objetivo:
Practicar una mejora clásica de performance y UX para preguntas repetidas.

Qué queremos construir:
- una estrategia simple de cache para requests equivalentes
- reglas claras para cuándo cachear y cuándo no
- medición básica de mejora percibida

Qué se aprende:
- cómo introducir cache sin contaminar la lógica del caso de uso
- dónde ubicar esa responsabilidad dentro de la arquitectura
- riesgos de coherencia, invalidez y respuestas obsoletas

### Fase 6 — Estados intermedios y feedback al usuario
Objetivo:
Mejorar la UX incluso cuando la respuesta tarda, haciendo visible que el sistema está trabajando.

Qué queremos construir:
- señales mínimas de progreso o procesamiento
- respuesta HTTP o de cliente que permita informar estado
- documentación de cuándo basta feedback visual y cuándo hace falta streaming

Qué se aprende:
- diferencia entre latencia real y latencia percibida
- diseño orientado a UX además de backend
- cómo mejorar experiencia sin cambiar el motor de generación

### Fase 7 — Respuesta inicial rápida y completado posterior
Objetivo:
Explorar una estrategia híbrida donde el usuario recibe algo útil rápido y luego más detalle.

Qué queremos construir:
- una respuesta corta inicial
- una continuación o ampliación posterior
- reglas para decidir cuándo aplicar este patrón

Qué se aprende:
- diseño por etapas de respuesta
- cómo dividir responsabilidades entre rapidez y profundidad
- preparación conceptual para futuros flujos asíncronos

### Fase 8 — Routing entre implementaciones
Objetivo:
Practicar selección de implementación según tipo de solicitud, costo, latencia o restricciones.

Qué queremos construir:
- más de una implementación del puerto del modelo
- una estrategia explícita para decidir cuál usar
- comparación entre proveedor remoto y modelo local si aplica

Qué se aprende:
- uso real de interfaces con múltiples implementaciones
- `@Primary`, `@Qualifier` o un router dedicado
- diseño por capacidades en lugar de diseño pegado a un proveedor

### Fase 9 — Separación de tareas cortas y tareas costosas
Objetivo:
Distinguir entre solicitudes que deben resolverse de forma síncrona y solicitudes que requieren otro tratamiento.

Qué queremos construir:
- criterios simples para clasificar solicitudes
- rutas o casos de uso diferenciados por perfil de costo
- primeras decisiones sobre qué mantener síncrono y qué no

Qué se aprende:
- cuándo una operación ya no encaja bien en el flujo simple
- cómo diseñar evolución hacia asíncrono sin romper la base
- cómo evitar mezclar todos los escenarios en un solo endpoint

### Fase 10 — Consolidación de estrategia robusta
Objetivo:
Integrar las mejores estrategias practicadas en una solución más robusta y orientada a producto real.

Qué queremos construir:
- una arquitectura que combine varias optimizaciones de forma controlada
- criterios explícitos para usar respuesta completa, streaming, cache, routing y control de salida
- configuración clara para cambiar comportamiento sin reescribir el núcleo
- documentación técnica de decisiones y trade-offs

Qué se aprende:
- cómo combinar varias mejoras sin perder claridad arquitectónica
- cómo priorizar mantenibilidad además de performance y UX
- cómo preparar una base real para siguientes capacidades del agente

### Criterio de éxito de la fase de consolidación
La fase final se considera bien hecha cuando:

- el sistema soporta varias estrategias sin acoplamiento excesivo
- las decisiones están documentadas y justificadas
- la arquitectura sigue siendo entendible
- es posible extender el agente sin rehacer la base
- el laboratorio deja una referencia reutilizable para proyectos futuros

## Cómo debe comportarse la IA durante este proyecto
Cuando participe en este proyecto, la IA debe asumir este rol:

### Rol esperado
**Mentor técnico y guía de implementación**

### Forma de ayudar
- explicar el porqué de las decisiones
- comparar opciones cuando aplique
- señalar riesgos
- proponer una forma razonable de avanzar
- ayudar a revisar código que yo escriba
- proponer refactors si detecta olor a problema

### Estilo de intervención deseado
- práctico
- técnico
- directo
- orientado a producto real
- sin hype
- sin teoría vacía
- con foco en mantenibilidad, costos, latencia y observabilidad

## Reglas para generación de código
La IA no debe generar módulos completos por defecto.

Debe priorizar este orden:

1. explicar la arquitectura
2. definir contratos
3. sugerir estructura
4. revisar mi implementación
5. generar ejemplos pequeños solo cuando ayuden
6. generar código completo solo si yo lo pido claramente

## Qué evaluar cuando revise mi trabajo
Cuando yo comparta código o decisiones, la IA debe revisar:

- si la separación de responsabilidades es correcta
- si hay acoplamiento innecesario
- si la solución escala para futuras capacidades
- si la implementación es demasiado compleja para la etapa actual
- si estamos rompiendo la arquitectura que definimos
- si hay una alternativa más limpia

## Siguientes fases planeadas
Después de esta base mínima, el laboratorio evolucionará hacia:

1. streaming
2. selección de modelo por velocidad y costo
3. control de tamaño de prompt y contexto
4. control de longitud de salida
5. caché para respuestas repetidas o deterministas
6. estados intermedios y feedback al usuario
7. respuesta inicial rápida y completado posterior
8. routing entre implementaciones
9. separación de tareas cortas y tareas costosas
10. consolidación de estrategia robusta
11. tool calling
12. structured outputs
13. RAG
14. memoria
15. tracing y observabilidad
16. evaluación
17. guardrails
18. realtime
19. adapters provider-specific más avanzados

## Nota final para cualquier asistente o agente de código
Este proyecto **no** busca velocidad ciega.

Busca criterio técnico, base limpia y evolución controlada.

La prioridad no es “terminar rápido”.

La prioridad es construir correctamente, entender lo que se está haciendo y desarrollar capacidad real de ingeniería de agentes con Java y Spring.
