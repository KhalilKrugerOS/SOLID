# OCP Principle - Exercise Solution

## The Problem

The original `ResourceAllocator` class used a switch statement on `ResourceType` to allocate and free resources. This design violates the Open/Closed Principle (OCP) because adding new resource types requires modifying the existing code.

## The Solution

We refactored the code by introducing a `Resource` interface and concrete classes (`TimeSlot`, `SpaceSlot`) for each resource type. The `ResourceAllocator` now works with the `Resource` abstraction, making it open for extension but closed for modification.
