# 2627i.32d by [Prof. Paulo Pereira](https://palbp.github.io/)
Repository for LEIC-TDS course, winter semester of 2026-2027, course section LEIC32D

## Outline
### Week 1 (07/09/2026)
* Course introduction
  * Syllabus
  * Evaluation criteria
  * Course materials
* Revision
  * Execution on the JVM
  * Memory
    * Memory areas: stack, heap and global
    * Garbage collection and memory retention
  * Objects, values and references 
    * A case for immutability: simplicity
    * Aliasing and side effects
* Demos:
  * Testing limits: StackOverflowError and OutOfMemoryError
  * Consequences of aliasing combined with mutable data types

References:
* [Immutability in Kotlin](https://kotlinlang.org/docs/coding-conventions.html#immutability)
* [Immutability we can afford, by Roman Elizarov](https://elizarov.medium.com/immutability-we-can-afford-10c0dcb8351d)
* [Video lecture - Aula 01](https://www.youtube.com/watch?v=thp4b0JEvFU&list=PLCNf6hgdTqfM&index=1) (in Portuguese)

-----------
### Week 2 (14/09/2026)
#### Part 1 - Domain model
* Principles of software design
  * Purpose and benefits of software design
  * Abstraction and encapsulation
  * Separation of concerns
    * Domain model: purpose and benefits of a domain model
    * The case against primitive obsession: the need for a domain model
* Introduction to the SOLID principles
  * SRP - Single Responsibility Principle (the S in SOLID)
* Introduction to automated testing
  * Unit testing with Kotlin's test framework
  * Test-driven development (TDD) as a human discipline
* Demos:
  * Building a domain model for the "8 Puzzle" application
* [Video lecture - Aula 02](https://youtu.be/v3uRTXBDluI) (in Portuguese)

##### Part 2 - Building a Domain Model in Kotlin
* Kotlin's [classes](https://kotlinlang.org/docs/classes.html)
  * [Primary](https://kotlinlang.org/docs/classes.html#primary-constructor) and [secondary constructors](https://kotlinlang.org/docs/classes.html#secondary-constructors)
  * [Initialization blocks](https://kotlinlang.org/docs/classes.html#initializer-blocks)
  * [Data classes](https://kotlinlang.org/docs/data-classes.html#standard-data-classes), revisited
* [Companion objects](https://kotlinlang.org/docs/classes.html#companion-objects)
* [Operator overloading](https://kotlinlang.org/docs/operator-overloading.html) in Kotlin
* Demos:
  * Building a domain model for the "8 Puzzle" application (no leakage of implementation details)
* [Video lecture - Aula 03](https://www.youtube.com/watch?v=M6KazxY6DDw&list=PLCNf6hgdTqfM&index=3)

-----------

## Week 3 (21/09/2026)
#### Part 1 - Domain model (continued)
* Principles of software design (continued)
  * Abstraction and encapsulation
  * Separation of concerns
    * Domain model: purpose and benefits of a domain model
    * The case against primitive obsession: the need for a domain model
* Testing and test-driven development (TDD) (continued)
  * Unit testing with Kotlin's test framework
  * Test-driven development (TDD) as a human discipline
* Language features for building a domain model in Kotlin
  * [Kotlin's sealed classes](https://kotlinlang.org/docs/sealed-classes.html)
  * [Extension functions](https://kotlinlang.org/docs/extensions.html#extension-functions)
  * [Kotlin's nested classes](https://kotlinlang.org/docs/nested-classes.html)
* Demos:
  * Building a domain model for the "8 Puzzle" application (continued)
* [Video lecture - Aula 04](https://www.youtube.com/watch?v=ZgjCTCERUxo&list=PLCNf6hgdTqfM&index=4) (in Portuguese)

#### Part 2 - Building a Domain Model in Kotlin (continued)
* Language features for building a domain model in Kotlin (continued)
  * [Kotlin's nested classes](https://kotlinlang.org/docs/nested-classes.html)
  * Value classes 
    * Purpose and motivation
    * Value semantics versus reference semantics
    * [Inline classes](https://kotlinlang.org/docs/inline-classes.html)
* [Video lecture - Aula 05](https://www.youtube.com/watch?v=k1gdAQctHGc&list=PLCNf6hgdTqfM&index=5) (in Portuguese)

-----------

### Week 4 (28/09/2026)
#### Part 1 - Building a UI in a console application
* Principles of software design (continued)
  * Separation of concerns, revisited
    * The case for the independence of the domain model from the user interface
* Building a user interface in a console application
  * Purpose of a user interface
  * Considerations on the testability of a user interface
* Dynamic dispatch as a means to achieve testability
* Building blocks for dynamic dispatch in Kotlin
  * [Higher-order functions](https://kotlinlang.org/docs/lambdas.html#higher-order-functions)
  * [Lambda expressions](https://kotlinlang.org/docs/lambdas.html#lambda-expressions)
  * [Anonymous functions](https://kotlinlang.org/docs/lambdas.html#anonymous-functions)
  * [Function types](https://kotlinlang.org/docs/lambdas.html#function-types)
  * [Interfaces](https://kotlinlang.org/docs/interfaces.html)
* [Video lecture - Aula 06](https://www.youtube.com/watch?v=-gjbRNmZbRU&list=PLCNf6hgdTqfM&index=6) (in Portuguese)

#### Part 2 - Building a UI in a console application (continued)
* Applying the principles of software design to the design of a console-based user interface
  * Domain modeling and user interface design as independent concerns
  * Discussion on the relevance of domain specific errors
* Using dynamic dispatch to implement the REPL (Read-Evaluate-Print Loop) pattern in a console application
  * The Command Design Pattern
  * Purpose and benefits of the command design pattern
  * Designing a command hierarchy for the "8 Puzzle" application
* [Video lecture - Aula 07](https://www.youtube.com/watch?v=kcRfAz68xW0&list=PLCNf6hgdTqfM&index=7) (in Portuguese)

-----------

### Week 5 (05/10/2026) - Practical classes for the development of the first assignment

#### National holiday on 05/10/2026 - no classes

-----------

### Week 6 (12/10/2026)

#### Part 1 - Building a UI in a console application (continued)
* Iplementing the REPL (Read-Evaluate-Print Loop) pattern in a console application (continued)
  * Implementing the command hierarchy for the "8 Puzzle" application
* Error handling in a console application
  * Purpose and benefits of error handling
  * Discussion on the relevance of domain specific errors
* Exception handling in Kotlin
  * [Kotlin's exception hierarchy](https://kotlinlang.org/docs/exceptions.html#exception-hierarchy)
  * [Kotlin's try-catch-finally expressions](https://kotlinlang.org/docs/exceptions.html#try-catch-finally-expressions)
  * [Kotlin's throw expression](https://kotlinlang.org/docs/exceptions.html#throw-expression)
* [Video lecture - Aula 08 - parte 1](https://www.youtube.com/watch?v=Ci4cfN8cIqg&list=PLCNf6hgdTqfM&index=8) (in Portuguese)
* [Video lecture - Aula 08 - parte 2](https://www.youtube.com/watch?v=3RjeAA-nnJQ&list=PLCNf6hgdTqfM&index=9) (in Portuguese)

#### Part 2 - Building a UI in a console application (continued)
* Building an automatic solver for the "8 Puzzle" application
  * Introduction to path finding algorithms
  * Application of path finding algorithms to the "8 Puzzle" application
* Automated testing, revisited
  * Code coverage
* Identity vs equivalence, revisited
  * [Equality in Kotlin](https://kotlinlang.org/docs/equality.html)
  * Canonical methods in Kotlin
  * Base class for all types in Kotlin: [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/)
* [Video lecture - Aula 09](https://www.youtube.com/watch?v=L270M2IaLhY&list=PLCNf6hgdTqfM&index=10) (in Portuguese)

-----------

### Week 7 (19/10/2026) - Practical classes for the development of the first assignment

-----------

### Week 8 (26/10/2026)

#### Part 1 - Practical class (26/10/2026)
* Practical class for the development of the first assignment

#### Part 2 - Mutability and immutability in Kotlin, revisited
* Mutable and immutable data structures
  * Implementing a MutableStack in Kotlin using a mutable list 
* Introduction to generics in Kotlin
  * Purpose and benefits of generics
  * [Kotlin's generic classes](https://kotlinlang.org/docs/generics.html#generic-classes)
  * [Kotlin's generic functions](https://kotlinlang.org/docs/generics.html#generic-functions)
* Kotlin properties, revisited
  * [Kotlin's properties](https://kotlinlang.org/docs/properties.html)
* [Video lecture - Aula 10](https://www.youtube.com/watch?v=FRZJIqdPXt0&list=PLCNf6hgdTqfM&index=11) (in Portuguese)

-----------

### Week 9 (02/11/2026)

#### Part 1 - Building a GUI with Compose for Desktop
* Continuation of the previous lecture:
  * Mutable and immutable data structures
    * Implementing a MutableStack in Kotlin using a custom linked list
    * Challenge: Implementing a MutableStack in Kotlin using a custom linked list
* Introduction to GUI programming with Compose for Desktop
  * Composable functions
    * Stateless composable functions
    * [Compose modifiers](https://developer.android.com/develop/ui/compose/modifiers)
  * Event handling in Compose for Desktop: introduction
  * [Kotlin's Compose for Desktop](https://www.jetbrains.com/lp/compose/)
* [Slides for the lecture](https://github.com/isel-leic-tds/2627i.32d/tree/main/slides)
* [Video lecture - Aula 11](https://www.youtube.com/watch?v=OKHJ1eNuL2o&list=PLCNf6hgdTqfM&index=12) (in Portuguese)
   
#### Part 2 - Building a GUI with Compose for Desktop (continued)
* Compose for Desktop: a declarative UI framework
  * Event handling in Compose for Desktop: continuation
  * Composable functions, continued
    * Layout composable functions: Column, Row, Box, etc.
    * Stateful composable functions
    * Primitives: `remember` and `mutableStateOf`
* Compose programming model: [Thinking in Compose](https://developer.android.com/develop/ui/compose/mental-model)
* Sate management in Compose for Desktop
  * [Lifecycle of a composable function](https://developer.android.com/develop/ui/compose/lifecycle)
  * [State management in Compose for Desktop](https://developer.android.com/jetpack/compose/state)
* [Slides for the lecture](https://github.com/isel-leic-tds/2627i.32d/tree/main/slides)
* [Video lecture - Aula 12](https://www.youtube.com/watch?v=jNmmDvFOrrk&list=PLCNf6hgdTqfM&index=13) (in Portuguese)

-----------

### Week 10 (09/11/2026) - Practical classes for the development of the second assignment

-----------

### Week 11 (16/11/2026) - Building a GUI with Compose for Desktop (continued)
* Applying the Compose programming model to the design of a GUI for the "8 Puzzle" application
  * Composable functions, continued
    * Layout composable functions: Column, Row, Box, etc.
    * Stateful composable functions
    * Primitives: `remember` and `mutableStateOf`
  * Event handling in Compose for Desktop: continuation
* [Video lecture - Aula 13](https://www.youtube.com/watch?v=LKX3spUFSzI&list=PLCNf6hgdTqfM&index=14) (in Portuguese)
* [Video lecture - Aula 14](https://www.youtube.com/watch?v=DX1HtvT27iU&list=PLCNf6hgdTqfM&index=15) (in Portuguese)

-----------

### Week 12 (23/11/2026)

#### Part 1 - Building a GUI with Compose for Desktop (continued)
* Applying the Compose programming model to the design of a GUI for the "8 Puzzle" application (continued)
* Design patterns for GUI programming
  * Model-View-Controller (MVC) design pattern
  * Model-View-ViewModel (MVVM) design pattern
* Applying the MVVM design pattern to the design of a GUI for the "8 Puzzle" application
* [Video lecture - Aula 15](https://www.youtube.com/watch?v=LKX3spUFSzI&list=PLCNf6hgdTqfM&index=16) (in Portuguese)

#### Part 2 - Building a GUI with Compose for Desktop (continued)
* State management (continued)
  * View state and application state
  * State hoisting
  * [State management in Compose for Desktop](https://developer.android.com/jetpack/compose/state)
  * [Lifecycle of a composable function](https://developer.android.com/develop/ui/compose/lifecycle)
* Internal and external representations
  * Storage of application state
  * Serialization and deserialization of application state
* [Video lecture - Aula 16](https://www.youtube.com/watch?v=PHbX_pWtBsc&list=PLCNf6hgdTqfM&index=17) (in Portuguese)

-----------

### Week 13 (30/11/2026)

#### Part 1 - Compose's Execution Model
* Introduction to Kotlin' concurrency model: [Kotlin's Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
  * Description of its main elements: 
    * Coroutines
    * Dispatchers
    * Funções _suspend_
    * Scopes
* Compose's execution model:
  * Execution of event handlers
  * Message loop: execution of the main thread
  * Consequences: advantages and restrictions
* [Video lecture - Aula 17](https://www.youtube.com/watch?v=UOuyMcJsRt0&list=PLCNf6hgdTqfM&index=18) (in Portuguese)

### Part 2 - Compose's Execution Model (continued)
* Performing I/O operations in a Compose application
  * The problem
  * One possible solution (we will see better solutions in the Concurrency Programming course)
  * The implementation in the "8 Puzzle" application
* [Video lecture - Aula 18]() (in Portuguese)