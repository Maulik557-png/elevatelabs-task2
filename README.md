# Student Record Management System (Java Console Application)

A **console-based Student Record Management System** written in **Java**.  
This program allows users to **add, view, update, and delete student records** with robust input validation and error handling. It also supports **batch operations** for ID ranges.

---

## Features

- **Add Student**: Input ID, name, and marks (0–100)  
- **View Students**: 
  - View all records  
  - View by specific ID  
  - View by ID range (e.g., `001-020`)  
- **Update Student**: Update name and marks for a specific student  
- **Delete Student**: 
  - Delete a single student by ID  
  - Delete multiple students by ID range  
- **Input Validation**:
  - Ensures student ID is unique and non-empty  
  - Names can only contain alphabets and spaces  
  - Marks must be numeric and between 0–100  
  - Handles invalid or malformed inputs gracefully  
- **User-Friendly Interface**:
  - Menu-driven CLI  
  - Confirmation prompts before updating or deleting records  
  - Delay and "Press Enter to continue" prompt for smooth UX  

---

## Project Structure

```
StudentRecordSystem/
|- StudentRecordSystem.java   # Main program
|- README.md                  # Project documentation
```

---

## How to Run

1. **Clone or download** the project.
2. Open a terminal and navigate to the project folder.
3. Compile the program:
   ```bash
   javac StudentRecordSystem.java
   java StudentRecordSystem
   ```

---

## Example Usage

```bash
<<< Student Record Management System >>>
1. Add Student to the Records
2. Display All the Students
3. Update Student Records
4. Delete Student's Record By ID
5. Delete Batch Students By ID Range
6. Display Students in ID Range
7. Exit
Enter your choice: 1

--- Add Student ---
Enter Student ID: 001
Enter Name: Alice
Enter Marks (0-100): 95
Student added successfully!

Press Enter to continue...
```

**Batch Delete Example:**
```bash
Enter ID range to delete (e.g., 001-020): 001-005
The following students will be deleted:
ID: 001 | Name: Alice | Marks: 95.00
...
Are you sure you want to delete all these students? (yes/no): yes
Deleted 5 student(s) in range 001-005.
Press Enter to continue...
```

**View by ID Range Example:**
```bash
Enter ID range to view (e.g., 001-020): 002-010
--- Students in Range 002-010 ---
ID: 002 | Name: Bob | Marks: 88.00
ID: 003 | Name: Carol | Marks: 92.50
...
Press Enter to continue...
```

---

## Error Handling Examples

- Duplicate Student ID:

```bash
A student with this ID already exists!
Press Enter to continue...
```

- Invalid Marks:

```bash
Marks must be between 0 and 100.
Press Enter to continue...
```

- Invalid Name:

```bash
Invalid name! Only alphabets and spaces allowed.
Press Enter to continue...
```

- Student Not Found:

```bash
Student with given ID not found.
Press Enter to continue...
```
