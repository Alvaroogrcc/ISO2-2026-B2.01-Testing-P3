# Diseño de pruebas — Riego Invernadero (Paso 2: Juan/Victor)

## Apartado 1. Pseudocódigo

```
recomendarRiego(humedad, temperatura, previsionLluvia, hora):
  si humedad<0 o humedad>100 o hora<0 o hora>23 → devolver "error"
  enFranja ← (hora>=12 y hora<16)
  si humedad<10 y enFranja                        → "Riego Critico"
  si humedad>60 y temperatura<5                   → "Drenaje de Emergencia"
  si humedad<40 y previsionLluvia                 → "No Regar"
  si enFranja                                     → "Posponer Riego"
  si humedad<20 y temperatura>25 y no lluvia      → "Riego Intenso"
  si 20<=humedad<=40 y temperatura>25 y no lluvia → "Riego Ligero"
  devolver "Sin Acción"
```
## Apartado 2. Identificar las unidades de prueba

La unidad de prueba es el método `recomendarRiego()`, ya que contiene la lógica principal del sistema de riego y decide qué acción realizar según los valores recibidos.

**Unidad de prueba:**
- Método: `recomendarRiego(humedad, temperatura, previsionLluvia, hora)`.
- Tipo de prueba: pruebas unitarias.

## Apartado 3. Identificar las variables que se deben tener en cuenta

Las variables de entrada que se deben probar en el método `recomendarRiego()` son:

| Variable | Tipo | Descripción |
|---|---|---|
| humedad | Entero(int) | Porcentaje de humedad del suelo (0-100). |
| temperatura | Numérico(int) | Temperatura ambiente. |
| previsionLluvia | Booleano(boolean) | Indica si hay lluvia (true/false). |
| hora | Entero(int) | Horas del día desde la 0 a las 23,para determinar si está dentro de la franja de 12:00 a 16:00. |

## Apartado 4. Valores de prueba

| Parámetro | Clases de equivalencia | Valores seleccionados | nº |
|---|---|---|---|
| humedad | (-∞,0], [0,10), [10,20), [20,40], (40,60], (60,100], (100,+∞) | Clase de equivalencia: -10, 1, 15, 30, 50, 80, 150 / Valores límites: -1, 0, 9, 10, 19, 20, 39, 40, 41, 60, 61, 100, 101 / Conjetura de errores: 999 | 21 |
| temperatura | (-∞,5), [5,25], (25,+∞) | Clase de equivalencia: -4, 15, 30 / Valores límites: 4, 5, 25, 26 / Conjetura de errores: 999 | 8 |
| previsionLluvia | false, true | false, true | 2 |
| hora | (-∞,0), [0,12), [12,16), [16,23], (23,+∞) | Clase de equivalencia: -5, 1, 13, 17, 30 / Valores límites: -1, 0, 11, 12, 15, 16, 23, 24 / Conjetura de errores: 999 | 14 |

## Apartado 5. Máximo de casos (n-wise)

21 · 8 · 2 · 14 = **4.704 casos**

## Apartado 6. Each use (21 casos)

| # | humedad | temp | lluvia | hora | Esperado |
|---|---|---|---|---|---|
| 1 | 0 | -4 | F | 0 | Sin Acción |
| 2 | 1 | 4 | V | 1 | No Regar |
| 3 | 9 | 5 | F | 11 | Sin Acción |
| 4 | 10 | 15 | V | 12 | No Regar |
| 5 | 15 | 25 | F | 13 | Posponer Riego |
| 6 | 19 | 26 | V | 15 | No Regar |
| 7 | 20 | 30 | F | 16 | Riego Ligero |
| 8 | 30 | 999 | V | 17 | No Regar |
| 9 | 39 | -4 | F | 23 | Sin Acción |
| 10 | 40 | 4 | V | 0 | Sin Acción |
| 11 | 41 | 5 | F | 1 | Sin Acción |
| 12 | 50 | 15 | V | 11 | Sin Acción |
| 13 | 60 | 25 | F | 12 | Posponer Riego |
| 14 | 61 | 26 | V | 13 | Posponer Riego |
| 15 | 80 | 30 | F | 15 | Posponer Riego |
| 16 | 100 | 999 | V | 16 | Sin Acción |
| 17 | -10 | 15 | F | -5 | error |
| 18 | -1 | 15 | F | -1 | error |
| 19 | 101 | 15 | F | 24 | error |
| 20 | 150 | 15 | F | 30 | error |
| 21 | 999 | 15 | F | 999 | error |

