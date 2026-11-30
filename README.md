# 🎲 Threes!!! — Implementación en Java (MVP)

Implementación de escritorio del clásico juego de puzles numéricos **Threes!** desarrollada en **Java** para la materia **Programación III** (Universidad Nacional de General Sarmiento). El proyecto recrea la mecánica original de deslizamiento y fusión de fichas sobre una grilla de $4 \times 4$, incorporando un sistema inteligente de sugerencia de jugadas, cronómetro de partida, cálculo progresivo de puntajes y personalización visual mediante múltiples temas.

---

## 📋 ¿Qué hace el proyecto?

El juego comienza con **9 fichas iniciales** generadas aleatoriamente (valores `1`, `2` o `3`) distribuidas en un tablero de $4 \times 4$ celdas[cite: 7, 10]. En cada turno, el jugador desplaza todas las fichas del tablero en una de las cuatro direcciones (`▲`, `▼`, `◄`, `►`) siguiendo las reglas oficiales de **Threes!**[cite: 10, 11]:

* **Fusión de bases (`1` + `2` = `3`):** Las fichas con valor `1` y `2` solo pueden combinarse entre sí para formar un `3`[cite: 7].
* **Fusión de múltiplos de 3:** A partir del `3`, las fichas solo se combinan con otra de exactamente el **mismo valor** ($3+3=6$, $6+6=12$, $12+12=24$, etc.)[cite: 7].
* **Inserción de nueva ficha:** Cada movimiento válido incorpora la ficha anticipada (`Next`) en una posición libre del borde opuesto al sentido del desplazamiento y sortea la próxima ficha a ingresar[cite: 10, 12].
* **Cálculo de puntuación progresivo:** Cada ficha múltiplo de 3 aporta puntos según la fórmula exponencial $3^{\log_2(\text{valor}/3) + 1}$ (por ejemplo: $3 \rightarrow 3\text{ pts}$, $6 \rightarrow 9\text{ pts}$, $12 \rightarrow 27\text{ pts}$, $24 \rightarrow 81\text{ pts}$)[cite: 9].
* **Condición de derrota (*Game Over*):** El sistema detecta automáticamente cuando el tablero está completo y no existen combinaciones adyacentes posibles en ninguna dirección[cite: 10].

---

## ✨ Funcionalidades implementadas

* **Mecánica completa de desplazamiento y combinación:** Desplazamiento unificado por filas y columnas (`moverArriba`, `moverAbajo`, `moverIzquierda`, `moverDerecha`) con validación de movimientos efectivos[cite: 6, 10].
* **Asistente de jugadas sugeridas (Pista automática):**
  * Escanea continuamente el tablero en busca de pares combinables horizontales y verticales[cite: 10].
  * Si el jugador permanece **10 segundos** sin realizar un movimiento, el sistema resalta mediante un parpadeo visual en blanco y negro (`Timer`) dos fichas adyacentes que pueden fusionarse[cite: 6, 13].
* **Panel de métricas en tiempo real:**
  * **Time:** Cronómetro en segundos de la partida actual[cite: 6, 12].
  * **Score:** Puntuación acumulada actualizada en cada turno[cite: 6, 9, 12].
  * **Best:** Registro del mejor puntaje obtenido durante la sesión[cite: 6, 9, 12].
  * **Next:** Vista previa con código de color de la próxima ficha que ingresará al tablero[cite: 6, 12].
* **Selector dinámico de temas visuales (`Theme`):** Permite alternar en tiempo real entre **4 paletas de colores** (`INTERFAZ1` a `INTERFAZ4` — Neón oscuro, Esmeralda dorado, Grafito carmesí y Tierra/Madera), actualizando tablero, botones, indicadores y tipografías sin reiniciar la partida[cite: 6, 11, 12, 13, 14, 15].
* **Reinicio rápido (`New Game`):** Limpia el tablero, restablece el cronómetro y genera una nueva distribución inicial de fichas[cite: 6, 10, 11].

---

## 🏗️ Arquitectura del Proyecto

La aplicación sigue el patrón arquitectónico **MVP (Model-View-Presenter)**, separando las reglas matemáticas del juego de la interfaz gráfica Swing[cite: 5, 6]:

```text
src/
├── app/
│   └── Main.java               # Punto de entrada e inyección de dependencias (Modelo, Vista, Presenter)
├── bridge/
│   └── Presenter.java          # Coordinador de eventos, temporizadores (Timer) y flujo de juego
├── model/
│   ├── Ficha.java              # Entidad ficha y reglas de validación/fusión (1+2 y múltiplos de 3)
│   ├── Tablero.java            # Matriz 4x4, lógica de desplazamiento, detección de Game Over y pistas
│   ├── Puntaje.java            # Cálculo logarítmico de puntos y persistencia del récord de sesión
│   └── Pruebas.java            # Batería de casos de prueba por consola (tablero bloqueado y combinaciones)
└── view/
    ├── VistaPrincipal.java     # Ventana principal (JFrame) y gestor de temas visuales
    ├── PanelTablero.java       # Grilla visual 4x4 y animación de parpadeo de jugadas sugeridas
    ├── PanelInformacion.java   # Indicadores superiores (Time, Score, Best, Next)
    ├── PanelBotones.java       # Controles direccionales y botón New Game
    └── Tema.java               # Enumerado cíclico de paletas visuales (INTERFAZ1 - INTERFAZ4)
```

---

## 🛠️ Tecnologías y Herramientas Utilizadas

* **Lenguaje:** Java (JDK 17+)
* **Interfaz Gráfica:** Java Swing / AWT (`JFrame`, `JPanel`, `JButton`, `JLabel`, `javax.swing.Timer`)
* **Estructuras de Datos:** Matrices bidimensionales (`Ficha[][]`), arreglos unidimensionales y `HashMap` para indexar jugadas sugeridas
* **IDE y Control de Versiones:** Eclipse IDE & Git / GitHub

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos previos
* Tener instalado **Java JDK 17** o superior.
* Contar con **Eclipse IDE** (o cualquier IDE compatible con proyectos Java estándar).

### Pasos desde Eclipse IDE
1. Clonar el repositorio:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   ```
2. En Eclipse, seleccionar **File > Import > Existing Projects into Workspace** y elegir la carpeta `threes_benitez_cabral_iturri_saravia`[cite: 16].
3. Ejecutar la clase `app.Main` con **Run As > Java Application**[cite: 5].

### Ejecución de pruebas del modelo
Para verificar los escenarios de combinaciones y bloqueo de tablero sin interfaz gráfica:
1. Abrir `model/Pruebas.java`[cite: 8].
2. Ejecutar con **Run As > Java Application** para visualizar en consola los 5 escenarios de prueba[cite: 8].

---

## 👥 Autores

* **Benítez Thomas** *(completar nombre)*[cite: 16]
* **Cabral Leonardo**[cite: 16]
* **Iturri Carlos**[cite: 16]
* **Saravia Gabriel**[cite: 16]

Trabajo Práctico N° 1 — **Programación III** — Universidad Nacional de General Sarmiento (UNGS).