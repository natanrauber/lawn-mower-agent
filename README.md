# Lawn Mower Agent

Random lawn mower agent made using Java.

The mower starts on a random lawn and cuts the grass by moving to adjacent
cells (including diagonally) until all the grass is cut. Obstacles ("ants")
are placed randomly on the lawn.

## Requirements

- Java 8 or later (a JDK, with `javac` and `java` on your `PATH`)
- Windows: the screen is cleared with `cmd /c cls`, so the animation only
  works as intended on Windows.

## Build

```sh
javac -d out src/mower/*.java
```

## Run

```sh
java -cp out mower.Main
```

The entry point is `mower.Main`. It currently starts a 15x15 lawn with 15
ants, hardcoded in `src/mower/Main.java`. If ants cover more than 30% of the
inner lawn, the program prints an error to stderr and exits with code 1.
