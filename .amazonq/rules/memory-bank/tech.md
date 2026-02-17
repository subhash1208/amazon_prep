# Technology Stack and Development Setup

## Programming Languages

### Primary Language: Java
- **Version**: Java 8+ compatible
- **Usage**: All algorithm implementations and data structure solutions
- **Rationale**: Industry standard for technical interviews, especially at Amazon

## Project Structure and Build System

### File Organization
- **Source files**: `.java` files organized by problem domain
- **Documentation**: `.txt` and `.md` files for problem lists and strategies
- **No build system**: Direct compilation and execution approach

### Development Environment
- **IDE compatibility**: Works with any Java IDE (IntelliJ IDEA, Eclipse, VS Code)
- **Compilation**: Standard `javac` compiler
- **Execution**: Direct `java` command line execution

## Dependencies and Libraries

### Standard Library Usage
- **Collections Framework**: ArrayList, HashMap, HashSet, PriorityQueue
- **Built-in data structures**: Arrays, Strings, primitive types
- **Utility classes**: Collections, Arrays utility methods

### No External Dependencies
- **Pure Java**: All implementations use only standard library
- **Interview-ready**: Code can be written and executed in any Java environment
- **Minimal setup**: No Maven, Gradle, or external JAR dependencies

## Development Commands and Workflow

### Compilation
```bash
javac ClassName.java
```

### Execution
```bash
java ClassName
```

### Testing Approach
- **Manual testing**: Each solution includes main method with test cases
- **Console output**: Results printed to standard output
- **Edge case validation**: Test cases cover boundary conditions

## Code Organization Standards

### File Naming Convention
- **Problem-based naming**: Files named after LeetCode problem titles
- **CamelCase format**: e.g., `TwoSum.java`, `ValidateBST.java`
- **Descriptive names**: Clear indication of problem being solved

### Package Structure
- **No packages**: All files in default package for simplicity
- **Directory-based organization**: Physical folder structure provides logical grouping

## Development Best Practices

### Code Style
- **Interview-optimized**: Clean, readable code suitable for whiteboard coding
- **Minimal comments**: Self-documenting code with clear variable names
- **Standard formatting**: Consistent indentation and spacing

### Problem-Solving Approach
- **Time complexity analysis**: Big O notation considerations
- **Space complexity optimization**: Memory-efficient solutions
- **Multiple approaches**: Alternative solutions when applicable

## Environment Requirements

### Minimum System Requirements
- **Java Runtime**: JRE 8 or higher
- **Memory**: Minimal heap space requirements
- **Storage**: Small footprint, under 1MB total

### Development Tools
- **Text editor**: Any editor with Java syntax highlighting
- **Command line**: Terminal access for compilation and execution
- **Version control**: Git-compatible structure