# Juego de Lucha - Factory Method + Decorador

Combate por turnos en consola hecho en Java. El proyecto usa Maven y está preparado para ejecutarse en GitHub Codespaces.

## Requisitos

- Java 17
- Maven 3.9 o superior

En GitHub Codespaces estos requisitos quedan instalados automáticamente con el archivo `.devcontainer/devcontainer.json`.

## Ejecutar en Codespaces o terminal

Compilar el proyecto:

```bash
mvn compile
```

Ejecutar el juego:

```bash
mvn exec:java
```

Ejecutar pruebas:

```bash
mvn test
```

Si quieres limpiar archivos generados antes de compilar, puedes usar:

```bash
mvn clean compile
```

En Windows con carpetas sincronizadas por OneDrive, `clean` puede mostrar avisos si OneDrive bloquea temporalmente la carpeta `target/`. En Codespaces no deberías tener ese problema.

## Estructura

```text
src/main/java/com/juego/
  app/          Clase principal del juego
  model/        Personajes base
  factory/      Factory Method para crear personajes
  decorator/    Decoradores de Guerrero y Mago
  terminal/     Utilidades visuales de consola
```

## Clases disponibles

- Normal: 100 HP, daño de 10 a 30.
- Guerrero: 100 HP, daño base +5 y armadura que reduce 20% del daño recibido.
- Mago: 90 HP y daño multiplicado por 1.5.
