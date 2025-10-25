#!/bin/bash

echo "Compiling Java files..."
javac -cp "src:lib/*" src/model/*.java src/algorithm/*.java src/io/*.java src/runner/*.java

echo "Running Prim's Algorithm on multiple graphs..."
java -cp "src:lib/*" runner.MainRunner input_example.json

echo "Done!"