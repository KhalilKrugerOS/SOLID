# DIP Principle - Exercise Solution

## The Problem

In the original approach, the client (`EncodingModuleClient`) directly depends on the concrete implementation of the encoding module. This creates strong coupling and makes the system less flexible and harder to maintain or extend.

## The Solution

By introducing an interface (`EncodingModuleInterface`) and having the encoding module implement it, the client now depends on an abstraction rather than a concrete class. This follows the Dependency Inversion Principle (DIP), making the codebase more modular, testable, and extensible.

- See `old_approach.puml` for the original design.
- See `new_approach.puml` for the improved, DIP-compliant design.

## How to Run

Compile and run `EncodingModuleClient.java` to see the new approach in action.