## Apartado 7. Pairwise (294 casos)
Las dos variables con más clases de equivalencia son humedad, con 7 clases, y hora, con 5 clases, por lo que el mínimo es 7 × 5 = 35 casos. Cada fila combina una clase de humedad con una de hora. Las otras dos variables, temperatura y previsionLluvia, se alternan entre sus clases, de modo que cada una aparezca junto a varias clases de las dos variables principales.
 
- Humedad (CE): -10, 1, 15, 30, 50, 80, 150
- Hora (CE): -5, 1, 13, 17, 30
- Temperatura (CE): -4, 15, 30, con `temperatura = (i+j) mod 3`
- Lluvia: F, V, con lluvia = ((i+j) div 3) mod 2

Temperaturas: 1=-4, 2=4, 3=5, 4=15, 5=25, 6=26, 7=30, 8=999. En cada celda, el número es el índice de temperatura y la letra es la lluvia (V/F).

| # | humedad | hora | lluvia | temp | Esperado |
|---|---:|---:|:---:|---:|---|
| 1 | -10 | -5 | F | -4 | error |
| 2 | -10 | 1 | F | 15 | error |
| 3 | -10 | 13 | F | 30 | error |
| 4 | -10 | 17 | V | -4 | error |
| 5 | -10 | 30 | V | 15 | error |
| 6 | 1 | -5 | F | 15 | error |
| 7 | 1 | 1 | F | 30 | Riego Intenso |
| 8 | 1 | 13 | V | -4 | Riego Critico |
| 9 | 1 | 17 | V | 15 | No Regar |
| 10 | 1 | 30 | V | 30 | error |
| 11 | 15 | -5 | F | 30 | error |
| 12 | 15 | 1 | V | -4 | No Regar |
| 13 | 15 | 13 | V | 15 | No Regar |
| 14 | 15 | 17 | V | 30 | No Regar |
| 15 | 15 | 30 | F | -4 | error |
| 16 | 30 | -5 | V | -4 | error |
| 17 | 30 | 1 | V | 15 | No Regar |
| 18 | 30 | 13 | V | 30 | No Regar |
| 19 | 30 | 17 | F | -4 | Sin Acción |
| 20 | 30 | 30 | F | 15 | error |
| 21 | 50 | -5 | V | 15 | error |
| 22 | 50 | 1 | V | 30 | Sin Acción |
| 23 | 50 | 13 | F | -4 | Posponer Riego |
| 24 | 50 | 17 | F | 15 | Sin Acción |
| 25 | 50 | 30 | F | 30 | error |
| 26 | 80 | -5 | V | 30 | error |
| 27 | 80 | 1 | F | -4 | Drenaje de Emergencia |
| 28 | 80 | 13 | F | 15 | Posponer Riego |
| 29 | 80 | 17 | F | 30 | Sin Acción |
| 30 | 80 | 30 | V | -4 | error |
| 31 | 150 | -5 | F | -4 | error |
| 32 | 150 | 1 | F | 15 | error |
| 33 | 150 | 13 | F | 30 | error |
| 34 | 150 | 17 | V | -4 | error |
| 35 | 150 | 30 | V | 15 | error |

## Apartado 8. Cobertura de decisiones (8 casos)

### Cómo hemos obtenido los casos
 
La cobertura de decisiones exige que **cada `if` del método se evalúe a verdadero y a falso al menos una vez**. Para entenderlo tenemos que ver la estructura del código: son muchas decisiones seguidas y casi todas terminan en un `return`. Si una decisión da verdadero, el método sale y las siguientes ya no se evalúan.
Cada una de las 7 decisiones necesita su propio caso para que sea verdadero, porque ese caso sale por ahí y ya no puede hacer verdadera ninguna otra.
Hace falta un caso adicional en el que ninguna decisión se cumpla, para que todas valgan falso (el `return` final).

