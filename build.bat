@echo off
echo Compiling project...

:: Create bin directory if it doesn't exist
mkdir bin 2>nul

:: Compile all Java files
javac -d bin -cp "lib/mysql-connector-j-8.0.33/mysql-connector-j-8.0.33.jar;src" src/dao/*.java src/model/*.java src/service/*.java src/test/*.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Running test...
    java -cp "lib/mysql-connector-j-8.0.33/mysql-connector-j-8.0.33.jar;bin" test.DatabaseTest
) else (
    echo Compilation failed!
)