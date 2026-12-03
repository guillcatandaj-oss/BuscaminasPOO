# BuscaminasPOO
## Descripción
BuscaminasPOO es una aplicación desarrollada en Java que implementa una versión en consola del clásico juego Buscaminas. El proyecto fue desarrollado aplicando Programación Orientada a Objetos y el patrón de arquitectura Modelo Vista Controlador (MVC).

El objetivo principal es permitir al usuario interactuar con un tablero de juego de 10x10 posiciones, descubrir casillas, identificar minas y poner a prueba la lógica de exploración característica del Buscaminas.

# Objetivos
- Aplicar los principios de Programación Orientada a Objetos.
- Utilizar herencia, polimorfismo e interfaces.
- Implementar encapsulamiento mediante atributos privados.
- Gestionar errores mediante excepciones personalizadas.
- Aplicar persistencia utilizando serialización.
- Implementar el patrón MVC.
# Funcionalidades Implementadas
## Tablero
. Creación automática de tablero 10x10.
. Generación aleatoria de minas.
. Cálculo automático de minas adyacentes.
. Descubrimiento de casillas.
. Descubrimiento recursivo de áreas vacías.
. Detección de condición de victoria.
. Detección de condición de derrota.
## Interacción con el usuario
. Lectura de coordenadas desde consola.
. Validación de coordenadas.
. Visualización dinámica del tablero.
. Marcado y desmarcado de casillas.
## Persistencia
. Guardado de partidas mediante serialización.
. Carga de partidas guardadas.
## Pruebas
- CasillaTest.
- TableroTest.
# Estructura del Proyecto
src
│
├── controlador
│   └── JuegoControlador.java
│
├── excepciones
│   ├── CasillaMarcadaException.java
│   ├── CasillaYaDescubiertaException.java
│   └── CoordenadaInvalidaException.java
│
├── interfaces
│   └── Descubrible.java
│
├── modelo
│   ├── Casilla.java
│   ├── CasillaNormal.java
│   ├── CasillaMina.java
│   ├── Juego.java
│   ├── Jugador.java
│   └── Tablero.java
│
├── persistencia
│   ├── GestorArchivo.java
│   └── Serializador.java
│
├── test
│   ├── CasillaTest.java
│   └── TableroTest.java
│
└── vista
    └── ConsolaVista.java
# Conceptos de Programación Orientada a Objetos Utilizados
## Herencia
Casilla
├── CasillaNormal
└── CasillaMina
## Interfaces
Descubrible
## Polimorfismo
Implementación del método:

mostrarContenido()
en las clases derivadas.

## Encapsulamiento
Uso de atributos privados y métodos getters y setters para acceder a la información de los objetos.

## Excepciones Personalizadas
CasillaYaDescubiertaException
CasillaMarcadaException
CoordenadaInvalidaException
# Tecnologías Utilizadas
Java
Eclipse IDE
Git
GitHub
# Ejecución
## Clonar repositorio
git clone https://github.com/guillcatandaj-oss/BuscaminasPOO.git
## Abrir proyecto
Importar el proyecto en Eclipse.

## Ejecutar
Ejecutar la clase:

JuegoControlador.java como aplicación Java.

# Autor
Jessica Guillcatanda

Universidad Politécnica Salesiana
2do Ciclo - POO
