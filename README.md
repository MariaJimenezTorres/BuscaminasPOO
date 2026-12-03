# Juego de Buscaminas en Consola (POO - Java)

Proyecto final de **Programación Orientada a Objetos (POO)** desarrollado en Java como una aplicación de consola aplicando el patrón **Modelo-Vista-Controlador (MVC)**, principios de POO, manejo de excepciones (estándar y personalizadas), persistencia de datos, buenas prácticas (**KISS** y **DRY**) y pruebas unitarias con **JUnit (TDD)**.

## Integrantes del equipo
- Integrante 1
- Integrante 2
- Integrante 3
- Integrante 4

## Descripción del juego
El juego consiste en un tablero de **10x10** (filas `A`–`J` y columnas `1`–`10`) con **10 minas** colocadas aleatoriamente. El jugador descubre casillas o marca casillas sospechosas con `P` hasta descubrir todas las casillas seguras (victoria) o pisar una mina (derrota).
- `X`: ubicación de una mina.
- `V`: espacio vacío seleccionado (sin minas adyacentes).
- `1`–`8`: cantidad de minas en las casillas vecinas (incluyendo diagonales).
- `P`: casilla marcada como sospechosa por el jugador.
- `#`: casilla cubierta.

## Arquitectura y paquetes del proyecto
- `modelo`: `Tablero`, `Casilla` (clase abstracta), `CasillaMina`, `CasillaSegura`, `Jugador` e interfaz `Marcable`.
- `vista`: `ConsolaVista` (interfaz por consola, menús y lectura de entradas).
- `controlador`: `ControladorBuscaminas` (flujo del juego, coordinación MVC y punto de entrada `main`).
- `excepciones`: `CasillaYaDescubiertaException` y `CoordenadaInvalidaException` (además del manejo de `InputMismatchException` y `ArrayIndexOutOfBoundsException`).
- `persistencia`: `EstadoPartida` y `GestorArchivos` (serialización binaria `.dat` y exportación de resumen en `.txt`).
- `test`: `TableroTest` (pruebas unitarias con JUnit 5).

## Requisitos e instalación
1. Tener instalado **Java (JDK 17 o superior, probado con Java 25)** y **Eclipse IDE** con soporte para **JUnit 5**.
2. Clonar el repositorio desde GitHub:
   ```bash
   git clone [)