D1 = comprobación de error, D2 = Crítico, D3 = Drenaje, D4 = No Regar, D5 = `if (enFranja)`, D6 = Intenso, D7 = Ligero.

| # | humedad | temp | lluvia | hora | Decisión | Esperado |
|---|---|---|---|---|---|---|
| 1 | -1 | 15 | F | 1 | D1 = V | error |
| 2 | 1 | 15 | F | 13 | D2 = V | Riego Critico |
| 3 | 80 | -4 | F | 1 | D3 = V | Drenaje de Emergencia |
| 4 | 30 | 15 | V | 1 | D4 = V | No Regar |
| 5 | 50 | 15 | F | 13 | D5 = V | Posponer Riego |
| 6 | 15 | 30 | F | 1 | D6 = V | Riego Intenso |
| 7 | 30 | 30 | F | 1 | D7 = V | Riego Ligero |
| 8 | 50 | 15 | F | 1 | todas = F | Sin Acción |

## Apartado 9. MC/DC

D0 es `hora>=12 && hora<16` (da el valor de `enFranja`). ✓ marca las filas elegidas.

### D0 = A: hora≥12, B: hora<16
Elegimos 3 filas (la base `TT` y una por condición). La fila `FF` es imposible: no existe una hora que sea a la vez menor que 12 y mayor o igual que 16.

| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| F | F | F | — | ✕ |
| F | T | F | A | ✓ |
| T | F | F | B | ✓ |
| T | T | T | A, B | ✓ |

### D1 = A: hum<0, B: hum>100, C: hora<0, D: hora>23
Elegimos 4 + 1 = 5 filas: la base `FFFF` (todo falso) y las cuatro filas con un único verdadero.

| A | B | C | D | ∨ | Dominante | |
|---|---|---|---|---|---|---|
| F | F | F | F | F | A, B, C, D | ✓ |
| F | F | F | T | T | D | ✓ |
| F | F | T | F | T | C | ✓ |
| F | F | T | T | T | C, D | ✕ |
| F | T | F | F | T | B | ✓ |
| F | T | F | T | T | B, D | |
| F | T | T | F | T | B, C | |
| F | T | T | T | T | B, C, D | ✕ |
| T | F | F | F | T | A | ✓ |
| T | F | F | T | T | A, D | |
| T | F | T | F | T | A, C | |
| T | F | T | T | T | A, C, D | ✕ |
| T | T | F | F | T | A, B | ✕ |
| T | T | F | T | T | A, B, D | ✕ |
| T | T | T | F | T | A, B, C | ✕ |
| T | T | T | T | T | A, B, C, D | ✕ |

### D2 = A: hum<10, B: enFranja (A∧B)
D2, D3 y D4 tienen la misma tabla y elegimos las mismas tres filas: la base `TT` y las que cambian una sola condición. La fila `FF` es posible pero se deja en blanco, porque tiene las dos condiciones como dominantes y no aporta nada nuevo.
 
| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| T | T | T | A, B | ✓ |
| T | F | F | B | ✓ |
| F | T | F | A | ✓ |
| F | F | F | A, B | |
 
### D3 = A: hum>60, B: temp<5 (A∧B)
 
| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| T | T | T | A, B | ✓ |
| T | F | F | B | ✓ |
| F | T | F | A | ✓ |
| F | F | F | A, B | |
 
### D4 = A: hum<40, B: lluvia (A∧B)
 
| A | B | A∧B | Dominante | |
|---|---|---|---|---|
| T | T | T | A, B | ✓ |
| T | F | F | B | ✓ |
| F | T | F | A | ✓ |
| F | F | F | A, B | |

### D6 = A: hum<20, B: temp>25, C: ¬lluvia
Las filas que se diferencian de la base en una sola condición son `FTT` (A), `TFT` (B) y `TTF` (C).

