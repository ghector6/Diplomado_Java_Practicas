# PracticaModulo1 — Plan de repaso de 2 semanas

Proyecto de IntelliJ IDEA (sin Maven ni Gradle, JDK 17) para resolver los ejercicios del plan
`Plan de estudio - Módulo 1.md`, que forma parte de los apuntes del repositorio
[Diplomado_Java](https://github.com/ghector6/Diplomado_Java).

## Estructura

```
src/
  dia01/ … dia06/    Semana 1: POO (verificación con main y consola)
  dia08/ … dia13/    Semana 2: excepciones, enum, lambdas y ArrayList
test/
  dia08/ … dia13/    Pruebas JUnit 5 (opcionales)
```

No hay carpeta para los días 7 y 14 porque son de descanso.

## Reglas de trabajo

1. Cada día usa su propio paquete. La primera línea de cada archivo es, por ejemplo, `package dia03;`.
   Las soluciones del plan están escritas sin paquete: solo agrega esa línea.
2. El día 4 continúa el día 3: copia `Empleado`, `Gerente` y `Becario` de `dia03` a `dia04` y modifica las copias.
3. Las pruebas de un día van en el mismo paquete que su código (`test/dia08` usa `package dia08;`).
4. La carpeta `test/` ya está marcada como *Test Sources Root*. En el día 8 solo falta agregar JUnit 5
   (paso 3 del plan). Si IntelliJ descarga la biblioteca en `lib/`, inclúyela en el commit.

## Flujo con git

1. Resuelve el ejercicio **sin ver la solución** → `git commit -m "Día 3: intento herencia"`.
2. Verifica con la salida esperada (y JUnit si lo usas) y corrige → `git commit -m "Día 3: corrige constructor de Gerente"`.
3. `git push` y marca el día como completado en el plan de Obsidian.
