# Core Java MiniRunner

A small task execution and reporting framework built to practise
Core Java concepts.

## Features

- Register tasks and execute them in order
- Continue executing after a task throws a RuntimeException
- Record passed and failed outcomes
- Capture failure messages and execution duration
- Generate one report for both console and file output
- Summarize passed, failed, and total tasks

## Java Concepts Practised

- Interfaces and implementations
- Classes, objects, and constructors
- Encapsulation, getters, and setters
- Lists, generics, and iteration
- Enums
- Exception handling
- StringBuilder
- File writing
- Elapsed-time measurement

## How It Works

```text
MiniRunnerApp registers tasks
        ↓
TaskRunner executes each task
        ↓
TaskResult stores each outcome
        ↓
buildReport() creates report text
        ↓
Console output + ReportWriter → task-report.txt
```

## Main Classes

| Class | Responsibility |
|---|---|
| Task | Defines the task contract |
| PrintMessageTask | Prints a message |
| PrintDateTask | Prints the current date |
| FailingTask | Demonstrates failure handling |
| TaskRunner | Registers tasks, executes them, and builds the report |
| TaskResult | Stores name, status, failure message, and duration |
| TaskStatus | Defines PASSED and FAILED |
| ReportWriter | Writes report text to a file |
| MiniRunnerApp | Starts the application |

## Requirements

JDK 21.

## Run in IntelliJ IDEA

1. Open the project.
2. Configure JDK 21.
3. Run MiniRunnerApp.main().

## Run from the Command Line

From the project root:

```bash
javac -d out src/org/learning/minirunner/*.java
java -cp out org.learning.minirunner.MiniRunnerApp
```

## Report

The application writes `task-report.txt` in its working directory.

Very fast tasks may show `0 ms` because elapsed time is converted
to whole milliseconds.

The generated report and compiled files are excluded from Git.

## Scope

This is an educational Core Java project, not a replacement for TestNG.

Tasks are registered manually and run sequentially. The runner handles
RuntimeException failures; it does not provide automatic test discovery,
parallel execution, or production-grade test-runner functionality.