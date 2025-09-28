# Generics & Wildcards Examples Pack (Java 17, Maven)

Colección de ejemplos didácticos de **Genéricos** y **Wildcards** para segundo semestre.

## Ejecutar todo
```bash
mvn -q -DskipTests package
java -cp target/generics-examples-pack-1.0.0.jar com.eia.generics.Main
```

## Estructura
- `basics`: `Caja<T>`, `Par<K,V>`, `Triple<A,B,C>`, `Pila<T>`
- `methods`: `Utils` con `swap`, `max`, `map`, `arrayToList`, `countGreaterThan`
- `wildcards`: `Printer` (`List<?>`), `Numbers` (`? extends`, `? super`), `Copier` (PECS), `Animals` (`feedAll`, `adoptDogs`)
- `domain`: `Animal`, `Perro`, `Gato`

Incluye `Main` con una demo rápida y **tests** básicos JUnit.
