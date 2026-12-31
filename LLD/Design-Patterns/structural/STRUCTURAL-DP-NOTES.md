# Structural patterns

Structural design patterns describe how to combine classes and objects into larger structures while keeping them flexible and efficient.

Note:- Structure here means classes and objects act as a single unit.

## Priority order

1. Decorator
2. Facade
3. Adapter
4. Proxy
5. Composite

Know the definitions of Bridge and Flyweight.

### Bridge

The Bridge Design Pattern lets you split a class into two separate hierarchies: one for the abstraction and another for the implementation, so that they can evolve independently.

- **Example:** `Shape` (Circle, Square) holds a `Color` (Red, Blue). Without Bridge, you need a class for every combination, such as `RedCircle` and `BlueSquare`.
- **Use when:** a class has two dimensions that both keep growing.

### Flyweight

The Flyweight pattern is a structural design pattern that minimizes memory usage by sharing common state across a large number of similar objects instead of storing that state in each object individually.

- **Intrinsic state:** shared and unchanging, stored in the flyweight, such as a tree's type and texture.
- **Extrinsic state:** unique to each use, passed in from outside, such as a tree's x and y position.
- **Example:** Java's `Integer.valueOf()` reuses cached objects for -128 to 127, and the String pool shares string literals.
- **Use when:** you need a huge number of similar objects and memory is a concern.

## Decision tree

```text
      Does an existing class have
      the wrong interface?  ──── YES ───→  Adapter
                 │
                 NO
                 ↓
      Want one simple entry point
      to many classes?  ──────── YES ───→  Facade
                 │
                 NO
                 ↓
      Is it a tree, where one item
      and a group are treated
      the same?  ─────────────── YES ───→  Composite
                 │
                 NO
                 ↓
      Does the class vary in two
      independent ways?  ─────── YES ───→  Bridge
                 │
                 NO
                 ↓
      Too many similar objects
      using too much memory?  ── YES ───→  Flyweight
                 │
                 NO
                 ↓
      Want to wrap an object and
      keep the same interface?
                 │
                YES
                 │
                 │
                 ├─ to add behaviour, in layers ──→  Decorator
                 └─ to control access to it ──────→  Proxy
```

The questions are a guide, not strict rules. Patterns also combine: a facade can use adapters inside, and a decorator can wrap a composite.

## One line each

| Pattern | What it does | Example | Drawback |
| --- | --- | --- | --- |
| **Decorator** | Wrap an object to add behaviour, same interface | `new BufferedInputStream(inputStream)` | Many small classes, and wrapping order can matter |
| **Facade** | One simple entry point to many classes | `BookingFacade.bookTicket()` | Can grow into a god class |
| **Adapter** | Convert one interface into the one the client expects | `InputStreamReader` (bytes → characters) | An extra class for each adaptee |
| **Proxy** | Stand-in that controls access, same interface | Spring `@Transactional` | Extra layer, and cached data can go stale |
| **Composite** | Treat a single item and a group the same way | `File` and `Folder`, both with `getSize()` | Hard to restrict what a group can contain |
| **Bridge** | Split two varying dimensions, connect by composition | `Shape` holds a `Color` | Overkill if only one dimension varies |
| **Flyweight** | Share common data between many objects | `Integer.valueOf(100)` | Extrinsic state must be passed in each time |

## Interview traps

### 1. Decorator vs Proxy vs Adapter vs Facade

All four can wrap something, so look at the interface and the intent:

| Pattern | Interface | Intent |
| --- | --- | --- |
| **Decorator** | Same | Add behaviour |
| **Proxy** | Same | Control access |
| **Adapter** | Converted to an expected one | Make it compatible |
| **Facade** | New and simpler | Hide complexity |

### 2. Who creates the wrapped object?

- **Decorator:** the client usually passes it in, so layers can be stacked.
- **Proxy:** often creates or manages the real object itself, as in lazy loading.

### 3. Adapter vs Bridge

- **Adapter** = added later, to make existing classes work together.
- **Bridge** = designed up front, so two hierarchies can grow separately.

### 4. Decorator vs Composite

- **Decorator** = wraps ONE object and adds behaviour.
- **Composite** = holds MANY children and combines their results.

### 5. Flyweight vs Singleton

Both reuse objects, but the number of objects and the reason are different.

- **Singleton** = the whole app has exactly ONE object of the class.
- **Flyweight** = ONE object per distinct value, so the class can have several.

Example: a game draws 1,000,000 trees, but there are only 3 types (Oak, Pine, Palm).

```java
// Singleton: always the same object
GameSettings.getInstance() == GameSettings.getInstance();      // true

// Flyweight: same type gives the same object, different type gives a different one
TreeTypeFactory.get("Oak") == TreeTypeFactory.get("Oak");      // true
TreeTypeFactory.get("Oak") == TreeTypeFactory.get("Pine");     // false
```

That is 1 `GameSettings` object, and 3 `TreeType` objects shared by all 1,000,000 trees. Each tree stores only its own x, y and a reference to its `TreeType`.

| | Singleton | Flyweight |
| --- | --- | --- |
| **How many objects?** | Exactly one | One per distinct value |
| **Why?** | Only one should exist | Save memory |
| **Can it change?** | It can have mutable state | Shared state should be immutable |
| **How do you get it?** | `getInstance()` | `factory.get(key)` |
