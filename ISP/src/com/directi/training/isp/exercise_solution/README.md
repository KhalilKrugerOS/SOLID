# ISP Principle - Exercise Solution

## The Problem

In the exercise, we observe two types of doors—TimedDoor and SensingDoor—both implementing the same Door interface. While these doors share common operations such as opening and closing, each relies on a distinct mechanism: the TimedDoor closes automatically after a set period, whereas the SensingDoor closes only when no person is nearby. The original interface declares both mechanisms as methods, forcing each class to implement methods that may not be relevant to its behavior. This design violates the Interface Segregation Principle, as classes are required to depend on methods they do not actually use.

## How ISP is Applied
Each door class only implements the interface(s) relevant to its behavior, avoiding unnecessary methods and respecting the ISP principle.

## UML Diagram
See `solution.puml` for a visual representation of the design.
