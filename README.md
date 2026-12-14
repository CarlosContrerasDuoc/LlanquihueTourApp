# LlanquihueTourApp

Sistema de gestión para la agencia de turismo **Llanquihue Tour**, desarrollado en Java para la asignatura Desarrollo Orientado a Objetos I (Duoc UC).

**Autor:** Carlos Contreras

## Descripción

Esta versión amplía el sistema de semanas anteriores para gestionar distintas entidades de la agencia (servicios turísticos, guías, colaboradores externos y vehículos) desde una misma colección. Para lograrlo se usa:

- Una **interfaz común** (`Registrable`) que define un contrato de comportamiento.
- **Herencia y polimorfismo** entre las clases de las entidades.
- Una **colección genérica** (`ArrayList<Registrable>`) recorrida con `for-each`, donde `instanceof` diferencia el tipo real de cada objeto.
- Una **interfaz gráfica básica** con `JOptionPane` para ingresar y visualizar entidades.

## Estructura del proyecto

```
LlanquihueTourApp
└── src
    ├── model   → interfaz y clases de las entidades
    ├── data    → gestión de la colección
    └── ui      → interfaz gráfica y clase principal
```

## Clases e interfaces

### Paquete `model`

| Clase / Interfaz | Descripción |
|---|---|
| `Registrable` | Interfaz con el método `mostrarResumen()`, contrato común de todas las entidades. |
| `Persona` | Superclase con nombre y RUT. Implementa `Registrable`. |
| `GuiaTuristico` | Hereda de `Persona`. Agrega el idioma. |
| `ColaboradorExterno` | Hereda de `Persona`. Agrega la empresa. |
| `ServicioTuristico` | Superclase de los servicios, con nombre y duración. Implementa `Registrable`. |
| `RutaGastronomica` | Hereda de `ServicioTuristico`. Agrega el número de paradas de degustación. |
| `PaseoLacustre` | Hereda de `ServicioTuristico`. Agrega el tipo de embarcación. |
| `ExcursionCultural` | Hereda de `ServicioTuristico`. Agrega el sitio patrimonial visitado. |
| `Vehiculo` | Implementa `Registrable` directamente. Guarda patente y capacidad de pasajeros. |

### Paquete `data`

| Clase | Descripción |
|---|---|
| `GestorEntidades` | Mantiene un `ArrayList<Registrable>` con datos de ejemplo, permite agregar entidades y las recorre usando `instanceof` para aplicar lógica distinta según el tipo. |

### Paquete `ui`

| Clase | Descripción |
|---|---|
| `MenuPrincipal` | Menú gráfico con `JOptionPane`: agregar guía, vehículo o colaborador, y ver entidades. Valida datos vacíos y capacidad numérica. |
| `Main` | Clase principal. Crea el gestor y lanza el menú. |

## Funcionamiento

1. Al iniciar, el gestor carga 6 entidades de ejemplo.
2. El menú permite registrar nuevos guías, vehículos y colaboradores mediante cuadros de diálogo.
3. La opción **Ver entidades** muestra los resúmenes en una ventana y, por consola, el detalle diferenciado por tipo con `instanceof`.

## Cómo ejecutar

**Requisitos:** JDK 8 o superior y Apache NetBeans.

### Desde NetBeans

1. Clona el repositorio o descárgalo como ZIP:
   ```
   git clone https://github.com/CarlosContrerasDuoc/LlanquihueTourApp.git
   ```
2. En NetBeans, ve a *File → New Project → Java with Existing Sources* (categoría *Java*, tipo *Java Project with Existing Sources*).
3. Ponle un nombre al proyecto y, en el paso de *Source Package Folders*, agrega la carpeta `src` del repositorio clonado.
4. Abre la clase `Main` (paquete `ui`).
5. Haz clic derecho sobre `Main.java` y elige **Run File** (o presiona `Shift + F6`).
6. Usa el menú gráfico y revisa la consola de salida de NetBeans para ver el resultado de **Ver entidades**.
