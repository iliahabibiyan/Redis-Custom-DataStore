# Custom Redis-like In-Memory DataStore (Java)

A high-performance, in-memory Key-Value DataStore implemented in pure Java without relying on standard library collections (`java.util.*`). This project demonstrates low-level data structure design, thread-safe memory management algorithms, self-balancing trees, and graph traversal algorithms.

---

## 🚀 Key Features

- **Zero Standard Collections:** Every data structure (HashMap, LinkedList, Queue, AVL Tree, Graph) is built completely from scratch.
- **Lazy Expiration:** Efficient Key-Value Expiry mechanism (TTL/EXPIRE) using Unix timestamp checks.
- **Multi-Type Storage:** Supports Strings, Lists, Sorted Sets, and Graphs within a unified data store.
- **Self-Balancing AVL Tree:** Achieves $O(\log N)$ logarithmic time complexity for ranking operations (`ZRANK`, `ZADD`).
- **Graph Traversal:** Built-in unweighted/weighted adjacency graph with Breadth-First Search (BFS) path connectivity verification.

---

## 🛠️ Architecture & Data Structures Implemented

| Data Structure | Underlying Implementation | Purpose / Commands |
| :--- | :--- | :--- |
| **CustomHashMap** | Array of Bucket Nodes + Chaining | Core KV storage, $O(1)$ average lookup, dynamic rehashing |
| **CustomList** | Doubly Linked List (`ListNode`) | List operations (`LPUSH`, `RPUSH`, `LPOP`, `RPOP`, `LRANGE`) |
| **CustomAVLTree** | Height-Balanced Binary Search Tree | Score sorting, range queries, $O(\log N)$ rank calculation |
| **CustomSortedSet**| Combined `CustomHashMap` + `CustomAVLTree` | Member lookup in $O(1)$ + Score ranking in $O(\log N)$ |
| **CustomGraph** | Adjacency List + Custom BFS Queue | Network modeling (`GCREATE`, `GADDNODE`, `GADDEDGE`, `GCONNECTED`) |

---

## 💻 Command Reference

### Basic Commands
- `SET <key> <value>`: Store a string value.
- `GET <key>`: Retrieve string value.
- `DEL <key>`: Remove a key from store.

### Expiration Commands
- `EXPIRE <key> <seconds>`: Set a time-to-live for a key.
- `TTL <key>`: Get remaining time-to-live in seconds.

### List Commands
- `LPUSH <key> <value>`: Prepend element to list.
- `RPUSH <key> <value>`: Append element to list.
- `LPOP <key>`: Remove and return first element.
- `RPOP <key>`: Remove and return last element.
- `LRANGE <key> <start> <end>`: Retrieve elements within specified index bounds.

### SortedSet Commands
- `ZADD <key> <score> <member>`: Add member with integer score or update existing score.
- `ZREM <key> <member>`: Remove member from set.
- `ZSCORE <key> <member>`: Get member score.
- `ZRANK <key> <member>`: Get 0-based rank based on ascending score order.

### Graph Commands
- `GCREATE <graph_name>`: Initialize a new graph.
- `GADDNODE <graph_name> <node>`: Add vertex to graph.
- `GADDEDGE <graph_name> <src> <dest> <weight>`: Add undirected edge with weight.
- `GCONNECTED <graph_name> <src> <dest>`: Check reachability via BFS (returns 1 or 0).

---

## ⚙️ How to Build and Run

1. **Clone the repository:**
```bash
   git clone https://github.com/YOUR_USERNAME/Redis-Custom-DataStore.git
   cd Redis-Custom-DataStore
```
2. **Compile source files:**
```bash
    javac -d bin src/*.java
```
3. **Run application:**
```bash
   java -cp bin Main
```

## Author: 
Ilia Habibiyan - Computer Engineering Student at Amirkabir University of Technology (AUT)