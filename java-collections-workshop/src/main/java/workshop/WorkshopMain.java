package workshop;

// ============================================================
//  JAVA COLLECTIONS WORKSHOP — COMPLETED REFERENCE VERSION
//  Use this to check your answers or to study before the
//  session. Run with: mvn exec:java
// ============================================================

import java.util.*;

public class WorkshopMain {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  Java Collections Workshop — Reference");
        System.out.println("========================================\n");

        arraysSection();
        arrayListSection();
        hashMapSection();
        bonusSection();
    }

    // ============================================================
    // SECTION 1: ARRAYS
    // ------------------------------------------------------------
    // An array holds a FIXED number of elements of the same type.
    // Once created, the size cannot change.
    // Syntax: Type[] name = new Type[size];
    // ============================================================
    static void arraysSection() {
        System.out.println("--- SECTION 1: Arrays ---\n");

        // 1a. Declare and initialise an array of student names (size 4)
        String[] students = new String[4];

        // 1b. Assign values to each position (index starts at 0)
        students[0] = "Amahle";
        students[1] = "Boitumelo";
        students[2] = "Chloé";
        students[3] = "Dineo";

        // Shorthand — declare and fill at the same time:
        // String[] students = {"Amahle", "Boitumelo", "Chloé", "Dineo"};

        // 1c. Access a single element by index
        System.out.println("First student: " + students[0]);   // Amahle
        System.out.println("Last student:  " + students[3]);   // Dineo

        // 1d. Print the whole array (Arrays.toString converts it to readable text)
        System.out.println("All students: " + Arrays.toString(students));

        // 1e. Find the length of the array
        System.out.println("Number of students: " + students.length);

        // 1f. Loop through the array
        System.out.println("Looping through students:");
        for (int i = 0; i < students.length; i++) {
            System.out.println("  [" + i + "] " + students[i]);
        }

        // 1g. Sort the array alphabetically
        Arrays.sort(students);
        System.out.println("After sorting: " + Arrays.toString(students));

        // 1h. An array of marks (ints)
        int[] marks = {72, 55, 88, 63};
        System.out.println("Marks: " + Arrays.toString(marks));
        Arrays.sort(marks);
        System.out.println("Sorted marks: " + Arrays.toString(marks));

        System.out.println();
    }

    // ============================================================
    // SECTION 2: ARRAYLIST
    // ------------------------------------------------------------
    // ArrayList is like an array but RESIZABLE — you can add and
    // remove elements freely.
    // Import:  import java.util.ArrayList;
    // Syntax:  ArrayList<Type> name = new ArrayList<>();
    // ============================================================
    static void arrayListSection() {
        System.out.println("--- SECTION 2: ArrayList ---\n");

        // 2a. Create an ArrayList of student names
        ArrayList<String> students = new ArrayList<>();

        // 2b. Add elements using .add()
        students.add("Amahle");
        students.add("Boitumelo");
        students.add("Chloé");
        students.add("Dineo");
        System.out.println("Students: " + students);

        // 2c. Add at a specific index — shifts existing elements right
        students.add(1, "Buhle");
        System.out.println("After add at index 1: " + students);

        // 2d. Get an element by index using .get()
        System.out.println("Student at index 0: " + students.get(0));
        System.out.println("Student at index 2: " + students.get(2));

        // 2e. Update / replace an element using .set(index, value)
        students.set(2, "Cleo");
        System.out.println("After update index 2: " + students);

        // 2f. Remove by index using .remove(index)
        students.remove(1);
        System.out.println("After remove index 1: " + students);

        // 2g. Remove by value using .remove(Object)
        students.remove("Dineo");
        System.out.println("After remove 'Dineo': " + students);

        // 2h. Check if a value exists using .contains()
        System.out.println("Contains 'Amahle'? " + students.contains("Amahle"));
        System.out.println("Contains 'Dineo'?  " + students.contains("Dineo"));

        // 2i. Get the size using .size()
        System.out.println("Size: " + students.size());

        // 2j. Loop through with for-each
        System.out.println("Looping with for-each:");
        for (String name : students) {
            System.out.println("  " + name);
        }

        // 2k. Sort the list
        Collections.sort(students);
        System.out.println("Sorted: " + students);

        // 2l. Clear the list
        students.clear();
        System.out.println("After clear, is empty? " + students.isEmpty());

        System.out.println();
    }

    // ============================================================
    // SECTION 3: HASHMAP
    // ------------------------------------------------------------
    // HashMap stores KEY → VALUE pairs. Like a dictionary.
    // Keys are unique — adding the same key overwrites the value.
    // Import:  import java.util.HashMap;
    // Syntax:  HashMap<KeyType, ValueType> name = new HashMap<>();
    // ============================================================
    static void hashMapSection() {
        System.out.println("--- SECTION 3: HashMap ---\n");

        // 3a. Create a HashMap — student name → mark
        HashMap<String, Integer> marks = new HashMap<>();

        // 3b. Add entries using .put(key, value)
        marks.put("Amahle", 85);
        marks.put("Boitumelo", 72);
        marks.put("Chloé", 91);
        marks.put("Dineo", 63);
        System.out.println("Marks: " + marks);

        // 3c. Retrieve a value using .get(key)
        System.out.println("Amahle's mark: " + marks.get("Amahle"));
        System.out.println("Dineo's mark:  " + marks.get("Dineo"));

        // 3d. Update a value — just .put() with the same key
        marks.put("Boitumelo", 78);    // overwrites the old value
        System.out.println("After update Boitumelo: " + marks.get("Boitumelo"));

        // 3e. Check if a key exists using .containsKey()
        System.out.println("Has 'Chloé'?  " + marks.containsKey("Chloé"));
        System.out.println("Has 'Zanele'? " + marks.containsKey("Zanele"));

        // 3f. Check if a value exists using .containsValue()
        System.out.println("Has mark 91? " + marks.containsValue(91));

        // 3g. Remove an entry using .remove(key)
        marks.remove("Dineo");
        System.out.println("After remove 'Dineo': " + marks);

        // 3h. Get all keys using .keySet()
        System.out.println("All students: " + marks.keySet());

        // 3i. Get all values using .values()
        System.out.println("All marks: " + marks.values());

        // 3j. Loop through key-value pairs using .entrySet()
        System.out.println("Looping with entrySet:");
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println("  " + entry.getKey() + " → " + entry.getValue());
        }

        // 3k. Size and isEmpty
        System.out.println("Number of entries: " + marks.size());
        System.out.println("Is empty? " + marks.isEmpty());

        System.out.println();
    }

    // ============================================================
    // SECTION 4: BONUS — Real-world use case
    // ------------------------------------------------------------
    // Combining collections: store students in an ArrayList, then
    // build a report using a HashMap to count grade buckets.
    // ============================================================
    static void bonusSection() {
        System.out.println("--- SECTION 4: Bonus — Grade Report ---\n");

        // Student names and marks stored separately (parallel lists)
        ArrayList<String> names  = new ArrayList<>(List.of("Amahle", "Boitumelo", "Chloé", "Dineo", "Esihle"));
        ArrayList<Integer> scores = new ArrayList<>(List.of(85, 52, 91, 63, 74));

        // Build a HashMap of name → grade letter
        HashMap<String, String> report = new HashMap<>();

        for (int i = 0; i < names.size(); i++) {
            int score = scores.get(i);
            String grade;

            if (score >= 75) {
                grade = "Distinction";
            } else if (score >= 60) {
                grade = "Merit";
            } else if (score >= 50) {
                grade = "Pass";
            } else {
                grade = "Fail";
            }

            report.put(names.get(i), grade);
        }

        System.out.println("Grade Report:");
        for (Map.Entry<String, String> entry : report.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println();
    }
}
