# Java Learning Path

Recorrido de práctica progresiva en Java: desde fundamentos hasta programación funcional. Cada ejercicio está aislado por concepto, con el objetivo de afianzar cada tema antes de combinarlo con el siguiente.

## 🎯 Objetivo

Construir dominio independiente de Java —sin depender de asistencia externa— avanzando de forma incremental: sintaxis básica → programación orientada a objetos → generics → programación funcional.

## 🗺️ Roadmap

### ✅ Fase 1 — Fundamentos
Variables, condicionales, loops, arrays, manejo básico de excepciones.

| Ejercicio | Tema | Estado |
|---|---|---|
| `ClasificadorNumeros.java` | Condicionales (`if/else`, `switch`) | ✅ Completado |
| `AnalizadorVentas.java` | Loops (`for`, `while`), arrays, acumuladores | ✅ Completado |
| `InventarioProductos.java` | Arrays, loops anidados (bubble sort) | ✅ Completado |
| `ValidadorTransacciones.java` | Excepciones (`try/catch`, `throw`, excepciones personalizadas) | ✅ Completado |
### ⬜ Fase 2 — Programación Orientada a Objetos
Encapsulación, herencia, clases abstractas, polimorfismo.

### ⬜ Fase 3 — Generics y Comparable
Generics básicos, `Comparable`/`compareTo`, `Collections.sort`.

### ⬜ Fase 4 — Programación Funcional
Lambdas, `Predicate`/`Function`/`Consumer`/`BiFunction`, `Optional`, Stream API.

## 📁 Estructura

```
java-learning-path/
├── 01-fundamentos/
│   ├── condicionales/
│   ├── loops/
│   ├── arrays/
│   └── excepciones/
├── 02-poo/
├── 03-generics-comparable/
└── 04-programacion-funcional/
```

## 🛠️ Cómo ejecutar los ejercicios

Cada archivo `.java` es independiente y contiene su propio `main`. Para compilar y ejecutar cualquiera:

```bash
javac ruta/al/Archivo.java
java -cp ruta/al Archivo
```

---
*Repositorio en construcción — se actualiza a medida que avanzo en cada fase.*