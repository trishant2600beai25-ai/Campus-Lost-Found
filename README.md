# Campus Lost & Found Registry (Java Terminal Project)

A small console application for a campus lost-and-found desk. It stores records locally in an SQLite database, so the data is still there after the program closes.

## Features
- Add lost and found item records (description, category, date and location)
- View unclaimed items
- Search found records by name, category, details or location
- Submit a claim and add identifying information
- Staff review pending claims and approve/reject them
- Simple reports for item and claim statuses

## Requirements
- JDK 17 or newer
- Maven
- VS Code with the Java Extension Pack (recommended)

## Run in VS Code
1. Extract this ZIP folder.
2. Open the `CampusLostFoundRegistry` folder in VS Code.
3. Install the Java Extension Pack if VS Code asks.
4. Open the terminal (`Terminal > New Terminal`) in the project folder.
5. Run:

   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="com.campus.registry.Main"
   ```

   If Maven says it cannot find the `exec` goal, run this instead:

   ```bash
   mvn org.codehaus.mojo:exec-maven-plugin:3.3.0:java -Dexec.mainClass="com.campus.registry.Main"
   ```

Maven downloads the SQLite JDBC library on the first run. Internet is needed for that first download. A database file named `campus_registry.db` will be created in the project directory.

## Windows shortcut
You can also run `run.bat` from the project folder. It calls Maven and starts the console program.

## Notes for demo
- Use option 1 or 2 to add sample records.
- Option 4 searches found records.
- Option 5 lets a student submit a claim.
- Option 6 is the staff review menu. Approving a claim marks that found item as Returned.
- Option 7 displays counts grouped by item and claim status.

This is a student project prototype. The staff review option is included for demonstration and is not protected by a login.
