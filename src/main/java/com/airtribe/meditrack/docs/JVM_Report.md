# JVM Report

## Overview
The Java Virtual Machine (JVM) is the runtime environment that executes Java bytecode. It enables Java’s platform independence and manages memory, execution, and optimization.

---

## 1. Class Loader

The Class Loader subsystem is responsible for loading `.class` files into memory.

### Types of Class Loaders
1. **Bootstrap ClassLoader**
   - Loads core Java classes (`java.lang`, `java.util`, etc.)

2. **Extension ClassLoader**
   - Loads classes from the extension libraries.

3. **Application ClassLoader**
   - Loads classes from the application classpath.

### Process
- Loading
- Linking
  - Verification
  - Preparation
  - Resolution
- Initialization

---

## 2. Runtime Data Areas

### Heap
- Stores objects and class instances.
- Shared across threads.
- Managed by Garbage Collector.

### Stack
- Each thread has its own stack.
- Stores method calls, local variables, and references.

### Method Area
- Stores class metadata, static variables, and method data.

### PC (Program Counter) Register
- Each thread has its own PC register.
- Points to the current instruction being executed.

### Native Method Stack
- Used for native (non-Java) method execution.

---

## 3. Execution Engine

Responsible for executing bytecode.

### Components
- Interpreter
- JIT Compiler
- Garbage Collector

---

## 4. JIT Compiler vs Interpreter

| Feature | Interpreter | JIT Compiler |
|--------|------------|-------------|
| Execution | Line-by-line | Compiles to native code |
| Speed | Slower | Faster after optimization |
| Startup | Fast | Slight delay initially |
| Optimization | Minimal | High optimization |

JIT improves performance by compiling frequently used methods into native machine code.

---

## 5. Write Once, Run Anywhere (WORA)

Java code is compiled into **bytecode**, which runs on any system with a compatible JVM.

Process:
```
Java Source (.java)
      ↓
Compiler (javac)
      ↓
Bytecode (.class)
      ↓
JVM (platform-specific)
      ↓
Machine Code
```

This architecture allows Java applications to run on Windows, Linux, or macOS without modification.

---

## Conclusion
The JVM provides memory management, execution control, and performance optimization, making Java secure, portable, and efficient.
