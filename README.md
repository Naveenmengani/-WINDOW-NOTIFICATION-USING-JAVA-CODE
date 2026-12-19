# Java desktop reminder

[![Build and tests](https://github.com/Naveenmengani/java-desktop-notification/actions/workflows/checks.yml/badge.svg?branch=main)](https://github.com/Naveenmengani/java-desktop-notification/actions/workflows/checks.yml)

A small Swing application that displays a timed study reminder in the corner of the desktop.
Dismiss the message manually or let it close after ten seconds. It runs offline.
In a headless environment the message prints to the console.

![Swing reminder with a custom study message and a Dismiss button](docs/reminder.png)

## Run with JDK 21

```sh
mkdir -p out
javac -d out src/Main.java test/Checks.java
java -ea -cp out Checks
java -cp out Main "Review your Spring Boot notes"
```

The UI runs on the Swing event dispatch thread. A one-shot timer disposes of the dialog.
The tests cover the default and custom messages. A [window test](test/WindowCheck.java) opens the dialog on a virtual display and checks that it closes automatically.

### Console output on a headless machine

```text
Review your Spring Boot notes
```

Built as a Java learning project with AI assistance.

## Verified builds

GitHub Actions compiles the application and runs the [checks](test/Checks.java). Run the extracted JAR with `java -jar study-reminder.jar` on Java 21. Open the [latest successful main run](https://github.com/Naveenmengani/java-desktop-notification/actions/workflows/checks.yml?query=branch%3Amain+is%3Asuccess) while signed in to GitHub. Build downloads expire after seven days.
