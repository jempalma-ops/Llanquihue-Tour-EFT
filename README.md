
![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## Sistema de Gestión Turística y Logística – Llanquihue Tour

## 👤 Autor del proyecto

- **Nombre completo:** Jemima Palma Lillo
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la Evaluación Final Transversal de la asignatura *Desarrollo Orientado a Objetos I* de Duoc UC.

Llanquihue Tour es un sistema de gestión turística y logística desarrollado en Java, cuyo objetivo es administrar servicios turísticos, clientes, reservas y recursos asociados a una agencia de turismo.

El sistema permite registrar clientes, gestionar reservas de servicios turísticos, consultar un catálogo de tours y registrar recursos de la agencia, como guías turísticos, vehículos y colaboradores externos.

El proyecto fue desarrollado aplicando los principales fundamentos de la programación orientada a objetos, incluyendo encapsulamiento, composición, herencia, polimorfismo e interfaces. Además, incorpora colecciones genéricas, lectura de archivos de texto, validaciones y manejo de excepciones.

La interacción con el usuario se realiza mediante ventanas de diálogo utilizando la biblioteca `JOptionPane` de Java.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 Llanquihue Tour Semana 9/
│
├── 📁 resources/
│   └── tours.txt
│
└── 📁 src/
    │
    ├── 📁 app/
    │   └── Main.java
    │
    ├── 📁 data/
    │   ├── GestorDatos.java
    │   ├── GestorEntidades.java
    │   └── GestorReservas.java
    │
    ├── 📁 interfaces/
    │   └── Registrable.java
    │
    ├── 📁 model/
    │   ├── CategoriaTour.java
    │   ├── Cliente.java
    │   ├── ColaboradorExterno.java
    │   ├── Financiamiento.java
    │   ├── GuiaTuristico.java
    │   ├── Persona.java
    │   ├── RecursoAgencia.java
    │   ├── Reserva.java
    │   ├── ServicioTuristico.java
    │   ├── Tour.java
    │   ├── Ubicacion.java
    │   └── Vehiculo.java
    │
    └── 📁 utils/
        ├── Validador.java
        └── ValidadorRut.java
```

---

## 🛠️ Principales conceptos de programación orientada a objetos aplicados

### 🔒 Encapsulamiento

Se utilizan atributos privados y métodos getters y setters para controlar el acceso a los datos de las clases.

### 🧩 Composición

Se implementa mediante relaciones entre objetos, como:

- `Cliente` y `Ubicacion`.
- `Tour` y `Financiamiento`.
- `Tour` y `CategoriaTour`.

### 🌳 Herencia

Se reutilizan atributos y comportamientos mediante relaciones entre clases:

- `Cliente` hereda de `Persona`.
- `Tour` hereda de `ServicioTuristico`.
- `GuiaTuristico`, `Vehiculo` y `ColaboradorExterno` heredan de `RecursoAgencia`.

### 🔄 Polimorfismo

Se utiliza mediante la sobrescritura de métodos y el almacenamiento de diferentes tipos de recursos en una colección común de tipo `Registrable`.

### 📋 Interfaces

Se implementa la interfaz `Registrable`, que establece el método `mostrarResumen()` para las clases que representan recursos registrables de la agencia.

### 📚 Colecciones genéricas

Se utilizan colecciones `ArrayList` para administrar tours, clientes, reservas y recursos de la agencia.

### ⚠️ Validaciones y excepciones

Se incorporan validaciones para controlar datos vacíos, valores incorrectos y entradas numéricas inválidas, junto con el manejo de excepciones para evitar interrupciones ante determinados errores.

---

## ⚙️ Funcionalidades del sistema

### 1. Gestión turística

- Registro de clientes.
- Validación básica de los datos ingresados.
- Registro de reservas asociadas a clientes y servicios turísticos.
- Visualización de las reservas registradas.
- Consulta del catálogo de servicios turísticos.

### 2. Gestión logística

- Registro de guías turísticos.
- Registro de vehículos.
- Registro de colaboradores externos.
- Visualización de los recursos registrados y resumen de cantidades por categoría.

### 3. Carga de servicios turísticos

- Lectura de información desde el archivo `resources/tours.txt`.
- Validación de los registros leídos.
- Creación de objetos `Tour`.
- Almacenamiento de los servicios turísticos en una colección `ArrayList`.

---

## 📂 Archivo de recursos

El archivo `tours.txt` contiene los datos iniciales de los servicios turísticos.

Cada registro utiliza el carácter punto y coma (`;`) como separador y contiene los siguientes campos:

1. Nombre del tour.
2. Ubicación.
3. Duración en horas.
4. Precio.
5. Tipo de financiamiento.
6. Descripción del financiamiento.
7. Categoría del tour.
8. Descripción de la categoría.

Este archivo permite cargar los servicios turísticos al iniciar el programa, evitando tener que crear cada tour manualmente desde la interfaz.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone [https://github.com/jempalma-ops/Llanquihue-Tour-EFT.git]
```

2. Abre IntelliJ IDEA.

3. Selecciona la opción para abrir un proyecto existente y busca la carpeta `Llanquihue Tour Semana 9`.

4. Verifica que la estructura de carpetas se mantenga correctamente, especialmente la carpeta `resources` y el archivo `tours.txt`.

5. Verifica que el proyecto tenga configurado un JDK compatible.

6. Ejecuta el archivo `Main.java`, ubicado en el paquete `app`.

7. Utiliza las opciones de los menús para acceder a las funcionalidades de gestión turística y logística.

---

## 🚀 Tecnologías y herramientas utilizadas

- **Lenguaje de programación:** Java.
- **Entorno de desarrollo:** IntelliJ IDEA.
- **Interfaz gráfica:** Java Swing (`JOptionPane`).
- **Control de versiones:** Git.
- **Repositorio remoto:** GitHub.
- **Almacenamiento de datos iniciales:** Archivo de texto `.txt`.

---

## 🔮 Mejoras futuras

Como oportunidades de mejora para una futura versión del sistema, se consideran:

- Incorporar persistencia de clientes, reservas y recursos de la agencia mediante archivos.
- Implementar un calendario para seleccionar fechas de reserva y evitar fechas pasadas.
- Mejorar las validaciones de teléfonos y patentes.
- Incorporar una validación matemática completa del RUT.
- Evitar el registro de patentes y reservas duplicadas.
- Mejorar la interfaz gráfica para facilitar la experiencia del usuario.

---

**Repositorio GitHub:** (https://github.com/jempalma-ops/Llanquihue-Tour-EFT.git)

**Fecha de entrega:** [20/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal (EFT)
