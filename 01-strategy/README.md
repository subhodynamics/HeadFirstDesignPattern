# Strategy

**Chapter:** Chapter 01: Welcome to Design Patterns  
**Category:** Behavioral

## TL;DR (Quick Revision)
Move changing behaviors out of a base class into small interfaces and hold them as fields. That way objects can share behaviors and swap them at runtime.

## The Problem
Putting `fly()` and `quack()` straight on `Duck` breaks as soon as some ducks don't fly or don't quack (rubber ducks, decoy ducks, model ducks). Overriding those methods in every subclass leads to duplicated code and makes it hard to tell what a duck actually does. Adding a new method to `Duck` forces unwanted behavior onto subclasses unless you override it everywhere.

## Intent & Mental Model
Separate what changes (`fly`, `quack`) from what stays the same across ducks (`swim`, `display`). Instead of inheriting a behavior, a `Duck` delegates it to a `Flybehaviour` and a `Quackbehaviour` object.

Think of a duck call used by a hunter. In this repo, `Hunter` extends `Human`, not `Duck`, yet it still reuses `Quackbehaviour` with `HumanQuack`. Because the behavior lives behind its own interface, unrelated classes can share it without sharing a parent class.

## Key Design Principles Used
- Encapsulate what varies.
- Program to an interface, not an implementation.
- Favor composition over inheritance.

## Structure & Participants
- **Interfaces:** `Flybehaviour` (`fly()`), `Quackbehaviour` (`quack()`).
- **Concrete Implementations:**
  - Fly: `FlyWithWings`, `FlyNoWay`, `FlyRocketPowered`.
  - Quack: `Quack`, `Squeak`, `MuteQuack`, `HumanQuack`.
- **Contexts:** `Duck` (subclassed by `MallardDuck` and `ModelDuck`) and `Human` (subclassed by `Hunter`).
- **Driver:** `MiniDuckSimulator`, which constructs the objects and swaps `modelDuck`'s behaviors at runtime via `setFlybehaviour` and `setQuackbehaviour`.

## When to Use
- Subclasses only differ in how they perform a specific task.
- A behavior needs to change at runtime (like upgrading `ModelDuck` to `FlyRocketPowered`).
- Unrelated classes need to reuse the same behavior (like `Human` reusing `Quackbehaviour`).

## Trade-offs & Gotchas
- More small classes and interfaces to create and navigate, which can feel noisy if a behavior only has one version.
- Subclasses still pick their default strategies in their constructors (`new FlyWithWings()`, `new Quack()`, etc.) unless you pass them in from outside.
- Adding a setter lets you swap behaviors later, but you need to make sure the field is initialized first or `performFly()` / `performQuack()` will throw a `NullPointerException`.

## Notes / Java Specifics
- All files in `01-strategy/src/` use the default package (no `package` declaration), so no `import` statements are needed between them.
- Compile everything together from the repo root with `javac -d 01-strategy/out 01-strategy/src/*.java`, then run `java -cp 01-strategy/out MiniDuckSimulator`.
- In `MiniDuckSimulator.java`, `modelDuck.setQuackbehaviour(new HumanQuack())` runs right before `human.performQuack()`, so `HumanQuack` only gets printed via `human`.
- See [MISTAKES.md](./MISTAKES.md) for the compilation errors hit while building this chapter.
