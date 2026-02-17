# Development Guidelines and Standards

## Code Quality Standards

### File Structure and Organization
- **Class naming**: Use PascalCase matching the problem name (e.g., `LRUCache`, `TopKFrequentElements`)
- **File organization**: One public class per file, with filename matching class name
- **Import statements**: Use `import java.util.*;` for comprehensive utility access
- **Package structure**: Default package (no explicit package declarations)

### Code Formatting and Style
- **Indentation**: 4-space indentation consistently applied
- **Bracing style**: Opening braces on same line, closing braces on new line
- **Variable naming**: camelCase for variables and methods (e.g., `originalColor`, `newRow`)
- **Method spacing**: Single blank line between methods
- **Operator spacing**: Spaces around operators (`i < n`, `a + b`)

### Documentation Standards
- **Minimal comments**: Code should be self-documenting through clear naming
- **Inline comments**: Used sparingly for complex logic explanation
- **Method documentation**: No formal JavaDoc, focus on readable method names
- **Test documentation**: Clear test case descriptions in main method

## Semantic Patterns and Implementation Standards

### Data Structure Usage Patterns
- **HashMap initialization**: `HashMap<Integer, Node> cache = new HashMap<>();`
- **Queue operations**: `Queue<int[]> q = new LinkedList<>();` for BFS implementations
- **Array initialization**: `int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};` for direction vectors
- **PriorityQueue with comparator**: `PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));`

### Algorithm Implementation Patterns
- **BFS template**: Queue-based with visited array/set, direction vectors for grid problems
- **Boundary checking**: `if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length)`
- **Early termination**: Check edge cases first (e.g., `if(originalColor == color) return image;`)
- **Two-pointer technique**: Used in linked list and array problems

### Common Code Idioms
- **HashMap frequency counting**: `map.put(n, map.getOrDefault(n, 0) + 1)`
- **Queue operations**: `q.offer()` for adding, `q.poll()` for removing
- **Array bounds validation**: Always check bounds before accessing array elements
- **Null checks**: `if(root == null) return res;` for tree problems

### Design Pattern Usage
- **Inner classes**: Used for custom data structures (e.g., `Node` class in LRUCache)
- **Doubly linked list**: Standard pattern for LRU cache implementation
- **Sentinel nodes**: Head and tail dummy nodes to simplify edge cases
- **State management**: Boolean flags for alternating behavior (e.g., zigzag traversal)

## Testing and Validation Standards

### Test Structure
- **Comprehensive testing**: 400+ test cases per problem covering edge cases
- **Systematic testing**: Organized test ranges (1-100, 101-200, etc.)
- **Edge case coverage**: Empty inputs, single elements, boundary conditions
- **Random testing**: Generated test cases for broader coverage

### Test Implementation Patterns
- **Test counter**: `int passed = 0; int total = 0;` for tracking success rate
- **Batch testing**: Loop-based test execution for efficiency
- **Result validation**: Direct comparison with expected outputs
- **Demo sections**: Visual examples showing algorithm behavior

### Error Handling
- **Graceful degradation**: Handle null inputs and edge cases
- **Bounds checking**: Prevent array index out of bounds exceptions
- **Input validation**: Check for valid parameters before processing

## Performance and Optimization Guidelines

### Time Complexity Considerations
- **Algorithm selection**: Choose optimal algorithms for given constraints
- **Early termination**: Exit loops when conditions are met
- **Efficient data structures**: Use appropriate collections for O(1) operations

### Space Complexity Optimization
- **In-place modifications**: Modify input arrays when possible
- **Auxiliary space**: Minimize additional data structure usage
- **Memory reuse**: Reuse objects and arrays where applicable

### Common Optimization Patterns
- **Visited tracking**: Use boolean arrays or modify input for space efficiency
- **Direction vectors**: Pre-compute direction arrays for grid traversal
- **Heap operations**: Use min/max heaps for top-K problems
- **Queue-based BFS**: Standard pattern for level-order traversal

## Interview-Ready Code Standards

### Code Clarity
- **Readable variable names**: `originalColor`, `newRow`, `newCol` instead of `oc`, `nr`, `nc`
- **Logical flow**: Clear sequence from input validation to result return
- **Modular design**: Break complex operations into helper methods

### Problem-Solving Approach
- **Edge case handling**: Address null inputs, empty arrays, single elements
- **Algorithm explanation**: Code structure should clearly show the approach
- **Complexity analysis**: Implicit consideration of time/space trade-offs

### Production-Ready Practices
- **Robust testing**: Extensive test coverage with systematic validation
- **Error prevention**: Proactive bounds checking and null handling
- **Clean interfaces**: Clear method signatures with appropriate return types