# Simulación de Juego por Turnos y Combate contra Criatura (Clases Abstractas, Interfaces y Polimorfismo en Java)

Este proyecto es una aplicación interactiva de consola en Java que modela un juego de rol por turnos con un equipo de héroes enfrentándose a una criatura (`Dragón`), implementando una arquitectura basada en **clases abstractas (`Personaje`)**, **interfaces (`Curable`, `RecuperarMana`)**, **herencia (`Guerrero`, `Mago`, `Arquero`)**, **composición/agregación (`Equipo`, `Batalla`)** y **polimorfismo**. Pone en práctica conceptos fundamentales de la Programación Orientada a Objetos (POO) como el encapsulamiento de atributos privados con getters y control de límites, la sobrescritura de métodos (`@Override`, incluyendo `toString()`), la validación de estados y recursos en memoria, y la interacción por menú mediante `Scanner` sin persistencia en base de datos.

---

## Clases y Estructura del Sistema

El diseño del software se organiza a través de interfaces de capacidad, una jerarquía de personajes, una clase para la criatura enemiga, componentes de gestión de equipo y batalla, y el punto de entrada interactivo:

* **`Curable` (Interfaz)**: Define el contrato para las entidades que pueden recibir curación en puntos de vida.
* **Método abstracto**: `void curar(int cantidad)`: Obliga a las clases implementadoras a definir cómo se restaura su vida.


* **`RecuperarMana` (Interfaz)**: Define el contrato específico para entidades capaces de restaurar puntos de maná.
* **Método abstracto**: `void recuperarMana(int cantidad)`: Obliga a las clases implementadoras a definir la lógica de recuperación de maná.


* **`Personaje` (Clase Abstracta)**: Implementa `Curable` y centraliza los atributos y comportamientos base de cualquier héroe del equipo.
* **Atributos privados (`private`)**: `nombre`, `vida` y `ataque`.
* **Constructor**: Inicializa `nombre`, `vida` y `ataque`.
* **Métodos operativos**:
* `getNombre()` / `getVida()` / `getAtaque()`: Getters públicos para consultar el estado encapsulado del personaje.
* `recibirDanio(int cantidad)`: Descuenta daño positivo sin permitir que `vida` baje de `0`.
* `estaVivo()`: Retorna `true` si `vida` es mayor que `0`.
* `curar(int cantidad)` (`@Override`): Suma vida si `cantidad` es positiva y el personaje está vivo (`vida` mayor que `0`), limitando el máximo a `100`.
* `abstract void atacar(Criatura objetivo)`: Método abstracto que obliga a cada clase de héroe a definir su propia forma de atacar a una criatura.
* `toString()` (`@Override`): Devuelve una representación textual con nombre, vida y ataque.




* **`Guerrero`**: Extiende de `Personaje` para modelar un combatiente cuerpo a cuerpo potenciado por fuerza.
* **Atributo privado (`private`)**: `fuerza`.
* **Constructor**: Invoca a `super(nombre, vida, ataque)` y asigna `fuerza`.
* **Sobrescritura (`@Override`)**:
* `atacar(Criatura objetivo)`: Calcula `danio = getAtaque() + fuerza`, aplica el daño al objetivo e informa el ataque con espada.
* `toString()`: Anteponiendo `"GUERRERO | "`, extiende `super.toString()` e incluye `Fuerza`.




* **`Mago`**: Extiende de `Personaje` e implementa `RecuperarMana` para modelar un lanzador de hechizos dependiente del maná.
* **Atributo privado (`private`)**: `mana`.
* **Constructor**: Invoca a `super(nombre, vida, ataque)` y asigna `mana`.
* **Sobrescritura (`@Override`)**:
* `atacar(Criatura objetivo)`: Verifica si `mana` es mayor o igual que `10`; si es así, inflige `getAtaque() + 15`, descuenta `50` de `mana` e imprime el resultado; de lo contrario, indica que no tiene suficiente maná.
* `recuperarMana(int cantidad)`: Si `mana` es menor o igual que `0`, suma `cantidad`; en caso contrario, establece `mana` en `100`.
* `toString()`: Anteponiendo `"MAGO | "`, extiende `super.toString()` e incluye `Mana`.




* **`Arquero`**: Extiende de `Personaje` para modelar un combatiente a distancia con munición limitada.
* **Atributo privado (`private`)**: `flechas`.
* **Constructor**: Invoca a `super(nombre, vida, ataque)` y asigna `flechas`.
* **Sobrescritura (`@Override`)**:
* `atacar(Criatura objetivo)`: Si `flechas` es mayor que `0`, inflige `getAtaque() + 10`, decrementa `flechas` en `1` e imprime el disparo; si no quedan flechas, informa la falta de munición.
* `toString()`: Anteponiendo `"ARQUERO | "`, extiende `super.toString()` e incluye `Flechas`.