| A | B | C | ∧ | Dominante | |
|---|---|---|---|---|---|
| F | F | F | F | A, B, C | |
| F | F | T | F | A, B | |
| F | T | F | F | A, C | |
| F | T | T | F | A | ✓ |
| T | F | F | F | B, C | ✕ |
| T | F | T | F | B | ✓ |
| T | T | F | F | C | ✕ |
| T | T | T | T | A, B, C | ✓ |

C no se puede probar: con hum<20 y lluvia = V, D4 ya devolvió "No Regar" antes de llegar a D6.

### D7 = A: hum≥20, B: hum≤40, C: temp>25, D: ¬lluvia
Las filas de una sola condición cambiada son `FTTT` (A), `TFTT` (B), `TTFT` (C) y `TTTF` (D).

| A | B | C | D | ∧ | Dominante | |
|---|---|---|---|---|---|---|
| F | F | F | F | F | A, B, C, D | ✕ |
| F | F | F | T | F | A, B, C | ✕ |
| F | F | T | F | F | A, B, D | ✕ |
| F | F | T | T | F | A, B | ✕ |
| F | T | F | F | F | A, C, D | ✕ |
| F | T | F | T | F | A, C | |
| F | T | T | F | F | A, D | ✕ |
| F | T | T | T | F | A | ✕ |
| T | F | F | F | F | B, C, D | |
| T | F | F | T | F | B, C | |
| T | F | T | F | F | B, D | |
| T | F | T | T | F | B | ✓ |
| T | T | F | F | F | C, D | solo con humedad = 40 |
| T | T | F | T | F | C | ✓ |
| T | T | T | F | F | D | ✓ (humedad = 40) |
| T | T | T | T | T | A, B, C, D | ✓ |

A no se puede probar: con hum<20, temp>25 y sin lluvia, D6 ya devolvió "Riego Intenso". D solo se puede probar con humedad = 40.

### Suite MC/DC consolidada (16 casos)
En total hemos elegido 24 filas (✓): D0 (3) + D1 (5) + D2 (3) + D3 (3) + D4 (3) + D6 (3) + D7 (4).
Como un mismo caso de prueba pasa por varias decisiones seguidas, puede cumplir filas de varias a la vez. Por eso las 24 filas se cubren con 16 casos.

| # | hum | temp | lluvia | hora | Esperado | Cubre |
|---|---|---|---|---|---|---|
| 1 | -1 | 15 | F | 1 | error | D1-A |
| 2 | 101 | 15 | F | 1 | error | D1-B |
| 3 | 50 | 15 | F | -1 | error | D1-C |
| 4 | 50 | 15 | F | 24 | error | D1-D |
| 5 | 1 | 15 | F | 13 | Riego Critico | D0 (T,T), D2 (T,T) |
| 6 | 1 | 15 | F | 1 | Sin Acción | D2 (T,F), D6 (T,F,T) |
| 7 | 50 | 15 | F | 13 | Posponer Riego | D2 (F,T), D5 = V |
| 8 | 80 | -4 | F | 1 | Drenaje de Emergencia | D3 (T,T) |
| 9 | 80 | 15 | F | 1 | Sin Acción | D3 (T,F) |
| 10 | 50 | -4 | F | 17 | Sin Acción | D3 (F,T), D0 (T,F) |
| 11 | 30 | 15 | V | 1 | No Regar | D4 (T,T) |
| 12 | 30 | 15 | F | 1 | Sin Acción | D4 (T,F), D7-C, D1 (F,F,F,F), D0 (F,T) |
| 13 | 15 | 30 | F | 1 | Riego Intenso | D6 (T,T,T) |
| 14 | 30 | 30 | F | 1 | Riego Ligero | D6 (F,T,T), D7 (T,T,T,T) |
| 15 | 50 | 30 | F | 1 | Sin Acción | D7-B |
| 16 | 40 | 30 | V | 1 | Sin Acción | D7-D, D4 (F,T) |

## Apartado 10. Comentarios

| Criterio | Casos |
|---|---|
| Decisiones | 8 |
| MC/DC | 16 |
| Each use | 21 |
| Pairwise | 35 |
| n-wise | 4.704 |
