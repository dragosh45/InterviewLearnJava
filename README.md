# ForInterviewOrLearn

A small IntelliJ / Maven Java project used as a playground to learn and practice algorithms, data structures and common interview-style problems.

---

## Purpose

The goal of this project is to:

- **Learn and practice Java** by implementing small, focused problems.
- **Experiment with algorithms** (searching, sorting, numeric and string problems).
- **Group problems into categories** and run them via a simple console menu.
- **Play with extra topics** like queues, GUI (Swing) and basic database & Excel manipulation.

---

## Tech stack

**Languages & tools**

- Java 13 (should also work with Java 11+)
- Maven
- IntelliJ IDEA (project was created as an IntelliJ Maven project)

**Libraries**

- `org.apache.poi:poi` & `org.apache.poi:poi-ooxml` – Excel (XLSX) reading/writing in `GUIexamples.XLDocumentManipulation`
- `joda-time:joda-time` – date/time utilities in some string/date problems
- Standard Java:
  - Collections (`List`, `Set`, `Map`, etc.)
  - Streams
  - Swing / AWT for GUI
  - JDBC (`java.sql`) for a PostgreSQL example (`databaseManipulation.DatabaseSetup`)

---

## Project structure

Main packages:

- `intreviewProblems`  
  - Contains interview-style problems, currently e.g. `Solution.fizzBuzz()`.

- `stringManipulation`  
  - String-based exercises and puzzles (palindrome checks, counting vowels, time difference, window substring, etc.).

- `intManipulation`  
  - Integer & array problems (factorial, array addition, intersection, equilibrium index, etc.).

- `sortOrsearch`  
  - Classic algorithms:
    - Binary search
    - Insertion sort
    - Selection sort

- `queue`  
  - Simple queue implementation & test:
    - `QueueList`
    - `StringNode`
    - `TestQueueList`

- `GUIexamples`  
  - Swing GUI to pick an Excel file and manipulate it with Apache POI:
    - `GUI`
    - `XLDocumentManipulation`

- `databaseManipulation`  
  - Basic PostgreSQL JDBC helper (`DatabaseSetup`) with methods to create tables and execute queries.

The main entry point is:

```text
src/main/java/Main.java
```

---

## How to build & run

### 1. Using IntelliJ IDEA

1. Open IntelliJ → **Open** → select the `ForInterviewOrLearn` folder (the one containing `pom.xml`).
2. Let IntelliJ import the Maven project and download dependencies.
3. Ensure the project SDK is set to Java 13 (or compatible).
4. Open `Main.java`.
5. Right-click `Main.main()` → **Run 'Main.main()'**.

The console will ask you for:

```text
Enter category:
Enter program:
```

(Details on categories/programs are in the next section.)

---

### 2. Using command line (Maven)

From the project root (where `pom.xml` is):

```bash
mvn clean package
```

Then run the compiled application (adjust the JAR name if needed):

```bash
java -cp target/ForInterviewOrLearn-1.0-SNAPSHOT.jar Main
```

You will see the same console prompts:

```text
Enter category:
Enter program:
```

---

## Using `Main.java` (menu of problems)

`Main.java` exposes a simple **two-level menu**:

1. **Category** – which group of problems/algorithms you want.
2. **Program** – which specific problem/algorithm inside that category.

### Categories

From `Main.java`:

```text
category:
0 = interview problems (intreviewProblems)
1 = stringManipulation
2 = intManipulation
3 = sortOrsearch
4 = queue
5 = GUIexamples (used via commented code at the bottom)
```

So when the app starts:

1. **Enter the category** number.
2. **Enter the program** number (see mapping below).

---

### Category 0 – Interview problems (`intreviewProblems`)

Currently:

- **Program 1** → `intreviewProblems.Solution.fizzBuzz()`

Usage example:

- Input:
  - `category = 0`
  - `program = 1`
- Effect:
  - Runs the FizzBuzz-style problem implemented in `Solution.fizzBuzz()`.

---

### Category 1 – String problems (`stringManipulation`)

From `Main.java` comments and switch:

```text
1  = AddNumber
2  = AlphaOrder
3  = Book
4  = CountTimeDiff
5  = CountVowel
6  = DashInsert
7  = HierarchyStringUsage
8  = Kelements
9  = Max3
10 = MinTime
11 = Palindrom
12 = PalindromStar
13 = Plus
14 = RepetedLetters
15 = WindowSubstring
```

Mapping (what actually runs):

- `stringManipulation.AddNumber.addNumber()`
- `stringManipulation.AlphaOrder.alphaOrder()`
- `stringManipulation.Book.printMax()`
- `stringManipulation.CountTimeDiff.getTimeDifference()`
- `stringManipulation.CountVowel.countVowel()`
- `stringManipulation.DashInsert.dashInsert("199437368712216")` (uses a hard-coded example string in `Main`)
- `stringManipulation.HierarchyStringUsage.printHierarchy()`
- `stringManipulation.Kelements.KUniqueCharacters("2aabbacbaa")` (hard-coded sample)
- `stringManipulation.Max3.printMax3()`
- `stringManipulation.MinTime.printMinTime()`
- `stringManipulation.Palindrom.doPalindrom()`
- `stringManipulation.PalindromStar.checkPalindrom()`
- `stringManipulation.Plus.checkPlus()`
- `stringManipulation.RepetedLetters.repetedLetters()`
- `stringManipulation.WindowSubstring.showShortest()`