* **`Criatura`**: Implementa `Curable` para modelar al enemigo principal del combate.
* **Atributos privados (`private`)**: `nombre` y `vida`.
* **Constructor**: Inicializa `nombre` y `vida`.
* **Métodos operativos**:
* `getNombre()` / `getVida()`: Getters públicos de nombre y vida.
* `recibirDanio(int cantidad)`: Resta daño positivo acotando la vida mínima en `0`.
* `atacar(Personaje objetivo)`: Aplica un daño fijo de `20` al personaje objetivo e informa el ataque.
* `curar(int cantidad)` (`@Override`): Incrementa la vida si `cantidad` es positiva y `vida` es mayor que `0`, con tope máximo de `100`.
* `toString()` (`@Override`): Devuelve el nombre y la vida actual de la criatura.




* **`Equipo`**: Administra la colección de personajes aliados en memoria.
* **Atributo privado (`private`)**: `ArrayList<Personaje> personajes`.
* **Métodos operativos**:
* `agregarPersonaje(Personaje personaje)`: Añade un personaje no nulo a la lista.
* `mostrarPersonajes()`: Lista los personajes numerados del `1` en adelante usando `toString()`.
* `getPersonajes()`: Devuelve una copia defensiva (`new ArrayList<>(personajes)`) de la colección interna.




* **`Batalla`**: Coordina el intercambio de ataques y contraataques entre un `Personaje` y una `Criatura`.
* **Atributo privado (`private`)**: `equipo`.
* **Constructor**: Recibe y almacena la referencia a `Equipo`.
* **Método operativo**:
* `realizarAtaque(Personaje atacante, Criatura objetivo)`: Valida que ambos existan, que el atacante esté vivo (`estaVivo()`) y que la criatura tenga vida mayor que `0`; ejecuta el ataque del personaje, muestra el estado de la criatura, realiza el contraataque de la criatura si sigue con vida e informa si alguno fue derrotado.




* **`Main`**: Punto de entrada interactivo. Crea las instancias de `Guerrero` (`Berserk`), `Mago` (`Frieren`), `Arquero` (`Condori`), `Criatura` (`Dragón`), `Equipo` y `Batalla`, y ejecuta un bucle `do-while` con `Scanner` para mostrar personajes, realizar ataques, curar personajes o a la criatura, recuperar maná del mago o salir (`7`).

---

## Reglas de Negocio y Control de Validación

* **Validación de Vida y Estado en Combate y Curación:** No se puede atacar ni curar si el objetivo o atacante está derrotado (`vida` igual o menor que `0`), y el daño o curación se acotan para evitar valores negativos o superiores a `100` en la curación estándar.
* **Consumo de Recursos por Clase:** El `Guerrero` suma su `fuerza` al ataque base; el `Mago` requiere al menos `10` de `mana` para atacar y consume `50` puntos por hechizo; el `Arquero` consume `1` flecha por disparo y no puede atacar sin munición.
* **Contraataque y Condiciones de Victoria/Derrota:** Tras un ataque válido contra la `Criatura`, esta contraataca con `20` de daño únicamente si conserva vida mayor que `0`, verificándose al final si la criatura o el personaje quedaron derrotados.

---

## Salida por Consola

Al ejecutar la clase `Main`, se inicia el menú interactivo por consola:

```text
===== JUEGO POR TURNOS =====
1. Mostrar personajes
2. Realizar ataque
3. Curar personaje
4. Mostrar criatura
5. Curar criatura
6. Recuperar mana (Mago)
7. Salir
Selecciona una opcion: 

```

Por ejemplo, al elegir la opción `1` (`Mostrar personajes`) y luego la opción `7` (`Salir`), la salida es:

```text
===== PERSONAJES =====
1. GUERRERO | Berserk | Vida: 100 | Ataque: 20 | Fuerza: 15
2. MAGO | Frieren | Vida: 100 | Ataque: 25 | Mana: 100
3. ARQUERO | Condori | Vida: 100 | Ataque: 25 | Flechas: 50

===== JUEGO POR TURNOS =====
...
Selecciona una opcion: 
7
Saliendo del juego...

```

---

## Conceptos de Programación Aplicados

* **Abstracción, Herencia y Polimorfismo:** Jerarquía `Personaje` con subclases `Guerrero`, `Mago` y `Arquero` que sobrescriben `atacar(Criatura)` y `toString()` para comportamientos especializados bajo un tipo común.
* **Interfaces y Segregación de Capacidades:** Uso de `Curable` (compartida por `Personaje` y `Criatura`) y `RecuperarMana` (específica de `Mago`) para modelar capacidades transversales y particulares.
* **Encapsulamiento, Composición y Separación de Responsabilidades:** Atributos privados con validación de límites, devolución de copia defensiva en `Equipo.getPersonajes()` y separación entre entidades de dominio, orquestación (`Batalla` y `Equipo`) e interfaz de usuario (`Main`).
*
