# LlanquihueTourApp

Sistema de gestión para la agencia de turismo **Llanquihue Tour**, desarrollado en Java para la asignatura Desarrollo Orientado a Objetos I (Duoc UC).

**Autor:** Carlos Contreras

## Descripción

El proyecto permite gestionar diferentes entidades de una agencia de turismo, principalmente guías turísticos y vehículos, utilizando programación orientada a objetos.

Para desarrollar el sistema se utilizan los siguientes conceptos:

- **Encapsulamiento:** atributos privados y métodos getters y setters.
- **Herencia:** la clase `Guia` hereda de `Persona`.
- **Composición:** la clase `Persona` contiene un objeto de tipo `Direccion`.
- **Interfaz:** `Registrable` establece un método común para las entidades.
- **Polimorfismo:** una colección `ArrayList<Registrable>` permite almacenar distintos tipos de objetos.
- **Excepciones personalizadas:** validación de RUT mediante `RutInvalidoException`.
- **Archivos de texto:** lectura de datos desde un archivo externo `.txt`.

## Estructura del proyecto

```text
LlanquihueTourApp
├── src
│   ├── app       → Clase principal
│   ├── data      → Gestión de registros
│   ├── model     → Clases e interfaz del sistema
│   └── utils     → Validaciones, excepciones y lectura de archivos
│
└── datos.txt     → Archivo con datos iniciales
```

## Clases e interfaces

### Paquete `model`

| **Clase / Interfaz** | **Descripción** |
|---|---|
| `Registrable` | Interfaz que define el método `mostrarResumen()`, utilizado por las entidades registrables. |
| `Persona` | Clase principal que almacena RUT, nombre, teléfono y dirección. Implementa `Registrable`. |
| `Guia` | Hereda de `Persona`. Agrega la especialidad y los años de experiencia del guía. |
| `Direccion` | Almacena la calle, número y ciudad de una persona. Se utiliza mediante composición. |
| `Vehiculo` | Implementa `Registrable`. Almacena el modelo y la capacidad del vehículo. |

### Paquete `data`

| **Clase** | **Descripción** |
|---|---|
| `GestorRegistro` | Mantiene una colección `ArrayList<Registrable>`. Permite agregar registros, buscar por RUT, filtrar guías y generar un resumen de las entidades utilizando polimorfismo e `instanceof`. |

### Paquete `utils`

| **Clase** | **Descripción** |
|---|---|
| `LectorArchivo` | Lee los datos almacenados en `datos.txt`, convierte cada línea en un objeto y lo agrega al gestor. |
| `ValidadorRut` | Realiza una validación básica del RUT, comprobando que los números sean positivos. |
| `RutInvalidoException` | Excepción personalizada que permite controlar errores relacionados con la validación del RUT. |

### Paquete `app`

| **Clase** | **Descripción** |
|---|---|
| `Main` | Clase principal del programa. Crea el gestor, carga los datos iniciales desde el archivo TXT y permite registrar guías y vehículos mediante cuadros de diálogo. |

## Funcionamiento

1. Al iniciar el programa, se crea una instancia de `GestorRegistro`.
2. El sistema utiliza `LectorArchivo` para cargar los datos iniciales desde `datos.txt`.
3. El usuario puede ingresar nuevos registros de guías y vehículos mediante ventanas de diálogo `JOptionPane`.
4. Los registros se almacenan en una colección `ArrayList<Registrable>`.
5. El sistema permite buscar guías por RUT y filtrar los registros según su tipo.
6. Finalmente, se genera un resumen de las entidades registradas, utilizando el método `mostrarResumen()` y polimorfismo.

**Importante:** Los nuevos registros se agregan a la colección durante la ejecución del programa. La carga inicial de información se realiza desde el archivo `datos.txt`.

## Cómo ejecutar

**Requisitos:** JDK 8 o superior y Apache NetBeans.

### Desde NetBeans

1. Clona el repositorio o descárgalo como ZIP:

   ```bash
   git clone https://github.com/CarlosContrerasDuoc/LlanquihueTourApp.git
   ```

2. Abre Apache NetBeans.

3. Selecciona **File → Open Project** y busca la carpeta del proyecto descargado.

4. Abre la clase `Main.java`, ubicada en el paquete `app`.

5. Haz clic derecho sobre `Main.java` y selecciona **Run File** (o presiona `Shift + F6`).

6. Utiliza las ventanas de diálogo para ingresar los registros y visualizar el resumen del sistema.

---

**Duoc UC – Desarrollo Orientado a Objetos I**
