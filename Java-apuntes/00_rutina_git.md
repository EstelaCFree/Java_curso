# Git — Rutina diaria del curso de Java

- Repositorio de la profesora: https://github.com/anaisabelveg/Java_Fundae
- Mi fork: https://github.com/EstelaCFree/Java_curso
- Carpeta local y workspace de Eclipse: `Java-clase`
- Mis apuntes y ejercicios: `Java-clase/Java-apuntes/`

---

## 0. Configuración inicial (solo una vez)

### 0.1. Mi fork (hecho)

Ya está creado: https://github.com/EstelaCFree/Java_curso

### 0.2. Primer Mac (hecho)

`Java-clase` ya es un repositorio conectado con mi fork (`origin`) y con el de la profesora (`upstream`). El `.gitignore` deja fuera `.metadata/` y los compilados.

### 0.3. En el otro Mac (pendiente)

Si allí ya existe una carpeta `Java-clase`, cerrar Eclipse y renombrarla antes (por ejemplo, a `Java-clase-antigua`). Después:

```bash
cd "$HOME/Proyectos/ideas seminarios/cursos"
git clone -c core.precomposeunicode=false https://github.com/EstelaCFree/Java_curso.git Java-clase
cd Java-clase
git remote add upstream https://github.com/anaisabelveg/Java_Fundae.git
```

Después, abrir Eclipse y elegir `Java-clase` como workspace.

---

## 1. Al empezar la clase

Abrir la terminal en la carpeta `Java-clase`:

```bash
cd "$HOME/Proyectos/ideas seminarios/cursos/Java-clase"
```

Comprobar que no hay cambios pendientes:

```bash
git status
```

Actualizar mis archivos desde GitHub y descargar las novedades de la profesora:

```bash
git pull --ff-only origin main
git fetch upstream
git merge upstream/main -m "Actualizar desde la profesora"
git push origin main
```

(El `-m` es imprescindible: sin él, Git abre un editor para pedir el mensaje. Ver «Si se abre el editor» abajo.)

Si Eclipse ya estaba abierto, seleccionar el proyecto y pulsar `F5` (Refresh) para que vea los cambios.

## 2. Durante la clase (Eclipse)

- No modificar los archivos originales de la profesora.
- Guardar mis apuntes y ejercicios en `Java-apuntes/`, ordenados por módulo.

### Crear un proyecto mío

Eclipse, por defecto, crea los proyectos en la raíz de `Java-clase`, y **ahí la rutina de cierre no los guarda**.

1. `File` → `New` → `Java Project`.
2. Poner el nombre del proyecto.
3. **Desmarcar `Use default location`**.
4. En `Location`, elegir la ruta completa, terminada en el nombre del proyecto: `.../Java-clase/Java-apuntes/modulo1/NombreProyecto`.
5. `Finish`.

### Abrir un ejemplo de la profesora

- Si es un `.zip` con un proyecto de Eclipse: `File` → `Import` → `General` → `Existing Projects into Workspace` → `Select archive file`.
- La copia que importa Eclipse es para probar: la rutina de cierre no la sube. Puede aparecer en `git status` como `Untracked`; es normal.
- Si quiero conservar mis cambios sobre un ejemplo, crear un proyecto mío en `Java-apuntes/` y copiar allí las clases.

## 3. Al terminar la clase

En Eclipse, guardar todo (`Cmd + Shift + S`).

Comprobar los cambios:

```bash
cd "$HOME/Proyectos/ideas seminarios/cursos/Java-clase"
git status
```

Guardar y subir mis apuntes y ejercicios:

```bash
git add Java-apuntes/
git commit -m "Cierre de la clase, apuntes incluidos"
git push origin main
```

Puedo cambiar el mensaje del commit para indicar lo que he trabajado ese día.

## 4. Cuando cambie de ordenador

**En el ordenador que dejo:**

```bash
git status
git add Java-apuntes/
git commit -m "Guardar progreso"
git push origin main
```

Si no hay cambios pendientes, no necesito hacer commit.

**En el ordenador donde voy a trabajar:**

```bash
git pull --ff-only origin main
```

Si también quiero actualizar los materiales de la profesora:

```bash
git fetch upstream
git merge upstream/main -m "Actualizar desde la profesora"
git push origin main
```

Los proyectos nuevos no aparecen solos en Eclipse, porque cada Mac tiene su propio workspace. Importarlos una vez:

1. `File` → `Import` → `General` → `Existing Projects into Workspace`.
2. `Select root directory` → elegir `Java-apuntes`.
3. Marcar `Search for nested projects` y los proyectos que falten.
4. **No** marcar `Copy projects into workspace`.
5. `Finish`.

---

## Si se abre el editor (Vim) y no puedo salir

Pasa si hago `git merge` o `git commit` sin `-m "mensaje"`.

1. Pulsar `ESC`.
2. Escribir `:wq` y pulsar `Enter` (guarda y sale; el merge se completa con el mensaje por defecto).

Si en lugar del texto aparece **«ATTENTION / Found a swap file»** (pasa cuando la vez anterior se cerró la terminal con Vim abierto): pulsar `D` (Delete it) y seguir con los pasos 1–2.

Si ya cerré la terminal y `git status` dice **«All conflicts fixed but you are still merging»**:

```bash
git commit -m "Actualizar desde la profesora"
```

---

## Recordatorios

- **origin:** mi fork (`EstelaCFree/Java_curso`).
- **upstream:** repositorio de la profesora (`anaisabelveg/Java_Fundae`).
- **pull:** descargar e integrar cambios.
- **fetch:** descargar novedades sin integrarlas.
- **merge:** integrar cambios.
- **commit:** guardar cambios localmente.
- **push:** subir cambios a GitHub.
- Ejecutar los comandos desde la carpeta `Java-clase`.
- Si en algún Mac la carpeta está en otra ruta, ajustar el `cd`.
- Antes de sincronizar, comprobar que no tengo cambios locales sin guardar en un commit.
- Si Git muestra conflictos o errores, resolverlos antes de continuar.
- **Un commit sin push no se sincroniza con el otro Mac.**
- El fork es público: no guardar contraseñas ni datos personales en `Java-apuntes/`.