**How to use**

- Run `Main`.
- Enter `1` for **stringManipulation**.
- Enter one of `1–15` for a specific problem.
- Some methods use **hard-coded example inputs**; to try your own inputs, edit either `Main.java` or the corresponding class.

---

### Category 2 – Integer & array problems (`intManipulation`)

From the comments:

```text
1 = ArrayAddition
2 = Factorial
3 = IntIntersection
4 = ListFreqHashSetUsage
5 = SecondGreatLow
6 = Show68
7 = SumEquilibrium
```

Mapping in `Main`:

- `intManipulation.ArrayAddition.arrayAddition()`
- `intManipulation.Factorial.calculateFactorial(12)` (12 is hard-coded in `Main`)
- `intManipulation.IntIntersection.commonElement()`
- `stringManipulation.CountTimeDiff.getTimeDifference()` + `intManipulation.ListFreqHashSetUsage.printList()`  
  (combined demo of time diff & frequency counting)
- `intManipulation.SecondGreatLow.secondGreatLow(new int[]{73, 4, 1, 2, 3})` (example array)
- `intManipulation.Show68.showResult()`
- `intManipulation.SumEquilibrium.checkEq()`

**How to use**

- Run `Main`.
- Enter `2` for **intManipulation**.
- Enter `1–7` for the specific numeric/array exercise.

---

### Category 3 – Search & sort algorithms (`sortOrsearch`)

From the comments:

```text
1 = BinarySearch
2 = InsertionSort
3 = SelectionSort
```

Mapping in `Main`:

- `sortOrsearch.BinarySearch.binarySearch(new int[]{100, 299, 20022, 3, 0, 1, 22}, 3)`
- `sortOrsearch.InsertionSort.insertionSort(new int[]{100, 299, 20022, 3, 0, 1, 22})`
- `sortOrsearch.SelectionSort.selectionSort(new int[]{100, 299, 20022, 3, 0, 1, 22})`

**How to use**

- Run `Main`.
- Enter `3` for **sortOrsearch**.
- Enter `1`, `2` or `3` to run:
  - Binary search
  - Insertion sort
  - Selection sort  
  on a sample hard-coded array (you can change the array directly in `Main.java`).

---

### Category 4 – Queue implementation (`queue`)

Only one program is wired:

- **Program 1** → `queue.TestQueueList.testQueue()`

This exercises the custom `QueueList` and `StringNode` implementation.

**How to use**

- Run `Main`.
- Enter `4` for **queue**.
- Enter `1` for **TestQueueList**.

---

### GUI & Excel (category 5 / `GUIexamples`)

`Main.java` includes commented-out code that shows how to start the Swing GUI:

```java
/*
javax.swing.SwingUtilities.invokeLater(new Runnable() {
    public void run() {
        GUIexamples.GUI.createAndShowFrame();
    }
});
*/
```

To try the GUI:

1. Open `Main.java`.
2. Uncomment the `SwingUtilities.invokeLater` block above.
3. Run `Main` from IntelliJ.
4. The `GUIexamples.GUI` frame will open and let you choose an Excel file, which is then processed by `XLDocumentManipulation`.

> Note: this part uses Apache POI (`poi` and `poi-ooxml`), and expects a reasonable XLSX file as input.

---

### Database example (`databaseManipulation.DatabaseSetup`)

`DatabaseSetup` shows a basic PostgreSQL JDBC setup:

- Connects to `jdbc:postgresql://localhost:5432/postgres` with user `postgres` / password `postgres` (change as needed).
- Provides:
  - `createTable(String tableDesc)`
  - `execQuery(String query)`

Example usage (currently commented in `Main.java`):

```java
// databaseManipulation.DatabaseSetup db = new databaseManipulation.DatabaseSetup();
// db.createTable("table description query");
// db.execQuery("query to execute");
```

> To actually use this, you need a running PostgreSQL instance and the proper JDBC driver on the classpath.

---

## Extending the project

To add a new problem/algorithm:

1. Choose a package (`stringManipulation`, `intManipulation`, `sortOrsearch`, etc.) or create a new one.
2. Implement your logic in a new class with a **static method** (e.g. `run()`).
3. Wire it in `Main.java`:
   - Add a new `program` number in the comments.
   - Add a new `case` in the appropriate `switch (program)` for your category.

Then you can run it via:

```text
Enter category: <your category>
Enter program: <your new program number>
```

---

This `README.md` is meant to be copy-pasted directly into the project root, next to `pom.xml`.
