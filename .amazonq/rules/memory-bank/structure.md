# DSA Repository Structure

## Directory Organization

### Root Level Structure
```
DSA/
├── .amazonq/rules/memory-bank/     # Documentation and guidelines
├── arrays/                         # Array-based problems
├── design/                         # System design data structures
├── Graphs/                         # Graph algorithms and problems
├── stacks-and-heaps/              # Stack and heap implementations
├── trees/                         # Binary tree problems
├── AMAZON_SDE1_COMPLETE_DSA_CHECKLIST.txt  # Master problem list
└── code_red_plan.md               # Strategic learning plan
```

## Core Components and Relationships

### Domain-Specific Modules

#### Graphs Module (`/Graphs/`)
- **Core algorithms**: BFS, DFS implementations
- **Cycle detection**: Both directed and undirected graph variants
- **Topological sorting**: Course scheduling problems
- **Union-Find**: Disjoint set data structure for connectivity
- **Shortest paths**: Network delay and pathfinding algorithms
- **Island problems**: Connected component variations

#### Trees Module (`/trees/`)
- **Tree traversals**: Level-order, zigzag patterns
- **BST operations**: Validation and search algorithms
- **Tree relationships**: Lowest Common Ancestor (LCA)
- **Tree properties**: Depth, balance, and structural validation

#### Stacks and Heaps Module (`/stacks-and-heaps/`)
- **Priority queues**: Kth largest element problems
- **Heap operations**: Top K frequent elements
- **Stack applications**: Monotonic stack patterns
- **Queue variations**: Sliding window implementations

#### Design Module (`/design/`)
- **Cache systems**: LRU Cache implementation
- **Data structure design**: Custom data structures for specific use cases

#### Arrays Module (`/arrays/`)
- **Two-pointer techniques**: Two Sum variations
- **Sliding window**: Substring and subarray problems
- **Prefix sums**: Cumulative array operations

## Architectural Patterns

### Problem Organization Strategy
- **Domain separation**: Each data structure type has dedicated directory
- **Complexity progression**: Problems arranged from basic to advanced
- **Pattern grouping**: Similar algorithmic patterns grouped together

### Learning Path Architecture
- **Master checklist**: Central problem tracking and prioritization
- **Practice lists**: Domain-specific problem collections with difficulty ratings
- **Strategic planning**: Code Red plan for optimized learning sequence

### Documentation Structure
- **Comprehensive checklists**: Complete problem coverage with Amazon focus
- **Progress tracking**: Status indicators for completed vs remaining problems
- **Strategic guidance**: Phase-based approach with time estimates

## Component Relationships

### Interdependencies
- **Graph algorithms** build upon basic tree traversal concepts
- **Heap problems** often integrate with array manipulation techniques
- **Design problems** combine multiple data structure concepts
- **Stack problems** frequently appear in tree and graph contexts

### Learning Sequence Flow
1. **Foundation**: Arrays and basic data structures
2. **Core structures**: Trees and linked lists
3. **Advanced algorithms**: Graphs and dynamic programming
4. **System design**: Cache and custom data structure implementation
5. **Integration**: Complex problems combining multiple concepts