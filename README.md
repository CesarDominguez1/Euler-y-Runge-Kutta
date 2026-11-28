# Actividad Unidad 6 - Resolución Numérica de EDOs

Proyecto Java para resolver los problemas de valor inicial indicados en la actividad.

## Requisitos
- JDK 8 o superior.
- Terminal o IDE Java (NetBeans, IntelliJ IDEA o Eclipse).

## Problemas
1. Euler: y' = x - y, y(0) = 1, hasta x = 0.3. Se prueban h = 0.1, 0.05 y 0.01.
2. Runge-Kutta de cuarto orden: y' = x + y, y(0) = 1, hasta x = 0.3. Se usa h = 0.1.

## Compilar y ejecutar
Desde la carpeta `src`:

```bash
javac MetodoEuler.java MetodoRungeKutta.java
java MetodoEuler
java MetodoRungeKutta
```

Cada programa imprime la aproximación numérica, la solución exacta y el error absoluto en cada paso.

## Soluciones exactas usadas
- Euler: y(x) = x - 1 + 2e^(-x)
- RK4: y(x) = 2e^x - x - 1
