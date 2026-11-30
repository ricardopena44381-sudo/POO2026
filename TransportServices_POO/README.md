# Transport Services System (OOP - Inheritance & Polymorphism)

Java console application implementing a transport services hierarchy using inheritance, polymorphism, encapsulation, and exception handling.

## Project Structure

- `src/domain/TransportService.java`: Abstract base class with common ID validation and polymorphic contract.
- `src/domain/Taxi.java`: Base fare + rate per km.
- `src/domain/Bus.java`: Fixed fare per passenger.
- `src/domain/Train.java`: Rate per km + fixed railway fee.
- `src/domain/Airplane.java`: Base fare + rate per kg of luggage.
- `src/domain/Boat.java`: Base fare + rate per km + fixed boarding fee.
- `src/view/Main.java`: Console menu managing a `TransportService[]` array.

## Compilation & Execution

```bash
mkdir bin
javac -d bin src/domain/*.java src/view/*.java
java -cp bin view.Main
