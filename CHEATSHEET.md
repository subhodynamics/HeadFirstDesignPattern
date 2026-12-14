# Design Patterns — One-Page Quick Revision

A quick-glance summary of all covered chapters from *Head First Design Patterns*.

---

### 01. Strategy *(Behavioral)* — [Notes & Code](./01-strategy)
- **Gist:** Define a family of algorithms, encapsulate each one, and make them interchangeable at runtime.
- **Book Mental Model:** Duck behaviors (`FlyBehavior`, `QuackBehavior`) composed into `Duck` instead of hardcoded via inheritance.
- **Reach for it when:** Multiple classes differ only in how they perform a specific behavior, or you want to swap behavior dynamically.

---

### 02. Observer *(Behavioral)* — [Notes & Code](./02-observer)
- **Gist:** Define a one-to-many dependency so when one object (Subject) changes state, all its dependents (Observers) are notified automatically.
- **Book Mental Model:** Newspaper/magazine subscription, or `WeatherData` pushing/pulling updates to multiple display boards.
- **Reach for it when:** Changes to one object need to trigger updates in an unknown or dynamic number of other objects without tight coupling.

---

### 03. Decorator *(Structural)* — [Notes & Code](./03-decorator)
- **Gist:** Attach additional responsibilities to an object dynamically by wrapping it in decorator objects that share the same interface.
- **Book Mental Model:** Starbuzz Coffee — wrapping a base `Beverage` (e.g. `Espresso`) with condiments (`Mocha`, `Whip`) that each add cost/description.
- **Reach for it when:** Subclassing would cause a class explosion for combinations of features, and you want flexible runtime composition.

---

### 04. Factory Method & Abstract Factory *(Creational)* — [Notes & Code](./04-factory)
- **Gist:**
  - **Factory Method:** Let subclasses decide which concrete class to instantiate via a creation method.
  - **Abstract Factory:** Provide an interface for creating families of related objects without specifying concrete classes.
- **Book Mental Model:** `PizzaStore` subclasses (`NYPizzaStore`, `ChicagoPizzaStore`) deciding which `Pizza` to make; `PizzaIngredientFactory` supplying regional ingredient families.
- **Reach for it when:** You want to decouple object creation from the code that uses the objects.

---

### 05. Singleton *(Creational)* — [Notes & Code](./05-singleton)
- **Gist:** Ensure a class has only one instance and provide a global point of access to it.
- **Book Mental Model:** A shared `ChocolateBoiler` or thread pool / config manager where two instances would cause conflicts.
- **Reach for it when:** Exactly one coordinated instance is needed across the system (watch out for multithreading & testability).

---

### 06. Command *(Behavioral)* — [Notes & Code](./06-command)
- **Gist:** Encapsulate a request as an object, letting you parameterize clients, queue/log requests, and support undoable operations.
- **Book Mental Model:** A programmable remote control where each button slot holds a `Command` object (`execute()` / `undo()`) without knowing what device it controls.
- **Reach for it when:** You need to decouple the sender of a request from its receiver, or need undo/redo, queuing, or macro commands.

---

### 07. Adapter & Facade *(Structural)* — [Notes & Code](./07-adapter-facade)
- **Gist:**
  - **Adapter:** Convert the interface of a class into another interface clients expect.
  - **Facade:** Provide a simplified, unified interface to a complex subsystem.
- **Book Mental Model:** AC power plug adapter (`Turkey` wrapped as `Duck`); a `HomeTheaterFacade` with a single `watchMovie()` button hiding amp, projector, lights, and screen.
- **Reach for it when:** Integrating incompatible interfaces (Adapter) or simplifying a messy multi-class subsystem (Facade).

---

### 08. Template Method *(Behavioral)* — [Notes & Code](./08-template-method)
- **Gist:** Define the skeleton of an algorithm in a base method, deferring specific steps to subclasses without changing the overall structure.
- **Book Mental Model:** `CaffeineBeverage.prepareRecipe()` — boil water, brew (subclass), pour in cup, add condiments (subclass + optional hook).
- **Reach for it when:** Multiple classes share the exact same algorithm flow with only a few varying steps.

---

### 10. State *(Behavioral)* — [Notes & Code](./10-state)
- **Gist:** Allow an object to alter its behavior when its internal state changes, appearing as if it changed its class.
- **Book Mental Model:** A `GumballMachine` delegating actions (`insertQuarter`, `turnCrank`, `dispense`) to state objects (`NoQuarterState`, `HasQuarterState`, `SoldState`, `SoldOutState`).
- **Reach for it when:** An object's behavior depends heavily on its state and you want to eliminate sprawling `if/else` or `switch` state checks.

---

### 11. Proxy *(Structural)* — [Notes & Code](./11-proxy)
- **Gist:** Provide a surrogate or placeholder for another object to control access to it.
- **Book Mental Model:** A `GumballMonitor` talking to a remote proxy (RMI), a virtual proxy loading a heavy image lazily, or a protection proxy enforcing permissions.
- **Reach for it when:** You need lazy initialization, access control, logging, or remote communication without changing the real object's interface.
