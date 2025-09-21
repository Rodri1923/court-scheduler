# Court Reservation System (Console)

Simple Java project to manage users, clubs, courts, and reservations from the console.

## Requirements
- JDK 17 or higher
- Terminal on macOS, Linux, or Windows

## Structure
- `src/`: Java source code
- `bin/`: compiled classes (not uploaded to GitHub)
- `.gitignore`: files to ignore
- `README.es.md`: documentation in spanish
- `README.md`: documentation

## Compilation and Execution
1. Create the folder for compiled classes:
   mkdir -p bin
2. Compile all classes:
   javac -d bin src/*.java
3. Run the program:
   java -cp bin Main

## Functionality
- Create users and clubs
- Create courts associated with clubs
- Register reservations avoiding overlaps
- List reservations in the console

## Additional Notes
- The `.class` files are generated in the `bin/` folder to keep the project clean.
- Using VS Code with the Java extension is recommended to facilitate editing and compilation.
- Reservation validation ensures that overlapping bookings for the same court cannot be created.
