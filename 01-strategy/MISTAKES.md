# Strategy Pattern (01-strategy) Mistakes Log

Issues hit while writing and compiling the Strategy pattern example in `01-strategy/src`, with the cause and fix for each.

## 1. Referencing classes that didn't exist yet

`MallardDuck.java` called `new FlyWithWings()` and `new Quack()` before `FlyWithWings.java` and `Quack.java` existed in `01-strategy/src`, so `javac` failed to compile `MallardDuck`.

## 2. Writing `import package ...;` in `Duck.java`

Added these lines to `Duck.java`:

```java
import package Flybehaviour;
import package Quackbehaviour;
```

Two issues:
- `package` is a reserved keyword and cannot appear in an `import` statement (causing `error: <identifier> expected`).
- No `import` is needed when classes live in the same package. None of the files in `01-strategy/src` declare a `package`, so they are all in the default package and can reference each other directly.

## 3. Compiling one file from the repo root without `-sourcepath`

Running this from the repo root:

```sh
javac -d 01-strategy/out 01-strategy/src/Duck.java
```

caused `cannot find symbol` errors for `Flybehaviour` and `Quackbehaviour`. When given only one file path, `javac` searches the current working directory (the repo root) for referenced classes, not `01-strategy/src`.

Either compile all `.java` files together:

```sh
javac -d 01-strategy/out 01-strategy/src/*.java
```

or pass `-sourcepath`:

```sh
javac -sourcepath 01-strategy/src -d 01-strategy/out 01-strategy/src/Duck.java
```

## 4. Calling `display()` on a `Duck` reference when `Duck` didn't declare it

In `MiniDuckSimulator.java`, `mallard` and `modelDuck` were declared as `Duck`:

```java
Duck mallard = new MallardDuck();
mallard.display();
```

Java checks method calls at compile time against the variable's declared type (`Duck`), even though the runtime object is a `MallardDuck`. Because `Duck.java` did not declare `display()`, compilation failed. Adding `public abstract void display();` to `Duck` fixed it and kept all `Duck` subclasses usable polymorphically.
