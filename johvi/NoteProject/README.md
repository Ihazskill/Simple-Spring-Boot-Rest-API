# Notes CLI Tool v1
 _   _       _              _____           _         _ 
| \ | | ___ | |_ ___  ___  |_   _|__   ___ | | __   _/ |
|  \| |/ _ \| __/ _ \/ __|   | |/ _ \ / _ \| | \ \ / / |
| |\  | (_) | ||  __/\__ \   | | (_) | (_) | |  \ V /| |
|_| \_|\___/ \__\___||___/   |_|\___/ \___/|_|   \_/ |_|

## Overview
A command-line application to manage short, single-line notes within named collections. Notes are persisted in separate text files per collection.

## Features
- Create/load collections
- List notes with numbering
- Add new notes
- Delete notes by number
- Persist notes between sessions
- Show help message

## Prerequisites
- Java 11 or higher

## Installation
- Save `NotesCLI.java` in your project directory.

# Compile
javac -d . NotesCLI.java

# Run with a collection name
java sprint.NotesCLI packing_list