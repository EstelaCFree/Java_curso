# Java · Módulo 1 · Fundamentos y primeros pasos

**Cómo leerlo:** sigue el orden para aprender los fundamentos o utiliza el índice para consultar una duda. Las aclaraciones precisan reglas que suelen confundirse; las comparaciones con Python conectan con lo que ya conoces y los complementos amplían una idea sin ser necesarios para la práctica básica.

**Ejemplos:** cada bloque `java` es un programa completo e independiente, con una clase pública `AppMain` dentro de `com.example`. Para ejecutarlo, utiliza un archivo `AppMain.java` en un proyecto de práctica; no pegues varios bloques como clases del mismo nombre en un único proyecto. Los bloques `text` contienen esquemas, fragmentos o resultados; no todos son código ejecutable. Los comandos `bash` son para terminal.

## Índice

1. [Qué es Java y cómo se ejecuta](#1-qué-es-java-y-cómo-se-ejecuta)
2. [JVM, entorno de ejecución, JDK y Eclipse](#2-jvm-entorno-de-ejecución-jdk-y-eclipse)
3. [Tu primer programa explicado línea a línea](#3-tu-primer-programa-explicado-línea-a-línea)
4. [Paquetes, archivos y ejecución](#4-paquetes-archivos-y-ejecución)
5. [Llaves, punto y coma y comentarios](#5-llaves-punto-y-coma-y-comentarios)
6. [Mostrar información en consola](#6-mostrar-información-en-consola)
7. [Variables y tipado: el cambio desde Python](#7-variables-y-tipado-el-cambio-desde-python)
8. [Los ocho tipos primitivos](#8-los-ocho-tipos-primitivos)
9. [String, char y boolean sin confusiones](#9-string-char-y-boolean-sin-confusiones)
10. [Declarar, inicializar y modificar](#10-declarar-inicializar-y-modificar)
11. [Nombres y palabras reservadas](#11-nombres-y-palabras-reservadas)
12. [Caracteres especiales y escapes](#12-caracteres-especiales-y-escapes)
13. [Concatenar texto y mostrar cálculos](#13-concatenar-texto-y-mostrar-cálculos)
14. [Práctica: tipos y salida por consola](#14-práctica-tipos-y-salida-por-consola)
15. [Operadores aritméticos y división](#15-operadores-aritméticos-y-división)
16. [Comparaciones y operadores lógicos](#16-comparaciones-y-operadores-lógicos)
17. [Asignaciones y prioridad de las operaciones](#17-asignaciones-y-prioridad-de-las-operaciones)
18. [Preincremento, postincremento y decrementos](#18-preincremento-postincremento-y-decrementos)
19. [Leer datos con Scanner](#19-leer-datos-con-scanner)
20. [Ejercicio: calcular un interés simple](#20-ejercicio-calcular-un-interés-simple)
21. [Errores habituales al empezar](#21-errores-habituales-al-empezar)
22. [Práctica inicial con solución](#22-práctica-inicial-con-solución)
23. [Cómo se conectan estos fundamentos](#23-cómo-se-conectan-estos-fundamentos)
24. [Repaso](#24-repaso)

## 1. Qué es Java y cómo se ejecuta

Java es un lenguaje de programación con clases, tipos definidos y comprobaciones durante la compilación. Un programa de consola permite estudiar cómo se escribe, se compila y se ejecuta el código antes de añadir una interfaz gráfica u otras piezas.

En el recorrido clásico de un programa Java:

| Paso | Qué utilizas | Qué obtienes |
|---|---|---|
| Escribir | Un archivo como `AppMain.java`. | Código fuente que puedes leer y editar. |
| Compilar | Un compilador, como `javac`, o el del IDE. | Archivos `.class` con bytecode. |
| Ejecutar | El lanzador `java` y una JVM compatible. | El comportamiento del programa. |

La JVM es la máquina virtual de Java. Permite ejecutar bytecode sobre diferentes sistemas que dispongan de un entorno compatible. La expresión «independiente de plataforma» no significa que desaparezcan todas las diferencias: rutas, bibliotecas nativas, versiones y otros recursos pueden seguir importando.

**Aclaración:** `.java` es el archivo que normalmente escribes; `.class` es un resultado de compilación. La extensión no es una declaración de clase dentro del lenguaje y no deberías editar el `.class` como si fuera el original.

Las comparaciones «Java compila y Python no» son demasiado simples: Python también puede generar bytecode en sus implementaciones habituales. Aquí interesa aprender el recorrido concreto de Java, no reducir ambos lenguajes a etiquetas absolutas.

## 2. JVM, entorno de ejecución, JDK y Eclipse

Son piezas relacionadas, pero sus nombres no son equivalentes:

| Término | Función que debes recordar |
|---|---|
| JVM | Ejecuta el bytecode de Java. |
| Entorno de ejecución / JRE | Reúne lo necesario para ejecutar aplicaciones Java. |
| JDK | Proporciona herramientas de desarrollo, como el compilador, además de capacidad de ejecución. |
| Eclipse | Es el IDE: ayuda a editar, detectar problemas, construir, ejecutar y depurar proyectos. |

En distribuciones actuales, la forma de empaquetar el entorno puede variar; no debes deducir que todo usuario tenga que descargar siempre un instalador JRE independiente. Para desarrollar importa que tu entorno disponga de las herramientas y bibliotecas adecuadas.

### 2.1. Versión de Java y entorno del IDE

Los ejemplos utilizan **Java SE 21**, con la forma clásica de `main` y sin características preliminares (*preview*). El nivel de lenguaje del proyecto, el destino de compilación y el entorno que ejecuta el programa deben ser compatibles.

Eclipse puede utilizar un entorno Java diferente del que está disponible en la terminal. Que una terminal no encuentre `java` no demuestra por sí solo que el IDE no pueda ejecutar programas: pueden tener rutas y configuraciones distintas.

### 2.2. Ediciones de Java

Java SE es la plataforma base para aprender los fundamentos. Java EE es una denominación histórica relacionada con el desarrollo empresarial, y Java ME está orientado a entornos restringidos. También puedes encontrar las abreviaturas antiguas JSE, JEE y JME.

El ecosistema empresarial de Java EE continúa en **Jakarta EE**. Java SE no se limita a aplicaciones locales: es la base sobre la que se construyen también otras aplicaciones y bibliotecas.

Los **applets** de navegador son una tecnología histórica, distinta de ejecutar estos programas en una JVM. Tampoco confundas Java con JavaScript: compartir parte del nombre no los convierte en el mismo lenguaje.

## 3. Tu primer programa explicado línea a línea

Este programa muestra un saludo. Su estructura permite identificar el paquete, la clase y el método de entrada:

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        System.out.println("Hola, Java");
    }
}
```

Salida:

```text
Hola, Java
```

### 3.1. package com.example;

Declara que la clase pertenece al paquete `com.example`. Los paquetes organizan los nombres del código. En este proyecto la clase está situada bajo `src/com/example`, siguiendo esa organización.

Para empezar, no necesitas cambiar el paquete ni buscar significado especial a la palabra `example`: es un nombre elegido para agrupar código.

### 3.2. public class AppMain

Declara una clase llamada `AppMain`. `public` indica su accesibilidad; los detalles de niveles de acceso se estudiarán en POO. En esta forma de proyecto, la clase pública `AppMain` se guarda en `AppMain.java`.

Las llaves que vienen a continuación delimitan el cuerpo de la clase. Aunque todavía no estés creando tus propios objetos de negocio, el programa ya utiliza una clase como estructura.

### 3.3. public static void main(String[] args)

Esta es la forma de punto de entrada que emplea el proyecto. El lanzador puede utilizar ese método para iniciar la ejecución.

| Parte | Explicación inicial |
|---|---|
| `public` | El método es accesible para su invocación en esta forma de arranque. |
| `static` | Se llama sin crear primero una instancia de `AppMain`. |
| `void` | El método no devuelve un valor de resultado. |
| `main` | Nombre del método de entrada utilizado aquí. |
| `String[]` | Tipo del parámetro: un array de cadenas. |
| `args` | Nombre elegido para ese parámetro. |

`args` puede contener argumentos recibidos al ejecutar el programa. No significa que tengas que introducir datos por teclado ni que deba utilizarse en este primer ejemplo.

El nombre `args` podría cambiarse de forma coherente; lo relevante es la estructura del método y el tipo de su parámetro.

### 3.4. System.out.println(...);

Es una llamada que muestra el texto en la salida de consola y termina la línea. `System` es una clase de la biblioteca de Java; `out` representa la salida estándar y `println` es el método al que se llama.

El texto va entre comillas dobles. Los paréntesis contienen el argumento de la llamada y el punto y coma cierra esta sentencia.

No necesitas crear una función `print` propia ni importar `System` para utilizarla en estos ejemplos: pertenece a `java.lang`, cuyos tipos se encuentran disponibles sin una importación ordinaria explícita.

### 3.5. Las dos llaves de cierre

La primera cierra el cuerpo de `main`. La última cierra el cuerpo de `AppMain`. Si falta o sobra una llave, el compilador puede señalar un error lejos de donde lo has cometido; revisa la estructura antes de cambiar otras líneas.

## 4. Paquetes, archivos y ejecución

### 4.1. Cómo se relacionan los nombres

| En el proyecto | Qué representa |
|---|---|
| `Tema01_Tipos_Primitivos` | Nombre del proyecto de Eclipse. |
| `src` | Carpeta de código fuente configurada en el proyecto. |
| `com.example` | Paquete declarado en el archivo. |
| `AppMain.java` | Archivo fuente. |
| `AppMain` | Nombre de la clase pública. |
| `com.example.AppMain` | Nombre completo de la clase, incluido el paquete. |

El nombre del proyecto no tiene que ser igual al de la clase. El paquete tampoco se escribe como `com/example` dentro del código: los puntos pertenecen al nombre del paquete y las carpetas reflejan esa organización.

### 4.2. Trabajar desde Eclipse

Para preparar un programa de consola:

1. Crea un **Java Project** y selecciona un entorno compatible con Java 21.
2. Crea un paquete, como `com.example`, dentro de `src`.
3. Crea una clase, como `AppMain`, y marca la generación del método `main`. Si no lo has generado, puedes añadirlo después con la ayuda de contenido del editor.
4. Escribe el programa, guarda y ejecuta la clase mediante **Run As → Java Application**.

`AppMain` es un nombre elegido para la clase, no una palabra obligatoria del lenguaje. `src` contiene los archivos fuente `.java` y, en esta organización, `bin` recibe los archivos compilados. Un mismo archivo fuente puede generar varios `.class`, por ejemplo si define clases adicionales o anidadas. Eclipse puede presentar parte de esa estructura de manera distinta según la vista.

La profesora recomienda desmarcar **Create module-info.java** para simplificar estos primeros ejercicios. **Aclaración:** ese archivo describe un módulo del sistema de módulos de Java; no es algo exclusivo de Java EE ni equivale a un tema de estudio. Omitirlo en un programa pequeño es una decisión de organización, no una prohibición del lenguaje.

La opción **Use default location** utiliza la ubicación del workspace seleccionado. Una **perspectiva** es una disposición de vistas y herramientas del IDE; cambiarla no transforma por sí solo el lenguaje del proyecto.

El asterisco en una pestaña indica cambios sin guardar. El diálogo **Save and Launch** solicita guardar antes de ejecutar. Si Eclipse marca errores de compilación, revísalos antes de interpretar una salida anterior como si fuera la del código nuevo.

Para los paquetes se utilizan por convención nombres en minúsculas, frecuentemente basados en un dominio invertido: `com.example`. Java admite también clases en el paquete sin nombre; usar un paquete explícito facilita la organización. Un nombre como `cas.Estela` es válido, aunque la convención habitual prefiera `cas.estela`.

### 4.3. Correspondencia con terminal

Como referencia, desde la raíz de un proyecto con `src/com/example/AppMain.java` y un JDK accesible:

```bash
javac -encoding UTF-8 -d bin src/com/example/AppMain.java
java -cp bin com.example.AppMain
```

`javac` compila. `-d bin` indica la carpeta de salida y `-cp bin` permite al lanzador buscar las clases compiladas ahí. El nombre que se ejecuta incluye el paquete y no lleva `.java` ni `.class` en esta forma de lanzamiento.

Eclipse puede encargarse de compilar y ejecutar; los comandos permiten reconocer las mismas operaciones fuera del IDE.

### 4.4. Ayudas del editor

- **Content Assist:** muestra propuestas al escribir nombres como `Scanner` o `sc.next...`; puede completar métodos e insertar importaciones. Revisa qué propuesta eliges y qué tipo devuelve.
- **Plantillas:** `syso`, junto con la ayuda de contenido, permite expandir una plantilla de `System.out.println`.
- **Toggle Comment:** comenta o descomenta líneas, útil para probar una alternativa cada vez sin borrar código.
- **Maximizar el editor:** un doble clic en su pestaña amplía esa zona de trabajo; otro restaura la disposición.

Los atajos pueden variar en macOS o entrar en conflicto con el sistema. Reconoce las acciones por su nombre en los menús, además de aprender la combinación de tu configuración.

**Ortografía y compilación son cosas distintas.** Un comentario en castellano puede aparecer subrayado porque el diccionario del editor está configurado en inglés. La revisión se ajusta en **Preferences → General → Editors → Text Editors → Spelling**. Cambiar esa preferencia afecta a los avisos ortográficos, no corrige errores del programa.

## 5. Llaves, punto y coma y comentarios

En Python, la indentación delimita bloques. En Java los bloques de estos ejemplos se delimitan con `{` y `}`. La indentación sigue siendo necesaria para leer y mantener el código, aunque no sustituye a las llaves.

El punto y coma termina sentencias como declarar una variable, asignar un valor o realizar una llamada. No debes añadirlo automáticamente después de cualquier llave: una clase o el cuerpo de `main` no terminan aquí con `};`.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        // Comentario de una línea.
        System.out.println("Primer mensaje");

        /* Este comentario ocupa
           más de una línea. */
        System.out.println("Segundo mensaje");
    }
}
```

Los comentarios explican el código y no producen salida. **No todas las líneas terminan en punto y coma:** las declaraciones y llamadas del ejemplo llevan `;`, pero las cabeceras de la clase y del método y sus llaves siguen otras reglas. En Java no se utiliza `#` como comentario ordinario. `/** ... */` se emplea además para documentación de herramientas como Javadoc; para anotar estas instrucciones bastan los comentarios sencillos.

## 6. Mostrar información en consola

`println` escribe y termina la línea. `print` escribe sin añadir ese final de línea. El contenido que se muestra puede ser una cadena literal o el resultado de una expresión.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        System.out.print("Hola, ");
        System.out.println("Estela");
        System.out.println("Estamos aprendiendo Java");
        System.out.println();
        System.out.println("Fin");
    }
}
```

Salida:

```text
Hola, Estela
Estamos aprendiendo Java

Fin
```

Escribir dos llamadas no implica necesariamente obtener dos líneas: depende de si utilizan `print` o `println`. `println()` sin argumentos solo termina una línea.

**Puente con Python:** `System.out.println("Hola")` cumple aquí el mismo objetivo inicial que `print("Hola")`. Eso no significa que sus firmas y todos sus comportamientos sean idénticos.

## 7. Variables y tipado: el cambio desde Python

Una variable permite dar nombre a un valor con el que vas a trabajar. En Java tiene un tipo que el compilador utiliza para comprobar las operaciones.

```text
Python: nombre = "Estela"
Java:   String nombre = "Estela";

Python: edad = 30
Java:   int edad = 30;
```

En el Java de estos ejemplos, el tipo se escribe antes del nombre. No puedes declarar `int edad` y después asignarle una cadena como `"treinta"`. La variable sigue teniendo tipo `int` aunque su valor numérico cambie.

Esto es **tipado estático**: los tipos se conocen y se comprueban durante la compilación. Python también tiene tipos y restricciones; el momento y la forma de algunas comprobaciones son diferentes.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        String nombre = "Estela";
        int edad = 30;
        double precio = 19.95;
        boolean disponible = true;

        System.out.println(nombre);
        System.out.println(edad);
        System.out.println(precio);
        System.out.println(disponible);
    }
}
```

Salida:

```text
Estela
30
19.95
true
```

No se está pidiendo información al usuario; los valores se han escrito directamente en el programa. La lectura de teclado necesita otras instrucciones, como las de `Scanner`, explicadas en el apartado 19.

## 8. Los ocho tipos primitivos

Java distingue tipos primitivos y tipos de referencia. Los ocho primitivos son `byte`, `short`, `int`, `long`, `float`, `double`, `char` y `boolean`.

| Tipo | Qué representa | Tamaño del valor | Ejemplo de declaración |
|---|---|---|---|
| `byte` | Entero con signo. | 8 bits. | `byte nivel = 10;` |
| `short` | Entero con signo. | 16 bits. | `short cantidad = 300;` |
| `int` | Entero con signo. | 32 bits. | `int visitas = 1000;` |
| `long` | Entero con signo. | 64 bits. | `long poblacion = 8000000000L;` |
| `float` | Punto flotante. | 32 bits. | `float temperatura = 21.5F;` |
| `double` | Punto flotante. | 64 bits. | `double medida = 21.5;` |
| `char` | Una unidad de código UTF-16. | 16 bits. | `char inicial = 'E';` |
| `boolean` | Verdadero o falso. | No se fija aquí un tamaño de almacenamiento. | `boolean activo = true;` |

La tabla describe los valores del lenguaje; no calcula cuánto ocupará cualquier objeto, campo o estructura completa en memoria.

### 8.1. Rangos enteros

| Tipo | Rango |
|---|---|
| `byte` | −128 a 127. |
| `short` | −32768 a 32767. |
| `int` | −2147483648 a 2147483647. |
| `long` | −9223372036854775808 a 9223372036854775807. |

Los tamaños son finitos. `int` no crece automáticamente para contener cualquier número, a diferencia del entero de Python en su uso habitual.

Al empezar, `int` suele servir para contadores ordinarios y `double` para muchos cálculos con decimales. La elección definitiva depende del dato; no necesitas utilizar el tipo más pequeño posible en cada ejercicio.

### 8.2. Sufijos L y F

Un literal entero decimal ordinario como `30` tiene normalmente tipo `int`. Para un entero como `8000000000`, que excede su rango, escribe `8000000000L` para indicar `long`. Se prefiere `L` mayúscula para no confundirla con el dígito `1`.

Un literal decimal como `21.5` tiene normalmente tipo `double`. Para declarar directamente un `float` utiliza `21.5F`. No basta que el número «quepa» matemáticamente si la asignación requiere una conversión que no se permite de forma implícita.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        byte nivel = 10;
        short cantidad = 300;
        int visitas = 1000;
        long poblacion = 8000000000L;
        float temperatura = 21.5F;
        double medida = 21.5;
        char inicial = 'E';
        boolean activo = true;

        System.out.println(nivel);
        System.out.println(cantidad);
        System.out.println(visitas);
        System.out.println(poblacion);
        System.out.println(temperatura);
        System.out.println(medida);
        System.out.println(inicial);
        System.out.println(activo);
    }
}
```

Este programa reúne los ocho tipos primitivos. Los nombres de las variables son elecciones del programador; no tienen que coincidir con el nombre de su tipo.

### 8.3. Decimales y precisión

`float` y `double` representan valores en punto flotante; no son todos los números reales ni representan exactamente cualquier cantidad decimal. El rango de un tipo indica su alcance, pero no garantiza representar exactamente todos los números de ese intervalo.

**¿Para qué utilizar `float` si existe `double`?** Para muchos ejercicios generales `double` resulta cómodo, pero `float` no está obsoleto. Cuando se manejan arrays o tensores grandes, el tamaño de los elementos y la precisión necesaria siguen importando. En IA y cálculo numérico se eligen tipos expresamente; usar más bits no es siempre la mejor decisión. El consumo total y el rendimiento dependen de la estructura y del hardware, no solo del número de bits de una variable aislada.

La profesora utiliza la idea de que 64 bits no caben directamente en 32 para explicar por qué `float numero = 3.14;` da error. **Aclaración:** la regla decisiva es el tipo del literal: `3.14` es `double` y esa asignación requiere una conversión que no se hace implícitamente. La `F` hace que el literal sea `float` desde el principio: `float numero = 3.14F;`.

**Complemento opcional:** para importes que exijan precisión decimal, más adelante podrás estudiar `BigDecimal` o representaciones en unidades enteras como céntimos. No necesitas introducirlos en el primer programa de bienvenida.

## 9. String, char y boolean sin confusiones

### 9.1. String no es primitivo

`String` es una clase y un **tipo de referencia**. No es un noveno tipo primitivo: los ocho primitivos son los enumerados en el apartado anterior.

`String` se escribe con `S` mayúscula. Un literal entre comillas dobles produce una cadena de ese tipo:

```text
String nombre = "Estela";
String vacio = "";
String unaLetra = "E";
```

Una cadena puede contener cero, uno o muchos caracteres. `"E"` sigue siendo `String` aunque visualmente solo tenga una letra.

### 9.2. Char utiliza comillas simples

```text
char inicial = 'E';
char salto = '\n';
```

Una unidad `char` puede representar letras como `E` o un salto de línea. No puedes escribir un texto como `'Estela'` dentro de un único literal `char`, ni un literal vacío `''`.

**Matiz:** un `char` es una unidad UTF-16, no necesariamente un carácter visual completo. Algunos símbolos y emojis necesitan más de una unidad. Para letras sencillas como `E`, recuerda sobre todo la diferencia entre comillas simples y dobles.

### 9.3. Boolean no es una cadena ni un número

```text
boolean disponible = true;
String palabra = "true";
```

`true` es un valor booleano; `"true"` es texto. Los booleanos de Java se escriben en minúsculas: `true` y `false`, mientras que en Python utilizabas `True` y `False`.

Java no permite tratar sin más un `int` como un `boolean`. Una condición deberá producir el tipo apropiado; lo desarrollarás al estudiar `if`.

## 10. Declarar, inicializar y modificar

Son tres acciones que conviene distinguir:

| Acción | Ejemplo | Significado |
|---|---|---|
| Declarar | `int edad;` | Introduce una variable de ese tipo. |
| Inicializar | `edad = 30;` | Le asigna su primer valor en este recorrido. |
| Declarar e inicializar | `int edad = 30;` | Hace ambas cosas en una sentencia. |
| Modificar | `edad = 31;` | Sustituye el valor conservando el tipo. |

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        int edad;
        edad = 30;
        System.out.println(edad);

        edad = 31;
        System.out.println(edad);
    }
}
```

Salida: `30` y después `31` en líneas distintas.

Una variable local dentro de `main` debe estar inicializada antes de que leas su valor. No supongas que `int edad;` dentro del método le asigna automáticamente cero. Los valores predeterminados de campos y componentes de arrays son otro contexto que se estudiará después.

No vuelvas a escribir `int` para cambiar la misma variable en el mismo ámbito: `edad = 31;` realiza una asignación; una nueva declaración del mismo nombre en ese punto produciría un conflicto.

## 11. Nombres y palabras reservadas

El compilador distingue mayúsculas de minúsculas: `edad`, `Edad` y `EDAD` son nombres diferentes.

Al empezar, elige nombres que empiecen por una letra y continúen con letras o dígitos, utilizando palabras completas. En Java es habitual escribir variables y métodos con `camelCase`, y clases con inicial mayúscula:

| Elemento | Ejemplo |
|---|---|
| Variable | `numeroAlumnos`. |
| Otra variable | `precioTotal`. |
| Clase | `AppMain`, `Persona`. |
| Paquete | `com.example`. |

El lenguaje permite más identificadores que esta recomendación sencilla, incluidos ciertos usos de `_`, `$` y caracteres Unicode. Eso no convierte todos esos nombres en buenas elecciones para tus ejercicios.

**Aclaración importante para Java 21:** `_` no puede utilizarse como nombre ordinario de variable de un único carácter. Un nombre más largo como `_cantidad` pertenece a otro caso. Para empezar puedes evitar ambos y escribir `cantidad`.

No se permiten espacios dentro de un identificador ni empezar por un dígito. Palabras reservadas como `class`, `int` o `public` no sirven como nombres de variables. Los literales `true`, `false` y `null` tampoco se pueden utilizar como identificadores, aunque su clasificación en la especificación no sea la misma que la de una palabra clave.

Que un identificador incluya `_` o `$` no convierte un método en virtual ni hace que no pueda sobrescribirse. La sobrescritura depende de las reglas y modificadores del lenguaje, no de ese prefijo. El nombre aislado `_` tiene además la restricción ya indicada para Java 21. La inicial mayúscula de una clase es una convención de nombres; no es lo que crea una clase ni la regla general por la que el compilador reconoce su tipo.

Reconoce primero las palabras que utiliza cada programa y amplía el vocabulario poco a poco; no necesitas memorizar de golpe todas las palabras reservadas.

## 12. Caracteres especiales y escapes

Una barra invertida permite representar determinados caracteres dentro de literales de texto o de carácter.

| Escritura dentro del literal | Qué representa |
|---|---|
| `\n` | Salto de línea. |
| `\t` | Tabulador horizontal. |
| `\r` | Retorno de carro. |
| `\b` | Retroceso; su representación visible depende de la consola. |
| `\"` | Comillas dobles dentro de una cadena. |
| `\'` | Comilla simple, útil dentro de un literal de carácter. |
| `\\` | Una barra invertida. |

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        System.out.println("Primera línea\nSegunda línea");
        System.out.println("Nombre:\tEstela");
        System.out.println("La clase se llama \"AppMain\"");
        System.out.println("Carpeta: C:\\curso\\java");
    }
}
```

En la última salida se muestran barras simples: `Carpeta: C:\curso\java`. Se duplican en el código para que el literal represente una barra, no el inicio de un escape. Ese texto se usa solo para aprender a escribirlo; no se está abriendo una ruta de Windows en el Mac.

### 12.1. Escapes que conviene distinguir

La secuencia `\a` **no es un escape válido de Java** y produce un error de compilación. No es una alternativa a `\n` o `\t`.

`\0` puede representar el carácter de código cero mediante un escape octal. Ese carácter no es la referencia `null`. El carácter nulo dentro de un texto y la ausencia de una referencia a objeto son conceptos distintos.

También existen escapes octales y Unicode, con sus propias restricciones. No puedes escribir cualquier grupo de letras tras una barra; al empezar basta dominar los escapes habituales de la tabla anterior.

## 13. Concatenar texto y mostrar cálculos

El operador `+` puede sumar números o unir texto, según los tipos de la expresión.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        String nombre = "Estela";
        int edad = 30;

        System.out.println("Hola, " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println(2 + 3);
        System.out.println("Resultado: " + 2 + 3);
        System.out.println("Resultado: " + (2 + 3));
    }
}
```

Salida:

```text
Hola, Estela
Edad: 30
5
Resultado: 23
Resultado: 5
```

En `"Resultado: " + 2 + 3`, la concatenación se va resolviendo de izquierda a derecha: primero se obtiene el texto `"Resultado: 2"` y después se añade `3`.

En `"Resultado: " + (2 + 3)`, los paréntesis hacen que se calcule primero la suma numérica. Después se une su resultado al texto.

Utiliza paréntesis cuando quieras hacer explícito qué cálculo debe realizarse antes de mostrarlo.

## 14. Práctica: tipos y salida por consola

Este ejemplo reúne los ocho tipos primitivos y una cadena `String`. Además de declarar las variables, combina etiquetas y valores en la salida.

### 14.1. Programa completo

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        byte numByte = 5;
        short numShort = 678;
        int numInt = 548766666;
        long numLong = 75555661589993L;
        float numFloat = 3.14F;
        double numDouble = 5784.9827;
        boolean soltero = true;
        char caracter = 't';
        char digitoComoCaracter = '3';
        String mensaje = "Texto de prueba";

        System.out.println("Tipo byte: " + numByte + " Tipo short: " + numShort + " Tipo int: " + numInt);
        System.out.println("Tipo long: " + numLong);
        System.out.println("Tipo float: " + numFloat + " Tipo double: " + numDouble);
        System.out.println("Tipo booleano: " + soltero);
        System.out.println("Tipo char: " + caracter);
        System.out.println("Dígito como carácter: " + digitoComoCaracter);
        System.out.println("Tipo String: " + mensaje);
    }
}
```

Salida:

```text
Tipo byte: 5 Tipo short: 678 Tipo int: 548766666
Tipo long: 75555661589993
Tipo float: 3.14 Tipo double: 5784.9827
Tipo booleano: true
Tipo char: t
Dígito como carácter: 3
Tipo String: Texto de prueba
```

### 14.2. Qué observar

- **Los espacios se escriben:** concatenar no introduce separadores automáticamente. En `"Tipo byte: "` el espacio después de los dos puntos forma parte del texto.
- **El nombre no fija el tipo:** `short numShort` y `short cantidad` declaran ambos un `short`; lo decisivo es el tipo escrito antes del nombre.
- **Comillas y mayúsculas:** `char` utiliza comillas simples; las cadenas, dobles. `String` lleva `S` mayúscula y los booleanos son `true` y `false`, sin comillas.
- **Tipo de los literales:** un decimal ordinario como `5784.9827` es normalmente `double`; un entero ordinario como `30` es normalmente `int`.
- **`String` sí es un tipo:** es un tipo de referencia definido por una clase, no un tipo primitivo.

`'3'` es un carácter que se ve como un dígito. No equivale al número `3`. El contexto de una operación puede utilizar el valor de código de un `char`; para conservar números con los que calcular, elige el tipo numérico que corresponda.

## 15. Operadores aritméticos y división

Los operadores aritméticos permiten realizar cálculos. Su resultado depende también de los tipos de los operandos, especialmente al dividir.

| Operador | Operación | Ejemplo | Resultado |
|---|---|---|---|
| `+` | Suma numérica. | `7 + 2` | `9`. |
| `-` | Resta. | `7 - 2` | `5`. |
| `*` | Multiplicación. | `7 * 2` | `14`. |
| `/` | División según los tipos de los operandos. | `7 / 2` | `3`. |
| `%` | Resto. | `7 % 2` | `1`. |
| `-` delante de un valor | Cambio de signo. | `-7` | `-7`. |

### 15.1. La división de enteros no produce automáticamente decimales

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        int dividendo = 7;
        int divisor = 2;

        System.out.println(dividendo / divisor);
        System.out.println(dividendo / 2.0);
        System.out.println((double) dividendo / divisor);
        System.out.println((double) (dividendo / divisor));
        System.out.println(dividendo % divisor);
    }
}
```

Salida:

```text
3
3.5
3.5
3.0
1
```

Si ambos operandos son enteros, se realiza división entera. Asignar después ese resultado a un `double` o convertirlo después no recupera la fracción que ya se descartó.

En `(double) dividendo / divisor`, el primer operando se convierte **antes** de dividir. Esa conversión explícita se llama *cast*. El programa no cambia permanentemente el tipo de la variable `dividendo`.

**Comparación con Python:** `7 / 2` en Python produce `3.5`; en Java, con esos dos literales enteros, produce `3`. Con operandos negativos, la división entera de Java trunca hacia cero; no debes identificarla sin más con `//` de Python, que redondea hacia menos infinito.

**Potencias:** en Python utilizabas `**`; Java no tiene ese operador de potencia. La operación existe mediante métodos como `Math.pow(base, exponente)`. `^` no es una alternativa para elevar al cuadrado: tiene otro significado.

### 15.2. Dos límites que conviene conocer

La división entera entre cero lanza `ArithmeticException`. La aritmética de punto flotante tiene otras reglas y puede producir infinito o `NaN`; no atribuyas el mismo resultado a todas las divisiones.

Los enteros tienen rango finito. Que un cálculo con `int` exceda ese rango no implica que Java amplíe automáticamente el tipo. Para estos primeros ejercicios, elige tipos y valores apropiados y evita considerar cualquier resultado ejecutado como prueba de que el cálculo es correcto.

## 16. Comparaciones y operadores lógicos

Una comparación produce un booleano. Los operadores lógicos combinan o niegan condiciones booleanas.

| Operador | Significado |
|---|---|
| `>` y `>=` | Mayor, mayor o igual. |
| `<` y `<=` | Menor, menor o igual. |
| `==` y `!=` | Igualdad y desigualdad; su significado depende de los tipos. |
| `&&` | AND: ambas condiciones deben ser verdaderas. |
| `\|\|` | OR: basta que una sea verdadera. |
| `!` | Negación. |

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        int edad = 20;
        boolean tieneEntrada = true;

        System.out.println(edad >= 18);
        System.out.println(edad >= 18 && tieneEntrada);
        System.out.println(edad < 18 || tieneEntrada);
        System.out.println(!tieneEntrada);
        System.out.println(edad == 20);
    }
}
```

Salida: `true`, `true`, `true`, `false` y `true`, en líneas distintas.

`=` asigna; `==` compara. Java no acepta un entero como condición booleana por el mero hecho de ser distinto de cero.

**Cortocircuito:** con `&&`, si la primera condición es falsa, no se evalúa la segunda. Con `||`, si la primera es verdadera, no se evalúa la segunda. Esto puede servir para comprobar una condición antes de realizar una operación que depende de ella.

**Complemento para más adelante:** al comparar textos de tipo `String`, utiliza una operación de contenido como `.equals(...)` cuando ese sea el objetivo. `==` sobre referencias comprueba si referencian el mismo objeto; no es una comparación general del texto. El objetivo de comparar el contenido y el de comprobar si dos referencias apuntan al mismo objeto son distintos.

### 16.1. Expresión condicional: comparación con Python

Ambos lenguajes permiten elegir un valor según una condición, pero utilizan una sintaxis diferente:

```text
Java:   condicion ? valorSiCierto : valorSiFalso
Python: valor_si_cierto if condicion else valor_si_falso
```

La expresión produce uno de los dos valores. En Java suele llamarse **operador ternario**, porque intervienen la condición y las dos alternativas. Es una expresión; no sustituye a cualquier bloque de instrucciones `if`.

## 17. Asignaciones y prioridad de las operaciones

Una asignación cambia el valor que conserva una variable. Las formas compuestas expresan una operación y su asignación en una sola sentencia.

| Forma | Idea básica en los ejemplos con int |
|---|---|
| `numero = 10` | Guarda `10`. |
| `numero += 2` | Aumenta su valor en `2`. |
| `numero -= 2` | Lo reduce en `2`. |
| `numero *= 2` | Lo multiplica por `2`. |
| `numero /= 2` | Divide y guarda el resultado con las reglas del tipo. |
| `numero %= 2` | Conserva el resto de la división. |

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        int numero = 10;
        numero += 2;
        numero *= 3;
        numero -= 6;
        numero /= 4;

        System.out.println(numero);
        System.out.println(2 + 3 * 4);
        System.out.println((2 + 3) * 4);
    }
}
```

Salida: `7`, `14` y `20`, en líneas distintas. El número recorre `10 → 12 → 36 → 30 → 7`: la última operación es división entre enteros.

Para empezar, recuerda que multiplicación, división y resto se agrupan antes que suma y resta; los paréntesis permiten expresar otra agrupación. La concatenación del apartado 13 es otro caso en el que conviene hacer explícita la operación deseada.

las comparaciones de orden (`<`, `<=`, `>`, `>=`) y las de igualdad (`==`, `!=`) no tienen exactamente el mismo nivel; las primeras se agrupan antes. La negación `!` también debe tenerse en cuenta antes de combinar condiciones con `&&` y `||`.

La prioridad determina cómo se agrupa la expresión; no es una regla general de «ejecutar todas las operaciones de cierto signo antes de mirar cualquier otra cosa». Java también tiene reglas de evaluación de operandos. Para estas prácticas, usa expresiones sencillas, paréntesis y cambios de estado en líneas separadas.

## 18. Preincremento, postincremento y decrementos

`++` aumenta una variable en uno; `--` la reduce en uno. La diferencia entre poner el operador antes o después se ve cuando otra parte de la expresión utiliza su valor.

| Expresión | Valor que entrega la expresión | Valor que conserva la variable |
|---|---|---|
| `numero++` | El valor anterior al incremento. | El anterior más uno. |
| `++numero` | El valor después de incrementar. | El anterior más uno. |
| `numero--` | El valor anterior al decremento. | El anterior menos uno. |
| `--numero` | El valor después de decrementar. | El anterior menos uno. |

Para comparar alternativas, puedes comentar unas líneas y ejecutar otras. Ten en cuenta el estado inicial: volver a ejecutar el programa empieza de nuevo en `6`, mientras que dejar activas varias operaciones las encadena dentro de la misma ejecución.

### 18.1. Cuando van solos

Como sentencias aisladas, tanto `numero++;` como `++numero;` aumentan la variable en uno. Al ejecutarlos seguidos, el número aumenta dos veces.

```text
int numero = 6;
numero++;   // Ahora vale 7.
++numero;   // Ahora vale 8.
```

Eso no implica que ambas expresiones entreguen el mismo valor cuando se utilizan dentro de una asignación o de una llamada.

### 18.2. Un ejemplo paso a paso

Sigue el valor de `numero` después de cada operación y distingue ese valor del que recibe la variable de la asignación.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        int numero = 6;
        numero++;
        ++numero;
        System.out.println(numero);

        int numero2 = numero++;
        System.out.println(numero2);
        System.out.println(numero);

        int numero3 = ++numero;
        System.out.println(numero3);
        System.out.println(numero);

        numero--;
        --numero;
        System.out.println("Final: " + numero);
    }
}
```

Salida:

```text
8
8
9
10
10
Final: 8
```

| Paso del programa | numero antes | Dato utilizado en la asignación | numero después |
|---|---|---|---|
| `numero++` aislado | 6 | No se guarda su resultado. | 7. |
| `++numero` aislado | 7 | No se guarda su resultado. | 8. |
| `numero2 = numero++` | 8 | `numero2` recibe 8. | 9. |
| `numero3 = ++numero` | 9 | `numero3` recibe 10. | 10. |
| `numero--` aislado | 10 | No se guarda su resultado. | 9. |
| `--numero` aislado | 9 | No se guarda su resultado. | 8. |

En la explicación del postincremento, piensa «entrega el valor anterior e incrementa la variable». El incremento no espera hasta la siguiente línea ni hasta que vuelva a imprimirse: ya se ha realizado cuando termina esa sentencia.

### 18.3. Pruebas independientes y operaciones consecutivas

Si una prueba parte de `6` y ejecuta directamente `numero2 = ++numero`, ambas variables quedan en `7`. Si después se aplican dos decrementos, `numero` queda en `5`.

En el programa anterior se ejecutan primero dos incrementos aislados y después las dos asignaciones. Por eso aparecen otros números: cambia el estado de partida de cada operación.

Los comentarios con valores esperados deben actualizarse cuando cambian las líneas que se ejecutan. El compilador no contrasta un comentario `// 7` con el resultado real.

### 18.4. Conexión con Python

Python no tiene este operador de incremento con la semántica de Java. Para aumentar una variable en Python utilizabas normalmente `numero += 1`. En Java esa forma también existe; `++` y `--` añaden las variantes de expresión que acabas de estudiar.

Evita mezclar varios incrementos y otros usos de la misma variable en una expresión larga mientras aprendes. Separarlos en líneas permite seguir el estado y comprobar la intención.

## 19. Leer datos con Scanner

`Scanner` es una clase de la biblioteca estándar, en el paquete `java.util`. Puede interpretar datos de entrada y devolver valores de distintos tipos.

```text
import java.util.Scanner;
Scanner sc = new Scanner(System.in);
int numero = sc.nextInt();
```

| Parte | Función |
|---|---|
| `import java.util.Scanner;` | Permite utilizar el nombre simple `Scanner`. |
| `new Scanner(System.in)` | Construye un lector sobre la entrada estándar. |
| `sc` | Variable que referencia ese lector. |
| `sc.nextInt()` | Lee e interpreta el siguiente dato apropiado como `int`. |

En un programa de consola interactivo, la entrada estándar recibe lo que escribes por teclado. Técnicamente `System.in` es un flujo de entrada; también puede recibir datos redirigidos, por lo que no significa siempre y en cualquier entorno «el teclado físico».

### 19.1. Comparación con `input()` de Python

`input()` de Python devuelve un `str`, mientras que `sc.nextInt()` ya devuelve un `int` si la interpretación termina correctamente. No necesitas convertir después ese resultado otra vez mediante un equivalente a `int(...)`.

`Scanner` pertenece a otro paquete, pero forma parte de la biblioteca estándar del JDK: no es una dependencia que tengas que descargar. **Importar no es instalar.**

El `import` permite utilizar el nombre simple `Scanner`. También podrías escribir el nombre completo `java.util.Scanner`. Los tipos de `java.lang`, como `String` y `System`, están disponibles sin una importación ordinaria explícita.

### 19.2. Ejemplo completo de dos lecturas independientes

Este programa pide dos enteros y muestra su suma. Cada dato tiene su propia variable, pero las dos lecturas utilizan el mismo `Scanner`.

```java
package com.example;

import java.util.Scanner;

public class AppMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el primer entero:");
        int n1 = sc.nextInt();
        System.out.println("Introduce el segundo entero:");
        int n2 = sc.nextInt();

        System.out.println("Suma: " + (n1 + n2));
        sc.close();
    }
}
```

Con entradas `8` y `2`, el resultado es `Suma: 10`. Los nombres `n1` y `n2` son distintos porque representan dos datos que queremos conservar a la vez. Basta crear un único `Scanner` al principio y escribir una pregunta y una lectura para cada dato; no necesitas construir otro lector antes de cada `println`.

En este programa independiente, `close()` se ejecuta al terminar la lectura normal. Cerrar el `Scanner` construido sobre `System.in` también cierra ese flujo; si una aplicación necesita seguir leyendo, hay que gestionar un lector compartido y su duración. No crees y cierres un lector nuevo para cada pregunta sin pensar en ello.

### 19.3. Métodos que verás en el autocompletado

| Método | Resultado o comportamiento básico |
|---|---|
| `nextInt()` | Interpreta un entero `int`. |
| `nextLong()` | Interpreta un entero `long`. |
| `nextDouble()` | Interpreta un `double`, según la configuración regional del lector. |
| `nextBoolean()` | Interpreta un booleano admitido por el lector. |
| `next()` | Obtiene el siguiente token de texto. |
| `nextLine()` | Obtiene el resto de la línea y avanza su terminador. |

El separador predeterminado de tokens reconoce espacios en blanco. `next()` no equivale a leer un nombre completo con espacios. Al usar decimales con `nextDouble()`, no supongas sin comprobarlo que en toda configuración el separador sea un punto.

Si escribes `ocho` cuando el programa llama a `nextInt()`, puede aparecer `InputMismatchException`. El programa de la suma no incorpora todavía recuperación de entradas; esa gestión requiere código adicional.

### 19.4. Complemento: combinar un entero y una línea de texto

Tras `nextInt()` puede quedar pendiente el final de línea. Una llamada inmediata a `nextLine()` puede recoger ese resto, que a menudo está vacío, en lugar de esperar el texto nuevo.

```java
package com.example;

import java.util.Scanner;

public class AppMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Edad:");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.println("Nombre completo:");
        String nombre = sc.nextLine();

        System.out.println(nombre + ": " + edad);
        sc.close();
    }
}
```

Con entradas en líneas separadas `30` y `Ana López`, muestra `Ana López: 30`. La llamada intermedia consume el resto de la línea de la edad. Es un complemento para cuando combines lecturas, no una operación que deba insertarse sin motivo después de cualquier método.

## 20. Ejercicio: calcular un interés simple

**Enunciado:** pide al usuario un capital, un rédito anual expresado como porcentaje y un tiempo en meses. Calcula el interés simple y muestra el resultado con una etiqueta clara.

```text
interes = capital * redito * tiempo_meses / 1200
```

Si el interés anual es del 5 %, el dato que se introduce es `5`, no `0.05`, porque la fórmula ya incluye la división entre 100. El rédito puede tener decimales, como `5.5`.

Con capital `1000`, rédito `5` y plazo `12` meses, el interés es `50`; con seis meses, `25`. El resultado es el **interés**, no el capital final. Para obtener el capital con el interés añadido haría falta sumar ambas cantidades.

### 20.1. Un error frecuente al preparar las entradas

Al copiar una lectura para añadir otra pregunta, no repitas la declaración de la misma variable en el mismo ámbito:

```text
int n1 = sc.nextInt();
...
int n1 = sc.nextInt();  // Error: n1 ya está declarada en este ámbito.
```

Si necesitas conservar datos distintos, utiliza nombres distintos. Si quieres sustituir el valor de una variable existente, asigna sin declarar otra vez el tipo. El ejemplo de la suma del apartado 19 muestra dos lecturas con nombres diferentes y un único lector.

### 20.2. Pistas para resolverlo

1. Conserva las unidades: capital, porcentaje anual y meses.
2. Elige nombres que expliquen el dato, como `capital`, `reditoAnual` y `meses`.
3. Decide qué valores deben admitir decimales y qué método de `Scanner` corresponde a cada uno.
4. Escribe la operación evitando una división entera involuntaria.
5. Muestra el resultado con una etiqueta y sus unidades.
6. Comprueba los dos casos de ejemplo y revisa cómo se introducen los decimales en tu configuración.

El denominador `1200` combina `100`, para el porcentaje, y `12`, para convertir los meses en una fracción de año. Introducir `0.05` para el 5 % y dividir además entre 100 reduciría el valor otra vez.

La entrada de decimales depende de la configuración regional de `Scanner`, explicada en el apartado 19. Antes de programar, distingue la fórmula matemática de cómo se representan y leen sus datos.

## 21. Errores habituales al empezar

| Situación | Qué revisar |
|---|---|
| Falta `;` después de `println(...)`. | La sentencia debe terminar correctamente. |
| Se escribe `system` o `string` cuando corresponde `System` o `String`. | Java distingue las mayúsculas. |
| Falta una llave o sobra otra. | Cada bloque abierto debe cerrarse en el lugar adecuado. |
| Se escribe `public class AppMain` en otro archivo público con nombre incompatible. | Correspondencia entre clase y archivo en esta organización. |
| Se cambia el paquete sin ajustar la organización del proyecto. | Declaración `package` y ubicación del código. |
| Se escribe `String nombre = 'Estela';`. | Un texto utiliza comillas dobles; las simples se reservan para el literal `char`. |
| Se asigna `"30"` a una variable `int`. | Es una cadena, no un número convertido automáticamente. |
| Se lee una variable local sin inicializar. | Asignar un valor antes de utilizarlo. |
| Se declara `float medida = 21.5;`. | El literal es `double`; para el ejemplo, utilizar `21.5F` o declarar `double`. |
| Se escribe `byte cantidad = 128;`. | Excede el rango de `byte`. |
| Se utiliza `\a` en un literal. | No pertenece a los escapes válidos de Java. |
| Se ve una salida anterior pese a haber cambiado el código. | Guardar, revisar errores y ejecutar la clase correcta. |
| Se declara dos veces `int n1` en el mismo ámbito. | Utilizar otro nombre para un dato distinto o asignar sin volver a declarar el tipo. |
| Se obtiene `3` al dividir `7 / 2`. | Son operandos enteros; para el resultado decimal, convertir antes de dividir o utilizar un operando apropiado. |
| El resultado de un incremento no coincide con un comentario del código. | Revisar qué líneas están activas y qué valor tiene la variable antes de cada una. |
| `nextInt()` recibe texto que no es un entero válido. | Puede producir `InputMismatchException`; leer un entero no es lo mismo que recoger cualquier texto. |

### 21.1. Compilación, ejecución y lógica

No todos los errores pertenecen al mismo momento:

- **Compilación:** una construcción que no cumple las reglas, como asignar una cadena a `int` en estos ejemplos, impide compilar ese código correctamente.
- **Ejecución:** un programa puede compilar y fallar después por una situación que sucede al usarlo. Por ejemplo, `nextInt()` puede fallar si recibe una palabra en lugar de un entero.
- **Lógica:** puede compilar y ejecutarse, pero mostrar un resultado distinto del que pretendías, como concatenar `2` y `3` cuando querías sumar.

Cuando aparezca un error, lee primero la ubicación y el mensaje. La línea marcada puede ser donde el compilador detecta un problema que empezó antes, por ejemplo una comilla o una llave sin cerrar.

## 22. Práctica inicial con solución

Prepara un programa que conserve una actividad, su responsable, el número de tareas y si está completada. Muestra cada dato con una etiqueta.

```java
package com.example;

public class AppMain {
    public static void main(String[] args) {
        String actividad = "Revisión de documentos";
        String responsable = "Estela";
        int tareas = 3;
        boolean completada = false;

        System.out.println("Actividad: " + actividad);
        System.out.println("Responsable: " + responsable);
        System.out.println("Tareas: " + tareas);
        System.out.println("Completada: " + completada);
    }
}
```

Salida:

```text
Actividad: Revisión de documentos
Responsable: Estela
Tareas: 3
Completada: false
```

Preguntas para comprobar que lo entiendes:

1. **¿Por qué `actividad` es `String`?** Porque conserva un texto.
2. **¿Por qué `tareas` es `int`?** Porque representa una cantidad entera.
3. **¿Por qué `false` no lleva comillas?** Porque queremos un booleano, no una palabra guardada como cadena.
4. **¿Qué cambiarías para mostrar cinco tareas?** El valor inicial o una asignación posterior a `tareas`, manteniendo su tipo.
5. **¿Por qué no se declara un `char` para el nombre completo?** Porque un nombre es una cadena, no una única unidad `char`.

Puedes ampliar la práctica cambiando los valores, reuniendo varios datos en una misma salida o añadiendo un cálculo sencillo. La declaración de variables y la salida por consola bastan para resolver su versión básica.

## 23. Cómo se conectan estos fundamentos

Los tipos determinan qué datos puedes representar y qué operaciones admiten. A partir de esas operaciones se construyen condiciones, repeticiones y estructuras más completas.

| Herramienta | Para qué sirve | Puente con Python |
|---|---|---|
| Condicionales: `if`, `switch` y expresión ternaria. | Elegir un recorrido o un valor según una condición. | La intención de decidir es la misma; cambia la sintaxis y algunas reglas. |
| Bucles: `for`, `while` y `do...while`. | Repetir instrucciones. | Utilizan condiciones y variables cuyo estado debes seguir. |
| Métodos de `String`. | Consultar y transformar texto. | Las cadenas son inmutables: transformar no significa modificar el objeto original. |
| Arrays. | Agrupar elementos con un tipo y una longitud establecidos. | No equivalen a una lista de Python en todos sus comportamientos. |
| Colecciones: `Set`, `List` y `Map`. | Organizar conjuntos, secuencias y asociaciones. | Hay conceptos próximos a conjuntos, listas y diccionarios, con reglas propias. |
| Genéricos. | Expresar tipos de elementos y otros contratos reutilizables. | Ayudan al compilador a comprobar qué valores se utilizan. |
| Clases y objetos. | Reunir estado y comportamiento. | Los conceptos de POO se reutilizan, aunque la sintaxis sea diferente. |

En los métodos de instancia de Java no se declara un parámetro `self` como en Python; `this` permite referirse al objeto actual cuando corresponde. Esa diferencia pertenece al modelo de clases y métodos, no a una ausencia de objetos.

Para tus proyectos, dominar estructura, tipos y errores de compilación te ayudará a revisar componentes Java sin tener que convertir los que ya funcionan en Python. La comparación aplicada a asistentes y desarrollo con IA está en [Python vs Java](pythonVSjava.md).

## 24. Repaso

Comprueba que puedes explicar y aplicar estas ideas:

- Distinguir el archivo fuente `.java`, el bytecode `.class` y su ejecución en la JVM.
- Explicar para qué sirven el JDK y un IDE como Eclipse.
- Identificar el paquete, la clase, `main` y los bloques que cierran las llaves.
- Elegir entre `print` y `println` y predecir la salida.
- Declarar una variable con un tipo apropiado e inicializarla antes de leerla.
- Distinguir los ocho tipos primitivos de `String`.
- Explicar por qué `"3"`, `'3'` y `3` representan datos distintos.
- Usar los sufijos `L` y `F` cuando corresponda.
- Distinguir declarar, inicializar y modificar una variable.
- Combinar texto y cálculos sin confundir suma con concatenación.
- Diferenciar división entera y división con punto flotante.
- Seguir el estado de una variable con preincrementos y postincrementos.
- Interpretar comparaciones y condiciones booleanas.
- Explicar qué permite `import java.util.Scanner` y qué devuelve `nextInt()`.
- Leer varios datos con un único `Scanner` y reconocer el efecto de combinar `nextInt()` con `nextLine()`.
- Detectar una declaración local duplicada y distinguirla de una asignación.
- Resolver el planteamiento del interés simple conservando los tipos y las unidades.
- Distinguir un error de compilación, uno de ejecución y uno de lógica.
