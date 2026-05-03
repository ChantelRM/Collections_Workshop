package workshop;

// ============================================================
//  JAVA COLLECTIONS WORKSHOP — LIVE SESSION (TODO VERSION)
//  Fill in the blanks together during the workshop!
//  Run with: mvn exec:java -Dexec.mainClass=workshop.WorkshopTodo
// ============================================================

import java.util.*;

public class WorkshopTodo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Java Collections Workshop — Let's Go!");
        System.out.println("========================================\n");

        arraysSection();
        arrayListSection();
        hashMapSection();
        bonusSection();
    }

    // ============================================================
    // SECTION 1: ARRAYS
    // ------------------------------------------------------------
    // - Fixed size (you decide the size when you create it)
    // - Elements are accessed by INDEX (starts at 0)
    // - Syntax:  Type[] name = new Type[size];
    // - Utility class: Arrays (gives us sort, toString, etc.)
    // ============================================================
    static void arraysSection() {
        System.out.println("--- SECTION 1: Arrays ---\n");

        // TODO 1a: Declare an array of 4 student names (String)
        // Syntax: String[] variableName = new String[size];
        String[] students = /* ??? */;

        // TODO 1b: Assign names to each index (index 0 to 3)
        students[0] = /* ??? */;
        students[1] = /* ??? */;
        students[2] = /* ??? */;
        students[3] = /* ??? */;

        // TODO 1c: Print the student at index 0 and at index 3
        System.out.println("First student: " + /* ??? */);
        System.out.println("Last student:  " + /* ??? */);

        // TODO 1d: Print the whole array using Arrays.toString()
        System.out.println("All students: " + /* ??? */);

        // TODO 1e: Print the length (number of elements) of the array
        System.out.println("Number of students: " + /* ??? */);

        // TODO 1f: Loop through the array using a for loop and print each name
        for (int i = 0; i < /* ??? */; i++) {
            System.out.println("  [" + i + "] " + /* ??? */);
        }

        // TODO 1g: Sort the array alphabetically using Arrays.sort()
        /* ??? */
        System.out.println("After sorting: " + Arrays.toString(students));

        // TODO 1h: Create an int array of marks, print it, then sort and print again
        int[] marks = /* ??? */;
        System.out.println("Marks: " + Arrays.toString(marks));
        /* sort marks */
        System.out.println("Sorted marks: " + Arrays.toString(marks));

        System.out.println();
    }

    // ============================================================
    // SECTION 2: ARRAYLIST
    // ------------------------------------------------------------
    // - Resizable (grows and shrinks automatically)
    // - Can only store OBJECTS (use Integer, not int)
    // - Syntax:  ArrayList<Type> name = new ArrayList<>();
    // - Common methods: add, get, set, remove, contains, size,
    //                   isEmpty, clear, Collections.sort()
    // ============================================================
    static void arrayListSection() {
        System.out.println("--- SECTION 2: ArrayList ---\n");

        // TODO 2a: Create an empty ArrayList of Strings called 'students'
        ArrayList<String> students = /* ??? */;

        // TODO 2b: Add 4 student names using .add()
        students.add(/* ??? */);
        students.add(/* ??? */);
        students.add(/* ??? */);
        students.add(/* ??? */);
        System.out.println("Students: " + students);

        // TODO 2c: Add a name at index 1 (shifts the rest right)
        students.add(/* index */, /* value */);
        System.out.println("After add at index 1: " + students);

        // TODO 2d: Get the student at index 0 and index 2 using .get()
        System.out.println("Student at index 0: " + /* ??? */);
        System.out.println("Student at index 2: " + /* ??? */);

        // TODO 2e: Update (replace) the student at index 2 using .set()
        students.set(/* index */, /* new value */);
        System.out.println("After update index 2: " + students);

        // TODO 2f: Remove the student at index 1 using .remove(index)
        students.remove(/* ??? */);
        System.out.println("After remove index 1: " + students);

        // TODO 2g: Remove a student by NAME using .remove(value)
        students.remove(/* name as String */);
        System.out.println("After remove by name: " + students);

        // TODO 2h: Check if "Amahle" is in the list using .contains()
        System.out.println("Contains 'Amahle'? " + /* ??? */);

        // TODO 2i: Print the size of the list using .size()
        System.out.println("Size: " + /* ??? */);

        // TODO 2j: Loop through using for-each and print each name
        for (/* ??? */ : students) {
            System.out.println("  " + /* ??? */);
        }

        // TODO 2k: Sort the list using Collections.sort()
        /* ??? */
        System.out.println("Sorted: " + students);

        // TODO 2l: Clear the list and check if it's empty
        students./* ??? */();
        System.out.println("After clear, is empty? " + students./* ??? */());

        System.out.println();
    }

    // ============================================================
    // SECTION 3: HASHMAP
    // ------------------------------------------------------------
    // - Stores KEY → VALUE pairs (like a dictionary or lookup table)
    // - Keys are UNIQUE — putting the same key again overwrites it
    // - Syntax:  HashMap<KeyType, ValueType> name = new HashMap<>();
    // - Common methods: put, get, remove, containsKey, containsValue,
    //                   keySet, values, entrySet, size, isEmpty
    // ============================================================
    static void hashMapSection() {
        System.out.println("--- SECTION 3: HashMap ---\n");

        // TODO 3a: Create a HashMap that maps student name (String) → mark (Integer)
        HashMap<String, Integer> marks = /* ??? */;

        // TODO 3b: Add 4 student/mark pairs using .put(key, value)
        marks.put(/* ??? */, /* ??? */);
        marks.put(/* ??? */, /* ??? */);
        marks.put(/* ??? */, /* ??? */);
        marks.put(/* ??? */, /* ??? */);
        System.out.println("Marks: " + marks);

        // TODO 3c: Retrieve and print a mark using .get(key)
        System.out.println("Amahle's mark: " + /* ??? */);

        // TODO 3d: Update Boitumelo's mark to 78 (just .put() again)
        marks.put(/* ??? */, /* ??? */);
        System.out.println("Updated Boitumelo's mark: " + marks.get("Boitumelo"));

        // TODO 3e: Check if "Chloé" is a key using .containsKey()
        System.out.println("Has 'Chloé'? " + /* ??? */);

        // TODO 3f: Check if mark 91 exists as a value using .containsValue()
        System.out.println("Has mark 91? " + /* ??? */);

        // TODO 3g: Remove "Dineo" from the map using .remove(key)
        marks./* ??? */("Dineo");
        System.out.println("After remove 'Dineo': " + marks);

        // TODO 3h: Print all keys using .keySet()
        System.out.println("All students: " + /* ??? */);

        // TODO 3i: Print all values using .values()
        System.out.println("All marks: " + /* ??? */);

        // TODO 3j: Loop through all entries using .entrySet()
        System.out.println("Looping with entrySet:");
        for (Map.Entry<String, Integer> entry : marks./* ??? */()) {
            System.out.println("  " + entry./* ??? */() + " → " + entry./* ??? */());
        }

        // TODO 3k: Print the size and whether the map is empty
        System.out.println("Number of entries: " + /* ??? */);
        System.out.println("Is empty? " + /* ??? */);

        System.out.println();
    }

    // ============================================================
    // SECTION 4: BONUS — Combining Collections
    // ------------------------------------------------------------
    // We have two ArrayLists (names + scores) and want to build a
    // HashMap<String, String> that maps each name to a grade letter.
    // ============================================================
    static void bonusSection() {
        System.out.println("--- SECTION 4: Bonus — Grade Report ---\n");

        // These are given — don't change them
        ArrayList<String>  names  = new ArrayList<>(List.of("Amahle", "Boitumelo", "Chloé", "Dineo", "Esihle"));
        ArrayList<Integer> scores = new ArrayList<>(List.of(85, 52, 91, 63, 74));

        // TODO 4a: Create a HashMap<String, String> called 'report'
        HashMap<String, String> report = /* ??? */;

        // TODO 4b: Loop through the lists, calculate a grade, and put it in the map
        // Grade rules:  >= 75 → "Distinction"
        //               >= 60 → "Merit"
        //               >= 50 → "Pass"
        //               below → "Fail"
        for (int i = 0; i < names.size(); i++) {
            int score = scores.get(i);
            String grade;

            if (/* score >= ??? */) {
                grade = "Distinction";
            } else if (/* ??? */) {
                grade = "Merit";
            } else if (/* ??? */) {
                grade = "Pass";
            } else {
                grade = "Fail";
            }

            // TODO: put the name and grade into the report map
            report.put(/* ??? */, /* ??? */);
        }

        // TODO 4c: Loop through the report and print each entry
        System.out.println("Grade Report:");
        for (Map.Entry<String, String> entry : report.entrySet()) {
            System.out.println("  " + /* ??? */ + ": " + /* ??? */);
        }

        System.out.println();
    }
}
