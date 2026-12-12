# CST 261 – Data Structures Explorer

## 1. Application Purpose

Data Structures Explorer is a Java application designed to demonstrate how different algorithms and data structures organize, search, sort, and process the same dataset.

Through an interactive menu, users can select a demonstration and observe the data being used, how it is organized, the steps of an operation, and the final result.

The purpose of this project is to help users understand how different algorithms and data structures work and what happens to data when they are applied.

## 2. Dataset Description

The application uses one fixed dataset containing **10 vehicle records**.

Each vehicle record contains:

- Vehicle ID
- Vehicle name
- Brand
- Price

The dataset includes vehicles from Honda, Toyota, Tesla, and Ford.

All demonstrations use the same original dataset. The original dataset is preserved, and operations that modify or rearrange records use temporary copies whenever necessary.

## 3. Algorithms and Data Structures Demonstrated

### Searching Algorithms

- **Linear Search:** Examines records one at a time until the target is found or the search is complete.
- **Binary Search:** Searches for a vehicle using its ID. It uses a temporary copy sorted by the search field and demonstrates how the search space is reduced by half.

### Sorting Algorithms

- **Bubble Sort:** Compares adjacent records and swaps them when necessary.
- **Quick Sort:** Uses a pivot to partition records into smaller sections.
- **Merge Sort:** Divides records into smaller sections and merges them back in sorted order.

### Linear Data Structures

- **ArrayList:** Stores vehicle records and demonstrates traversal.
- **Linked List:** Organizes records into nodes connected through links.
- **Queue:** Demonstrates First-In, First-Out (FIFO) processing using enqueue and dequeue operations.
- **Stack:** Demonstrates Last-In, First-Out (LIFO) processing using push and pop operations.

### Advanced Data Structures

- **Hash Table:** Stores vehicle records using vehicle IDs as keys and demonstrates hashing, collision handling, and lookup.
- **Binary Search Tree (BST):** Organizes vehicle IDs into a tree structure and demonstrates insertion, searching, and in-order traversal.
- **Graph:** Represents each vehicle as a vertex. Vehicles belonging to the same brand are connected by edges. The application displays the connections using adjacency lists and allows users to view a vehicle's neighbors.
- **Heap (Optional):** Demonstrates a minimum heap organized by vehicle price, with the lowest-priced vehicle at the root.

Each demonstration shows the data being used, its organization, an operation, and the resulting output.

## 4. How to Run the Program

### Requirements

- Java Development Kit (JDK) 17 or later
- Visual Studio Code
- Extension Pack for Java
- Apache Maven

### Running with Maven

1. Clone or download the project from the GitHub repository.
2. Open the project folder containing `pom.xml` in Visual Studio Code.
3. Open the terminal in the project root directory.
4. Compile the project using:

   ```bash
   mvn clean compile
   ```

5. Run the application using:

   ```bash
   java -cp target/classes Main
   ```

6. Follow the menu options to explore the algorithms and data structures.

## 5. GitHub Repository

[Data Structures Explorer – GitHub Repository](https://github.com/joshuajuarez2005-max/DataStructure-Final-Project.git)