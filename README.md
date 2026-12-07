# LlanquihueTourApp

Sistema de gestión de servicios turísticos para la agencia Llanquihue Tour.

**Autor:** [Carlos Contreras]

**Asignatura:** Desarrollo Orientado a Objetos I, Duoc UC

**Actividad:** Semana 7, "Aplicando polimorfismo y colecciones genéricas"

## Desarrollo de la Semana 7

- Se sobrescribió `mostrarInformacion()` en `RutaGastronomica`,
  `PaseoLacustre` y `ExcursionCultural`, usando `@Override`.
- `ServicioTuristico` (superclase) define una implementación base de
  `mostrarInformacion()`, que cada subclase extiende con su información propia.
- `GestorServicios` almacena 5 servicios de distintos tipos en una
  `List<ServicioTuristico>`.
- La lista se recorre con un `for-each` y cada objeto muestra su información
  según su tipo real (polimorfismo), sin usar `instanceof`.
- El proyecto está organizado en los paquetes `model`, `data` y `ui`.

## Estructura del proyecto

```
LlanquihueTourApp/
├── README.md
└── src/
    ├── model/   ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural
    ├── data/    GestorServicios
    └── ui/      Main
```

## Requisitos

- JDK 8 o superior.

## Compilar y ejecutar

Desde la carpeta raíz del proyecto:

```
javac -encoding UTF-8 -d out src/model/*.java src/data/*.java src/ui/*.java
java -cp out ui.Main
```

También se puede ejecutar desde NetBeans con **Run > Run Project**.

## Ejemplo de salida

```
Servicio: Experiencia Gastronomica en Puerto Octay | Duracion: 3.5 horas | Tipo: Ruta Gastronomica | Paradas de degustacion: 5
Servicio: Recorrido por Lago Llanquihue | Duracion: 2.5 horas | Tipo: Paseo Lacustre | Embarcacion: Yate
Servicio: Visita Histórica a Osorno | Duracion: 3.0 horas | Tipo: Excursion Cultural | Sitio Patrimonial: Museo Histórico Municipal
```
