# Creational patterns

Creational design patterns describe how to create objects in a flexible way, without tying the code to how those objects are built.

## Decision tree

```text
      Need to create an object?
                 │
                 ↓
      Do you need exactly
      ONE shared instance?  ──── YES ───→  Singleton
                 │
                 NO
                 ↓
      Already have a configured
      object you want to copy?  ─ YES ───→  Prototype
                 │
                 NO
                 ↓
      Is construction complex?
      (many optional fields,
      steps or validation)  ──── YES ───→  Builder
                 │
                 NO
                 ↓
      Do you need to create
      objects without exposing
      concrete classes?  ─────── NO ────→  Just use new
                 │
                YES
                 ↓
      One product, or a family
      of related products?
                 │
          ┌──────┴───────────────┐
          ↓                      ↓
     One product             Family of
          │                  related products
          ↓                      │
     Who picks the class?        ↓
          │                  Abstract Factory
          │ 
          │
          │ 
          ├─ one method with if/switch ──→  Simple Factory
          └─ subclasses, by overriding ──→  Factory Method
```

The questions are a guide, not strict rules. Patterns also combine: a factory can be a Singleton, or can return a Builder.

## One line each

| Pattern | What it does | Example | Drawback |
| --- | --- | --- | --- |
| **Singleton** | One shared instance, one global access point | `Runtime.getRuntime()` | Hidden global state, hard to mock in tests |
| **Prototype** | Copy a configured object, then change a few fields | `new ArrayList<>(oldList)` is the same idea | Shallow vs deep copy bugs |
| **Builder** | Build one object step by step, validate in `build()` | `HttpRequest.newBuilder()` | Extra code, overkill for 2-3 fields |
| **Simple Factory** | One method picks the class (an idiom, not a GoF pattern) | `Calendar.getInstance()` | A new type means editing the `if/switch` (OCP) |
| **Factory Method** | The parent class calls `create()`, subclasses decide what | `Collection.iterator()` | A new subclass for each new product |
| **Abstract Factory** | One factory object makes a whole matching set | `AndroidFactory` → `AndroidButton` + `AndroidMenu` | Adding a new product (Checkbox) changes every factory |

## Interview traps

### 1. Builder vs Factory

- **Builder** = HOW one object is put together.
- **Factory** = WHICH class gets created.

### 2. Which factory is my `factory/` example?

- `UIFactoryCreator` = Simple Factory (`if/else` on platform)
- `UIFactory` = Abstract Factory (button + menu family)
- It has no Factory Method, even though the comment in `Main` describes one.

### 3. Which Singleton?

- **No arguments:** Bill Pugh (lazy, thread safe, no locks)
- **Needs arguments:** double-checked locking, and `volatile` is a must
- **Must survive reflection and serialization:** enum
