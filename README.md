# MovieRater

## Overview

MovieRater is a Java command-line application developed using SQLite and JDBC.

The application manages movie viewing data and performs SQL-based analysis.

## Technologies

- Java
- SQLite
- JDBC
- SQL

## Project Features
1. Add user
2. Show viewing habits
3. Update movie title
4. Delete viewing habit
5. Calculate mean age
6. Count users watching a movie
7. Calculate total watched minutes
8. Count users watching multiple movies
9. Add Email column

## Compile

### Mac / Linux

```bash

rm -rf out

find src -name "*.java" | xargs javac -cp "lib/*" -d out

```

### Windows (Command Prompt)

```cmd

if exist out rmdir /s /q out

for /r src %f in (*.java) do (

    javac -cp "lib/*" -d out "%f"

)

```

### Windows (PowerShell)

```powershell

Remove-Item out -Recurse -Force -ErrorAction Ignore

Get-ChildItem src -Recurse -Filter *.java |

ForEach-Object {

    javac -cp "lib/*" -d out $_.FullName

}

```

## Run

### Mac / Linux

```bash

java -cp "out:lib/*" Main

```

### Windows

```cmd

java -cp "out;lib/*" Main

```

## Notes

- SQL is used for calculations and aggregation.

- SQLite is accessed through JDBC.

- Data is automatically imported from the CSV dataset.