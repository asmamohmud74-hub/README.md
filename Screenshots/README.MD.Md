# SqlCommandBuilder Object Assignment (C# & SQL Server)

## 1. Overview
This project demonstrates how to connect a **C# Windows Forms** application to **Microsoft SQL Server** using ADO.NET and how the **`SqlCommandBuilder`** object automatically generates SQL commands to manage database records without manually writing `INSERT`, `UPDATE`, or `DELETE` queries.

---

## 2. What is the `SqlCommandBuilder` Object?
The **`SqlCommandBuilder`** is a class in the `System.Data.SqlClient` namespace that automatically generates single-table SQL commands (**`INSERT`**, **`UPDATE`**, and **`DELETE`**) to reconcile changes made to a `DataSet` or `DataTable` with the associated SQL Server database.

---

## 3. How `SqlCommandBuilder` Works
1. **Retrieve Data (`SELECT`):** A `SqlDataAdapter` executes a `SELECT` query (`SELECT ID, FullName FROM Students`) to load records into an in-memory `DataTable`.
2. **Inspect Metadata:** `SqlCommandBuilder` reads the table's schema and identifies the **Primary Key** (`ID`).
3. **Auto-Generate Commands:** Based on the `SELECT` statement, `SqlCommandBuilder` dynamically constructs:
   * `GetInsertCommand()` (`INSERT INTO [Students]...`)
   * `GetUpdateCommand()` (`UPDATE [Students] SET...`)
   * `GetDeleteCommand()` (`DELETE FROM [Students] WHERE...`)
4. **Synchronize Changes:** When the user adds, edits, or deletes rows in the `DataGridView` and clicks **Save Changes** or **Delete Row**, calling `adapter.Update(dt)` executes those generated SQL commands against the database.

---

## 4. Key Requirements & Limitations
* **Primary Key Required:** The target SQL table must contain at least one **Primary Key** or unique column so `SqlCommandBuilder` can uniquely identify rows for updates and deletions.
* **Single Table Only:** The `SELECT` query must retrieve data from a single table (complex `JOIN` queries are not supported).

---

## 5. Database Schema (SQL Server)
```sql
CREATE DATABASE TestDB;
GO

USE TestDB;
GO

CREATE TABLE Students (
    ID INT PRIMARY KEY IDENTITY(1,1),
    FullName VARCHAR(50)
);
```

---
