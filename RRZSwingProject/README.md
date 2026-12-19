# RRZSwingProject

Potrebno: bilo koji JDK 17 ili noviji (17, 21, 22, 25, 26...). Maven ne mora da bude instaliran.

## IntelliJ IDEA

1. File > Open i izaberi folder `RRZSwingProject` (ili njegov `pom.xml`).
2. Ako IntelliJ pita za JDK: File > Project Structure > Project > SDK, izaberi bilo koji JDK 17+ (ili Download JDK).
3. Pokreni `src/main/java/org/example/Main.java` (zelena strelica pored `main`).

## Komandna linija

Windows:

```
mvnw.cmd compile exec:java
```

Linux / macOS:

```
./mvnw compile exec:java
```

Ili napravi jar i pokreni ga:

```
mvnw.cmd package
java -jar target/RRZSwingProject-1.0-SNAPSHOT.jar
```

Prvo pokretanje `mvnw` skida Maven 3.9.12 i potrebne biblioteke (treba internet), posle toga koristi lokalnu kopiju.
