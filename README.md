# Head First Design Patterns — Notes & Java Implementations

Personal learning repository for **Head First Design Patterns** (Eric Freeman & Elisabeth Robson), organized chapter-wise with concise revision notes and working Java implementations.

> **Quick Revision:** See [CHEATSHEET.md](./CHEATSHEET.md) for a one-page gist of all covered patterns.

## Repository Structure

Each chapter has its own folder containing revision notes (`README.md`) and Java source files (`src/`):

```text
.
├── 01-strategy/
│   ├── README.md          # Chapter notes & key takeaways
│   └── src/               # Working Java classes
├── 02-observer/
├── ...
├── NOTES_TEMPLATE.md      # Template for chapter notes
└── README.md
```

## Chapters & Progress

| # | Chapter | Pattern(s) | Folder | Status |
|---|---------|------------|--------|--------|
| 01 | Welcome to Design Patterns | Strategy | [01-strategy](./01-strategy) | [ ] |
| 02 | Keeping your Objects in the Know | Observer | [02-observer](./02-observer) | [ ] |
| 03 | Decorating Objects | Decorator | [03-decorator](./03-decorator) | [ ] |
| 04 | Baking with OO Goodness | Factory Method, Abstract Factory | [04-factory](./04-factory) | [ ] |
| 05 | One-of-a-Kind Objects | Singleton | [05-singleton](./05-singleton) | [ ] |
| 06 | Encapsulating Invocation | Command | [06-command](./06-command) | [ ] |
| 07 | Being Adaptive | Adapter, Facade | [07-adapter-facade](./07-adapter-facade) | [ ] |
| 08 | Encapsulating Algorithms | Template Method | [08-template-method](./08-template-method) | [ ] |
| 10 | The State of Things | State | [10-state](./10-state) | [ ] |
| 11 | Controlling Object Access | Proxy | [11-proxy](./11-proxy) | [ ] |

## Core OO Design Principles (Quick Reference)

- Encapsulate what varies.
- Favor composition over inheritance.
- Program to interfaces, not implementations.
- Strive for loosely coupled designs between objects that interact.
- Classes should be open for extension, but closed for modification (Open-Closed Principle).
- Depend upon abstractions. Do not depend upon concrete classes (Dependency Inversion Principle).
- Principle of Least Knowledge: talk only to your immediate friends.
- The Hollywood Principle: don't call us, we'll call you.
- A class should have only one reason to change (Single Responsibility Principle).

## Running Java Examples

From any chapter directory (for example, `01-strategy`):

```bash
# Compile all .java files into an out/ directory
javac -d out src/*.java

# Run the main class (replace Main with your entry class)
java -cp out Main
```
