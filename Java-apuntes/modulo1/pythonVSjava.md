# Python vs Java: desarrollar con IA e incorporar IA al producto

Lectura complementaria del [módulo 1 de Java](java_modulo1_apuntes_ampliados.md). Fecha de revisión: 2 de diciembre de 2026.

**Objetivo:** entender por qué Python aparece con tanta frecuencia en proyectos de IA y cuándo preferir una base Python, una base Java o una combinación. El análisis se centra en software desarrollado con ayuda de IA y en aplicaciones que incorporan asistentes, modelos o automatizaciones inteligentes.

**Qué significa «mayoría»:** hablamos principalmente del código propio del backend y de sus procesos, no de contar líneas de todas las bibliotecas instaladas. Una aplicación con backend Python puede utilizar una interfaz TypeScript, SQL en la base de datos y bibliotecas de cálculo nativas. La llamaremos «mayoritariamente Python» por dónde se implementa y mantiene la mayor parte de su comportamiento propio.

Los escenarios son propuestas razonadas bajo condiciones explícitas. Las capacidades de las bibliotecas se apoyan en documentación oficial; las preferencias de arquitectura son valoraciones, no resultados de una comparativa de rendimiento ni una clasificación universal de lenguajes.

## Índice

1. [La pregunta útil: qué necesita el proyecto](#1-la-pregunta-útil-qué-necesita-el-proyecto)
2. [Dos usos distintos de la IA](#2-dos-usos-distintos-de-la-ia)
3. [Por qué Python resulta tan práctico en IA](#3-por-qué-python-resulta-tan-práctico-en-ia)
4. [Qué aporta Java y cuándo se aprecia](#4-qué-aporta-java-y-cuándo-se-aprecia)
5. [Qué cambia cuando una IA ayuda a programar](#5-qué-cambia-cuando-una-ia-ayuda-a-programar)
6. [Herramientas para aplicaciones con modelos](#6-herramientas-para-aplicaciones-con-modelos)
7. [Mapa de escenarios y preferencia inicial](#7-mapa-de-escenarios-y-preferencia-inicial)
8. [Ejemplos donde preferiría una mayoría Python](#8-ejemplos-donde-preferiría-una-mayoría-python)
9. [Ejemplos donde preferiría una mayoría Java](#9-ejemplos-donde-preferiría-una-mayoría-java)
10. [Cuándo combinar ambos y cuándo evitarlo](#10-cuándo-combinar-ambos-y-cuándo-evitarlo)
11. [El mismo asistente visto con las dos opciones](#11-el-mismo-asistente-visto-con-las-dos-opciones)
12. [Cómo decidir antes de que un agente elija el stack](#12-cómo-decidir-antes-de-que-un-agente-elija-el-stack)
13. [Qué comprobar en un desarrollo asistido por IA](#13-qué-comprobar-en-un-desarrollo-asistido-por-ia)
14. [Aplicación a tu aprendizaje y tus proyectos](#14-aplicación-a-tu-aprendizaje-y-tus-proyectos)
15. [Ideas que conviene corregir](#15-ideas-que-conviene-corregir)
16. [Fuentes y alcance de las afirmaciones](#16-fuentes-y-alcance-de-las-afirmaciones)

## 1. La pregunta útil: qué necesita el proyecto

Python y Java son lenguajes de propósito general capaces de construir aplicaciones complejas. La frase «Java tiene más funcionalidades» no permite decidir por sí sola cuál encaja mejor: puede estar mezclando características del lenguaje, bibliotecas, herramientas, velocidad o preferencias de quien enseña.

Conviene separar cuatro preguntas:

| Pregunta | Qué estás comparando |
|---|---|
| ¿Cómo expreso y compruebo las reglas del programa? | Lenguaje, sistema de tipos y herramientas de análisis. |
| ¿Qué piezas puedo aprovechar sin construirlas desde cero? | Bibliotecas, frameworks e integraciones. |
| ¿Cuánto tarda y qué recursos consume? | Implementación concreta, datos, infraestructura y mediciones. |
| ¿Quién lo mantiene y cómo lo despliega? | Equipo, experiencia, proceso de trabajo y operación. |

Java hace explícitos muchos contratos y los utiliza durante la compilación. Python permite expresar con poca preparación muchas tareas de automatización y análisis. Ambos requieren diseño, comprobaciones y mantenimiento.

En los primeros programas de Java se nota especialmente la estructura: paquete, clase, método de entrada, tipos y sentencias. Parte de esa estructura aporta más cuando hay módulos que deben colaborar y cambios que deben conservar contratos. Aun así, escribir más caracteres no implica que una aplicación haga más cosas.

Tampoco hay que convertir «en mis proyectos aparece mucho Python» en una afirmación sobre todo el software. Tus proyectos se concentran en automatización, datos e IA; el entorno de una aplicación de navegador, un servicio empresarial ya existente o un dispositivo puede llevar a otras decisiones.

## 2. Dos usos distintos de la IA

### 2.1. Desarrollar software con ayuda de IA

Utilizas un asistente de programación para analizar requisitos, escribir código, proponer pruebas o revisar cambios. El programa resultante puede funcionar sin ningún modelo de IA en su ejecución.

Ejemplo: una IA te ayuda a construir una aplicación de reservas que aplica reglas normales y guarda citas en una base de datos. Esa aplicación puede ser Python, Java u otro lenguaje y no tener ningún chat ni modelo dentro.

### 2.2. Incorporar IA como parte de la aplicación

El producto utiliza un modelo cuando funciona: interpreta una consulta, busca información para responder, clasifica documentos, transcribe audio o propone una acción.

Ejemplo: un asistente consulta el estado de una reserva y redacta una respuesta. Aquí existe una integración con IA, tanto si el código lo escribió una persona como si intervino un agente de desarrollo.

| Situación | IA durante el desarrollo | IA durante el funcionamiento |
|---|---|---|
| Gestor de reservas programado con un asistente de código. | Sí. | Puede que no. |
| Asistente documental programado manualmente. | Puede que no. | Sí. |
| Asistente documental construido con un agente de desarrollo. | Sí. | Sí. |

**Consecuencia práctica:** utilizar IA para escribir código no determina el lenguaje. Incorporar un modelo al producto tampoco obliga a utilizar el lenguaje con el que se entrenó ese modelo.

## 3. Por qué Python resulta tan práctico en IA

### 3.1. El ecosistema reduce el trabajo necesario

En un proyecto de IA necesitas operaciones alrededor del modelo: preparar datos, transformar formatos, evaluar resultados y repetir experimentos. Python dispone de herramientas que encajan con ese recorrido.

NumPy proporciona arrays y operaciones científicas; scikit-learn reúne herramientas de aprendizaje automático y evaluación; PyTorch permite trabajar con redes y operaciones sobre tensores. Son capacidades de sus bibliotecas, no instrucciones que el lenguaje Python incluya por sí solo. Véanse [NumPy](https://numpy.org/doc/stable/user/whatisnumpy.html), [scikit-learn](https://scikit-learn.org/stable/getting_started.html) y [PyTorch](https://docs.pytorch.org/docs/2.15/notes/extending.html).

Esto favorece un círculo de adopción: cuando una comunidad trabaja con unas estructuras y herramientas, resulta atractivo que los ejemplos y componentes siguientes las utilicen también. Es una explicación del efecto del ecosistema, no una medida de cuánto «prefiere» Python cada asistente de programación.

### 3.2. La experimentación tiene mucho peso

En un proyecto exploratorio cambias datos, pruebas una transformación, inspeccionas una salida y ajustas la hipótesis. Poder ejecutar fragmentos y trabajar con representaciones cercanas a listas, diccionarios y tablas puede reducir el esfuerzo de cada prueba.

Ese ahorro importa especialmente cuando aún no sabes cuál será la solución. El tiempo de investigar un error de recuperación documental puede valer más que ahorrar unas milésimas en una función que solo organiza la petición.

La rapidez de experimentar no exime de ordenar el proyecto cuando empieza a estabilizarse. Las funciones de prueba, los contratos y la separación de responsabilidades siguen siendo necesarios si el prototipo se convierte en un servicio mantenido.

### 3.3. Python puede coordinar cálculo que se ejecuta en otras capas

Una operación escrita desde Python puede entrar en código compilado y en núcleos especializados de CPU o GPU. NumPy documenta que muchas operaciones se ejecutan en código compilado; PyTorch tiene componentes nativos e implementaciones para distintos dispositivos. Por tanto, el coste no equivale siempre al de recorrer millones de elementos con un bucle ordinario del intérprete. Véanse [NumPy](https://numpy.org/doc/stable/user/whatisnumpy.html) y [extensión y despacho de PyTorch](https://docs.pytorch.org/docs/2.15/notes/extending.html).

Ejemplo conceptual: tu programa prepara un tensor, solicita una operación y recoge su resultado. El trabajo numérico puede ejecutarse fuera del recorrido de instrucciones Python que has escrito para organizarlo.

Eso tampoco convierte cualquier programa Python en rápido: leer mal los datos, repetir llamadas, copiar arrays innecesariamente o escribir un bucle costoso puede seguir dominando el tiempo. Hay que medir la parte concreta.

### 3.4. Entrenar, ejecutar y consumir un modelo son decisiones distintas

| Trabajo | Qué puede inclinar la decisión |
|---|---|
| Investigar o ajustar un modelo. | Bibliotecas de entrenamiento, evaluación y tratamiento de datos. |
| Ejecutar un modelo local. | Motor de inferencia, hardware y forma de integrarlo. |
| Consumir un modelo mediante una API. | Integración con la aplicación, contratos, operación y SDK disponible. |

Un asistente que envía una petición a un modelo remoto no está entrenando la red dentro de su backend. El servicio puede recibir la petición desde distintos lenguajes. En ese caso, conviene estudiar dónde están el tiempo y el coste: modelo, red, consultas, recuperación y procesamiento local.

## 4. Qué aporta Java y cuándo se aprecia

### 4.1. Contratos comprobados por el compilador

Java tiene tipado estático: los tipos de variables y expresiones se conocen durante la compilación. Eso permite detectar ciertas incompatibilidades antes de ejecutar el programa. La [especificación del lenguaje](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html) describe esta propiedad.

Si cambias el tipo de una respuesta que utilizan varias partes de la aplicación, el compilador puede señalar usos que ya no encajan. Es una ayuda valiosa para cambios amplios; no demuestra que la regla de negocio sea correcta.

Python admite anotaciones y comprobadores estáticos, pero sus anotaciones no se imponen automáticamente por el entorno de ejecución. La [documentación de typing](https://docs.python.org/3/library/typing.html) distingue ese papel de las herramientas. Al recibir datos de una API o de un modelo, ambos lenguajes necesitan validaciones acordes con el problema.

### 4.2. Continuidad con una plataforma que ya funciona

Si la organización tiene servicios Java, autenticación integrada, pruebas, despliegues y personas que los mantienen, añadir una capacidad a esa base puede ser más sencillo que abrir otro servicio en otro lenguaje.

Ese beneficio procede del contexto. No significa que una empresa grande tenga prohibido Python ni que una aplicación Python tenga que reescribirse al crecer.

### 4.3. Un recorrido de desarrollo y pruebas compartido

El ecosistema Java ofrece herramientas de construcción, pruebas e integración. Por ejemplo, Spring Boot documenta soporte específico para probar aplicaciones. Es una pieza de su entorno de trabajo, no una garantía de que cualquier proyecto Spring esté bien probado. Véase [Testing en Spring Boot](https://docs.spring.io/spring-boot/reference/testing/index.html).

Cuando el equipo ya domina ese recorrido, puede mantener la integración de IA junto al resto de su aplicación. En una aplicación nueva también puede ser una razón válida, si hay una necesidad duradera de ese entorno y experiencia para operarlo.

## 5. Qué cambia cuando una IA ayuda a programar

### 5.1. Se reduce parte del esfuerzo de escribir estructura

Un asistente puede redactar clases, adaptadores, declaraciones y pruebas. Eso puede reducir la diferencia de esfuerzo inicial que notas entre escribir un ejemplo pequeño en Python y su estructura clásica en Java.

Sin embargo, alguien debe revisar el resultado y mantenerlo. Si la IA genera una arquitectura con muchas capas que no comprendes, el coste posterior puede aumentar aunque haya sido rápido producir los archivos.

Para un desarrollo asistido por IA, la pregunta útil es: **¿en qué lenguaje y estructura puedo comprobar y sostener esta aplicación, con la ayuda de herramientas y de otras personas cuando haga falta?**

### 5.2. El compilador es una comprobación adicional

En Java, una referencia a un método inexistente o una incompatibilidad de tipos puede impedir la compilación. Ese feedback ayuda a corregir parte del código propuesto por una IA.

También puede compilar perfectamente un programa que calcula mal un descuento, consulta documentos de otro usuario o reserva dos veces la misma plaza. Esas propiedades necesitan pruebas y controles del propio sistema.

En Python conviene integrar las herramientas de análisis que hayas elegido, además de pruebas y validación de datos. Una anotación de tipos escrita por la IA sigue siendo una declaración que otras herramientas deben comprobar; no equivale a una validación automática de toda entrada.

| Comprobación | Java | Python |
|---|---|---|
| Coherencia de tipos en el código. | El compilador aporta una comprobación central, con los límites de su sistema de tipos. | Los comprobadores estáticos y anotaciones pueden cubrir parte de esa necesidad. |
| Dependencias y versiones reales. | Hay que verificar que existen y que encajan. | Hay que verificar que existen y que encajan. |
| Datos devueltos por un modelo. | Requieren interpretar y validar contenido y estructura. | Requieren interpretar y validar contenido y estructura. |
| Cumplimiento del requisito. | Requiere pruebas que representen ese requisito. | Requiere pruebas que representen ese requisito. |
| Calidad de una respuesta RAG. | Requiere evaluación sobre consultas y documentos. | Requiere evaluación sobre consultas y documentos. |

### 5.3. Una propuesta automática de stack es un punto de partida

Si pides «construye un asistente con IA», Python puede ser una propuesta razonable por las bibliotecas y los ejemplos disponibles. Eso no demuestra que el agente haya comparado el coste de todas las alternativas para tu proyecto.

Debe recibir información sobre el repositorio, el equipo, las integraciones y las restricciones. Si una aplicación ya es Java, o ya es Python, continuar coherentemente con ella suele merecer consideración antes de cambiar de lenguaje.

En tu trabajo con desarrollo guiado por especificaciones, los criterios de aceptación, las restricciones de arquitectura y los comandos de comprobación deberían estar escritos. Así la elección no depende de la preferencia que aparezca en la primera respuesta del modelo.

## 6. Herramientas para aplicaciones con modelos

Para construir un asistente necesitas piezas como comunicación con el modelo, recuperación documental, herramientas, persistencia, identificación del usuario y evaluación. El lenguaje es una capa de esa estructura.

| Ecosistema | Ejemplos documentados | Qué demuestra |
|---|---|---|
| Python científico | NumPy, scikit-learn, PyTorch. | Dispone de herramientas especializadas para datos, modelos y cálculo. |
| Python para servicios | FastAPI, entre otras opciones. | Puede ofrecer APIs con soporte de tipos, validación y documentación. |
| Java para integrar IA | Spring AI. | Ofrece integración con modelos, embeddings, herramientas, recuperación y otras piezas. |
| Java para asistentes y agentes | LangChain4j. | Ofrece componentes para modelos, herramientas, RAG y agentes. |

Capacidades verificables: [FastAPI](https://fastapi.tiangolo.com/features/), [Spring AI](https://docs.spring.io/spring-ai/reference/) y [LangChain4j](https://docs.langchain4j.dev/).

La lista ilustra opciones y no obliga a instalar todos esos frameworks. Si bastan unas llamadas bien definidas a una API, quizá no necesites un framework de agentes. Las dependencias deben aportar una utilidad concreta a tu sistema.

Tampoco conviene equiparar «se admite el proveedor» con «todas sus funciones están cubiertas». Para una integración real se comprueban las funciones y versiones que necesita ese proyecto: streaming, salidas estructuradas, herramientas, audio o cualquier otra capacidad específica.

## 7. Mapa de escenarios y preferencia inicial

Las preferencias de esta tabla dependen de las condiciones indicadas. «Cambiaría si» permite ver que no se trata de reglas fijas.

| Caso | Base que preferiría | Razón principal | Cambiaría si… |
|---|---|---|---|
| Pipeline editorial nuevo con mucho procesamiento de documentos y experimentación. | Mayoría Python. | Aprovechar herramientas de datos y cambiar el recorrido con rapidez. | La pieza debe integrarse dentro de una plataforma ya mantenida en otro lenguaje. |
| Pruebas y ajuste de un clasificador propio. | Mayoría Python en la parte de datos y modelos. | El trabajo gira alrededor de preparación, entrenamiento y evaluación. | Solo se necesita consumir un modelo ya desplegado desde otra aplicación. |
| Asistente RAG pequeño para validar una idea desde cero. | Mayoría Python, si es el entorno que dominas y tiene las integraciones necesarias. | Reducir esfuerzo de exploración y operación inicial. | El equipo domina Java o las integraciones críticas están resueltas allí. |
| Aplicación de citas ya construida en Python, a la que se añade un asistente. | Mantener mayoría Python. | Conservar reglas y servicios existentes. | Una restricción concreta exige otro componente. |
| Asistente dentro de un portal de empleados Java. | Mayoría Java. | Reutilizar identidad, permisos, servicios y despliegue. | El trabajo principal se desplaza a una pieza de datos o modelos que exige otro entorno. |
| Asistente que consulta pedidos y solicita cambios en un sistema Java existente. | Mayoría Java. | Mantener las operaciones del negocio junto a sus reglas actuales. | El sistema permite una integración externa simple y mantenerla tiene menor coste real. |
| Plataforma nueva de larga duración con un equipo Java y uso de modelos por API. | Mayoría Java. | Alinearse con el equipo y su operación; no exige entrenamiento local. | El equipo y la carga real de trabajo cambian hacia un ecosistema de datos diferente. |
| Procesamiento de grandes lotes en una infraestructura Java ya operativa. | Mayoría Java, si las bibliotecas y las mediciones lo respaldan. | Reutilización y continuidad operativa. | El cuello de botella o la biblioteca necesaria favorecen otra implementación. |
| Aplicación Java con un componente especializado de audio o modelos mantenido en Python. | Java como base y un componente Python delimitado. | Cada parte aprovecha una capacidad que necesita realmente. | El segundo componente solo duplica una llamada que Java ya puede hacer directamente. |

## 8. Ejemplos donde preferiría una mayoría Python

### 8.1. Tu pipeline editorial desde una base nueva

**Situación:** recibir una entrevista o una transcripción, limpiar texto, identificar fuentes, preparar borradores y exportar resultados para revisión. El recorrido todavía cambia con frecuencia y quieres evaluar qué pasos aportan valor.

**Distribución propuesta:** Python para procesamiento, coordinación de los pasos, adaptadores de modelos y trabajos de evaluación; una interfaz web podría utilizar TypeScript y una base relacional, SQL.

**Por qué:** el centro del trabajo está en manipular datos y experimentar con transformaciones. Puedes estudiar cada función por separado antes de construir una interfaz compleja. La ventaja vendría de las herramientas y de tu capacidad para revisar ese código.

**Condición para reconsiderarlo:** si ese pipeline debe convertirse en una función interna de un gestor editorial Java que ya mantiene permisos, usuarios y publicación, valoraría añadir la función allí o definir una integración pequeña, en vez de reconstruir la plataforma completa.

### 8.2. Investigar un clasificador de documentos

**Situación:** tienes ejemplos etiquetados, quieres comparar distintas preparaciones y modelos y necesitas medir resultados sobre datos separados.

**Distribución propuesta:** mayoría Python en preparación, entrenamiento, evaluación y experimentos. La forma de servir el modelo se decidiría después según la aplicación que lo consuma.

**Por qué:** la tarea requiere un ecosistema de aprendizaje automático y un recorrido repetible de investigación. Aquí el modelo es parte del trabajo que desarrollas, no solo una API remota a la que envías un texto. Scikit-learn documenta precisamente ese conjunto de herramientas de ajuste, transformación y evaluación.

**Condición para reconsiderarlo:** cuando el modelo ya está disponible y solo necesitas consultar sus predicciones, el backend principal puede conservar el lenguaje del resto de la aplicación.

### 8.3. Probar un asistente documental para un negocio pequeño

**Situación:** quieres validar si un asistente sobre manuales y preguntas habituales responde bien antes de invertir en una plataforma grande. No hay un backend previo que debas respetar.

**Distribución propuesta:** un backend Python con un recorrido de ingesta y recuperación sencillo, una API y una interfaz pequeña. Las operaciones del asistente se mantienen explícitas y comprobables.

**Por qué:** bajo el supuesto de que tú revisas mejor Python y las integraciones elegidas están disponibles, puede reducirse el coste de aprender varias herramientas a la vez. El prototipo debe medir respuestas y utilidad, no el número de componentes que instala.

**Condición para reconsiderarlo:** si el equipo receptor trabaja en Java y asumirá el mantenimiento, una base Java desde el principio puede evitar una entrega difícil de sostener. Que la empresa sea pequeña no impide elegir Java.

### 8.4. Añadir IA a una aplicación Python existente

**Situación:** una aplicación de citas ya gestiona agenda, usuarios y notificaciones. Quieres que un asistente interprete una petición y proponga una reserva o consulte disponibilidad.

**Distribución propuesta:** conservar el backend Python y añadir un adaptador de modelo que llame a las operaciones existentes. La comprobación de disponibilidad y la creación efectiva de la reserva permanecen en los servicios que ya aplican sus reglas.

**Por qué:** cambiar de lenguaje solo por añadir un chat aumentaría el trabajo sin demostrar un beneficio. La capacidad de verificar una reserva depende de sus reglas, transacciones y permisos, no de haber reescrito el backend.

**Condición para reconsiderarlo:** una integración o requisito medido que la estructura actual no pueda resolver adecuadamente. El cambio tendría una causa concreta, no una idea general de que «el proyecto ya es profesional».

## 9. Ejemplos donde preferiría una mayoría Java

### 9.1. Asistente dentro de un portal corporativo Java

**Situación:** una empresa ya dispone de un portal Java con identidad corporativa, perfiles de acceso, servicios internos y despliegues establecidos. Quiere responder preguntas sobre procedimientos y mostrar información de cada usuario.

**Distribución propuesta:** mayoría Java en el backend del asistente, recuperación con filtros de acceso y adaptadores del modelo. La interfaz puede continuar con su tecnología actual.

**Por qué:** la información más importante para decidir no es que exista un LLM, sino que ya existe una aplicación que conoce quién pregunta y qué puede consultar. Integrar la IA en ese contexto puede evitar duplicar identidad y reglas en un segundo backend.

**Herramientas posibles:** Spring AI o LangChain4j, tras comprobar qué funciones concretas necesita el proyecto. Son opciones que hacen viable integrar modelos en Java; no eliminan la necesidad de diseñar permisos y evaluar respuestas.

### 9.2. Asistente de pedidos con operaciones de negocio

**Situación:** un sistema Java gestiona pedidos, existencias y cambios autorizados. El asistente debe consultar un pedido y, en algunas situaciones, preparar una solicitud de modificación.

**Distribución propuesta:** la mayoría del código propio se mantiene en Java. El modelo ayuda a interpretar o redactar; los servicios de negocio comprueban identidad, estado del pedido, condiciones y posibilidad de ejecutar el cambio.

**Por qué:** la capacidad valiosa ya reside en servicios existentes. Exponer operaciones delimitadas para el asistente puede ser más coherente que copiar las reglas a otro servicio. Mantener contratos tipados ayuda a coordinar cambios entre las partes que utilizan esas operaciones.

**Límite:** que el método y sus parámetros compilen no demuestra que el usuario esté autorizado. La operación debe comprobar sus condiciones cuando se ejecuta. Una solicitud del modelo no equivale por sí sola a una decisión válida del negocio.

### 9.3. Una plataforma nueva, con equipo y operación Java

**Situación:** un equipo con experiencia en Java va a mantener durante años una plataforma de atención, con expedientes, estados, integraciones y un asistente que utiliza modelos por API. La aplicación es nueva: no depende de una base heredada.

**Distribución propuesta:** mayoría Java con un framework que el equipo pueda operar, pruebas de los servicios y una capa de integración de modelos.

**Por qué:** la experiencia del equipo y la continuidad del mantenimiento son requisitos reales. El asistente no obliga a introducir Python si no hay una necesidad concreta de entrenamiento o una biblioteca especializada. Java puede ser una elección positiva para un proyecto nuevo bajo esas condiciones.

**Condición para reconsiderarlo:** un trabajo de experimentación y datos que se vuelva central y esté mejor resuelto con otras herramientas. Tampoco elegiría una arquitectura extensa solo porque el equipo conozca muchos patrones.

### 9.4. Un procesamiento estable dentro de una infraestructura Java

**Situación:** la organización tiene un servicio Java que procesa lotes, reintenta tareas, registra resultados y actualiza estados. Se añade una llamada de clasificación a un modelo remoto.

**Distribución propuesta:** mantener mayoría Java y añadir el adaptador de clasificación. El resto del trabajo —leer tareas, controlar reintentos y guardar estados— conserva su recorrido.

**Por qué:** gran parte de la necesidad consiste en operar el flujo existente. Añadir un proceso Python que solo realice la misma petición HTTP podría introducir otro despliegue sin mejorar el resultado.

**Condición para reconsiderarlo:** si el nuevo procesamiento necesita un motor o una biblioteca específica, o si una medición demuestra que una alternativa compensa su coste. La mera existencia de muchos registros no demuestra que Java vaya a ser la opción más rápida para todas las operaciones.

## 10. Cuándo combinar ambos y cuándo evitarlo

Una combinación puede ser razonable si las responsabilidades tienen necesidades claramente distintas.

**Ejemplo:** una aplicación Java gestiona usuarios, expedientes y operaciones. Un componente Python procesa audio con un modelo que el equipo de datos ya mantiene y evalúa en ese entorno.

| Parte | Responsabilidad |
|---|---|
| Aplicación principal Java | Usuarios, permisos, estados, reglas e integración con el resto del producto. |
| Componente Python | Un procesamiento de audio o modelos con entradas y salidas definidas. |
| Contrato de comunicación | Qué se solicita, cómo se identifica el trabajo, qué devuelve y cómo se informa de un fallo. |

Podrían comunicarse mediante una API o un mecanismo de trabajos, según los tiempos y la operación necesaria. La arquitectura exacta se decide por los requisitos: no toda tarea requiere una cola ni todo componente requiere un servicio independiente.

**El coste añadido existe:** dos entornos de dependencias, más de un proceso, contratos que evolucionan, fallos de comunicación y más elementos que desplegar y observar. La especialización debe compensarlo.

Una razón insuficiente para separar sería «el asistente es IA, así que tiene que ser Python», cuando Java ya puede comunicarse con el modelo elegido. Otra sería conservar un servicio que solo adapta un JSON sin aportar una necesidad propia.

También puedes tener mayoría Python y un componente nativo especializado o un servicio Java existente que consultes. La mezcla no implica repartir el código al 50 %.

## 11. El mismo asistente visto con las dos opciones

Supongamos un asistente que responde sobre documentación, identifica al usuario y permite consultar el estado de una solicitud. El comportamiento de producto puede mantenerse con ambos lenguajes.

| Capa | Base Python | Base Java | Qué debe seguir comprobándose |
|---|---|---|---|
| API de la aplicación | Un framework Python adecuado al proyecto. | Un framework Java adecuado al proyecto. | Contrato de entrada, errores y acceso. |
| Documentos y recuperación | Componentes disponibles en el ecosistema elegido. | Componentes disponibles en el ecosistema elegido. | Versiones, permisos, calidad de búsqueda y fuentes. |
| Adaptador del modelo | SDK o cliente compatible. | SDK o cliente compatible. | Capacidades reales, límites, tiempos y tratamiento de respuestas. |
| Herramienta de consulta | Función o servicio existente. | Método o servicio existente. | Autorización, parámetros y significado del resultado. |
| Persistencia | Acceso a la base desde Python. | Acceso a la base desde Java. | Transacciones, integridad y evolución del esquema. |
| Evaluación | Casos y mediciones del asistente. | Los mismos objetivos de evaluación. | Respuestas correctas, fuentes apropiadas y operaciones permitidas. |

### 11.1. Cambiar de lenguaje no arregla por sí solo el comportamiento del modelo

Si el asistente utiliza un documento desactualizado, recupera información de otra persona o contesta sin respaldo, cambiar su adaptador de Python a Java no corrige automáticamente esas causas.

Hay que estudiar qué documentos entran, qué filtros se aplican, qué contexto recibe el modelo, cómo se decide la operación y cómo se verifica el resultado. Una respuesta con forma de JSON y campos del tipo esperado puede seguir conteniendo datos incorrectos.

### 11.2. Dónde puede estar el tiempo de respuesta

En un asistente que consume un modelo remoto conviene medir por separado recuperación, consultas, generación, reintentos y procesamiento local. El coste del adaptador Python o Java puede ser una parte pequeña o relevante según el caso; hay que comprobarlo.

Antes de cambiar un lenguaje por rendimiento, revisaría si se están repitiendo llamadas, enviando documentos innecesarios, recuperando demasiados fragmentos o esperando tareas que podrían organizarse mejor. Si el cálculo local domina, entonces sí merece estudiar la implementación y las alternativas con datos representativos.

## 12. Cómo decidir antes de que un agente elija el stack

Estas preguntas dan prioridad al contexto y permiten justificar una elección:

1. **¿Qué existe ya?** Lenguaje, servicios, bases, autenticación y forma de desplegar.
2. **¿Qué trabajo es central?** Experimentar con datos y modelos, gestionar operaciones de negocio, crear una interfaz o combinar esas tareas.
3. **¿Hay alguna dependencia decisiva?** Una biblioteca o integración difícil de sustituir puede pesar más que una preferencia de sintaxis.
4. **¿Quién revisará y mantendrá el código?** Incluye el conocimiento real de la persona que recibe la aplicación, además del agente que la genera.
5. **¿Qué debe operar el sistema?** Procesos, tareas, tiempos de respuesta, recuperación ante fallos y observación.
6. **¿Qué sabemos por medición?** Rendimiento, coste y calidad con datos relevantes.
7. **¿Qué complejidad estamos añadiendo?** Cada lenguaje, framework y servicio debe responder a una necesidad.

Una decisión que puedas revisar después podría quedar así:

> Elegimos un backend mayoritariamente Python porque el producto empieza desde cero, su trabajo central es preparar y evaluar documentos y el equipo puede mantener ese entorno. La interfaz será independiente. Revisaremos la decisión si una integración concreta o mediciones representativas muestran un coste que compense introducir otro componente.

Otra decisión coherente:

> Elegimos un backend mayoritariamente Java porque el equipo mantendrá la aplicación dentro de su plataforma habitual y la IA se consume por API. Conservamos en los servicios de negocio las reglas y los permisos. Introduciremos un componente de otro lenguaje solo si aporta una necesidad especializada que justifique su operación.

Estas formulaciones permiten discutir supuestos. «Python es para IA» o «Java es más potente» no explican el coste ni las condiciones de la decisión.

### 12.1. Una instrucción útil para tu taller de desarrollo

Puedes utilizar este encargo como parte de una especificación o de una revisión previa:

> Antes de proponer un lenguaje o framework, revisa el repositorio y las restricciones de despliegue. Distingue la parte que necesita modelos de la que aplica reglas del producto. Compara continuar con el stack existente frente a introducir otro. Explica las dependencias decisivas, quién podrá mantenerlo, qué comprobaciones requiere y qué complejidad añade cada servicio. Si falta un dato, declara el supuesto. No propongas separar la IA en un microservicio solo por tratarse de IA. La decisión debe incluir condiciones que justificarían revisarla.

Este texto es una ayuda para pedir razonamiento. Las decisiones siguen necesitando revisar el contexto real y comprobar las propuestas que produzca la herramienta.

## 13. Qué comprobar en un desarrollo asistido por IA

Para que la comparación sea útil, el proceso de desarrollo debe comprobar algo más que la apariencia del código.

| Área | Comprobación concreta |
|---|---|
| Requisitos | Hay casos que demuestran el comportamiento solicitado y sus límites. |
| Coherencia del proyecto | Se respetan las responsabilidades y los contratos existentes. |
| Dependencias | Los paquetes y las funciones existen en las versiones utilizadas. |
| Código | Se ejecutan la compilación o los análisis previstos y las pruebas relevantes. |
| Herramientas del asistente | Cada operación comprueba parámetros, identidad y condiciones del negocio. |
| Respuestas del modelo | Hay ejemplos evaluados, incluidas preguntas sin respuesta suficiente. |
| Persistencia | Las modificaciones no quedan incoherentes al fallar o repetirse una tarea. |
| Operación | Se puede detectar qué falló, reintentar cuando proceda y recuperar el recorrido. |

Java puede aportar comprobaciones del compilador; Python puede beneficiarse de un recorrido de análisis estático bien integrado. El proceso concreto debe estar definido para el proyecto.

En un flujo que genera texto, una prueba útil puede comprobar fuentes y hechos de una muestra. En uno que modifica reservas, puede comprobar que repetir la petición no cree dos reservas. Contar archivos o aceptar que el programa «arranca» no demuestra esas propiedades.

### 13.1. Datos estructurados y significado

Conviene separar tres niveles al recibir una respuesta de un modelo:

1. **Sintaxis:** el texto puede interpretarse como el formato esperado.
2. **Estructura y tipos:** aparecen campos y valores del tipo admitido.
3. **Reglas y significado:** la propuesta corresponde al usuario, a datos reales y a una operación permitida.

Un objeto Java correctamente construido o un esquema validado en Python pueden ayudar en el segundo nivel. Para el tercero hacen falta las comprobaciones del dominio y la evaluación adecuada.

## 14. Aplicación a tu aprendizaje y tus proyectos

Por tu combinación de análisis de datos, automatización y experimentación con IA, tiene sentido que encuentres muchas soluciones Python. Es una explicación contextual; no te obliga a convertir todos tus proyectos al mismo lenguaje.

| Proyecto o necesidad | Criterio que aplicaría |
|---|---|
| Pipeline editorial nuevo y cambiante. | Valorar primero Python por el trabajo con datos y experimentos; confirmar las integraciones necesarias. |
| App ya construida con un backend estable. | Empezar por respetar su stack y sus reglas al añadir IA. |
| Componente de clasificación o evaluación de modelos. | Dar peso al ecosistema de datos y a su reproducibilidad. |
| Integración en una plataforma corporativa Java. | Dar peso a sus servicios, equipo, contratos y operación existentes. |
| Trabajo limitado por un entorno corporativo como M365. | Empezar por las herramientas y restricciones autorizadas; la comparación Python–Java puede no ser la decisión principal. |

Java te permitirá reconocer otro modo de expresar tipos, contratos, organización y reutilización. Eso puede mejorar cómo revisas código propuesto por una IA, incluso si muchas de tus aplicaciones siguen utilizando Python.

Puedes aprovechar el curso sin decidir ahora que Java será tu lenguaje principal. Conforme avances, compara problemas concretos: qué detecta el compilador, cómo se reutiliza una clase, cómo se define una interfaz y qué necesita una integración real. La preferencia puede cambiar con el tipo de trabajo y con tu experiencia.

## 15. Ideas que conviene corregir

| Afirmación simplificada | Forma más útil de estudiarla |
|---|---|
| «Java tiene más funcionalidades». | Identificar qué característica o biblioteca se necesita y si aporta valor al proyecto. |
| «Python solo sirve para prototipos». | Python también permite servicios mantenidos; un prototipo debe evolucionar con el diseño y las comprobaciones apropiadas. |
| «Java es obligatorio al crecer». | El crecimiento exige medir y revisar la arquitectura; no prescribe un lenguaje único. |
| «Una IA puede escribir Java, así que ya no importa aprenderlo». | La revisión, el mantenimiento y la comprensión de sus contratos siguen siendo necesarios. |
| «Si el compilador acepta el código, el asistente funciona bien». | La compilación no valida hechos, permisos ni todos los requisitos. |
| «Python no tiene tipos». | Tiene tipos; sus anotaciones y comprobaciones estáticas siguen un modelo diferente al de Java. |
| «Un backend de IA tiene que ser Python». | La aplicación puede integrar modelos desde varios lenguajes; decide según su función y su contexto. |
| «Una empresa grande debe usar Java y una pequeña Python». | Importan el equipo, las dependencias, el producto y la operación, además del tamaño de la organización. |
| «El programa está escrito en Python, así que todo el cálculo se ejecuta en el intérprete». | Las bibliotecas pueden delegar operaciones en código nativo y otros dispositivos. |
| «Usar dos lenguajes es una arquitectura más avanzada». | Solo compensa si la especialización aporta más que el coste de integración y mantenimiento. |
| «El agente eligió Python porque es objetivamente la mejor opción». | La propuesta puede ser razonable, pero debe contrastarse con restricciones, alternativas y supuestos. |

## 16. Fuentes y alcance de las afirmaciones

Las siguientes fuentes oficiales verifican propiedades y capacidades concretas. No publican una recomendación universal para tus proyectos; los escenarios y criterios de este documento son el análisis aplicado a partir de esas capacidades y de tu contexto.

| Fuente | Qué permite comprobar aquí |
|---|---|
| [Java SE 21: tipos, valores y variables](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html) | Tipado estático y comprobaciones del lenguaje. |
| [Python: typing](https://docs.python.org/3/library/typing.html) | Papel de las anotaciones y de los comprobadores externos. |
| [NumPy: qué es y cómo trabaja](https://numpy.org/doc/stable/user/whatisnumpy.html) | Arrays, cálculo científico y operaciones compiladas. |
| [Scikit-learn: primeros pasos](https://scikit-learn.org/stable/getting_started.html) | Ajuste, transformación y evaluación de modelos. |
| [PyTorch: extensiones y componentes nativos](https://docs.pytorch.org/docs/2.15/notes/extending.html) | Integración Python/C++, operadores y despacho a implementaciones de distintos dispositivos. |
| [FastAPI: características](https://fastapi.tiangolo.com/features/) | Capacidades para servicios Python y tratamiento de tipos y datos. |
| [Spring AI: introducción](https://docs.spring.io/spring-ai/reference/) | Integración de modelos y componentes para aplicaciones Java con IA. |
| [LangChain4j](https://docs.langchain4j.dev/) | Componentes Java para asistentes, herramientas, recuperación y agentes. |
| [Spring Boot: pruebas](https://docs.spring.io/spring-boot/reference/testing/index.html) | Herramientas de pruebas en ese ecosistema. |

Las páginas de documentación continua pueden cambiar. Al implementar un proyecto se deben comprobar las versiones y funciones concretas que se utilizarán. Este documento no fija versiones de instalación ni compara proveedores de modelos.
