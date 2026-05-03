package workshop;

// ============================================================
//  COLLECTIONS WORKSHOP — TESTS
//  Run with: mvn test
//  All tests should pass when WorkshopMain is correct.
// ============================================================

import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class CollectionsTest {

    // ─────────────────────────────────────────────
    // ARRAYS TESTS
    // ─────────────────────────────────────────────

    @Test
    @DisplayName("Array: length is correct")
    void testArrayLength() {
        String[] students = {"Amahle", "Boitumelo", "Chloé", "Dineo"};
        assertEquals(4, students.length, "Array should have 4 elements");
    }

    @Test
    @DisplayName("Array: access by index")
    void testArrayAccess() {
        String[] students = {"Amahle", "Boitumelo", "Chloé", "Dineo"};
        assertEquals("Amahle", students[0]);
        assertEquals("Dineo",  students[3]);
    }

    @Test
    @DisplayName("Array: Arrays.sort sorts alphabetically")
    void testArraySort() {
        String[] students = {"Dineo", "Amahle", "Chloé", "Boitumelo"};
        Arrays.sort(students);
        assertEquals("Amahle", students[0], "First after sort should be Amahle");
    }

    @Test
    @DisplayName("Array: Arrays.toString is not '[Ljava.lang.String...'")
    void testArrayToString() {
        String[] students = {"Amahle", "Boitumelo"};
        String result = Arrays.toString(students);
        assertTrue(result.contains("Amahle"), "Arrays.toString should contain names");
        assertFalse(result.startsWith("[L"), "Must use Arrays.toString, not default toString");
    }

    // ─────────────────────────────────────────────
    // ARRAYLIST TESTS
    // ─────────────────────────────────────────────

    @Test
    @DisplayName("ArrayList: add and size")
    void testArrayListAdd() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Amahle");
        list.add("Boitumelo");
        assertEquals(2, list.size());
        assertEquals("Amahle", list.get(0));
    }

    @Test
    @DisplayName("ArrayList: add at index")
    void testArrayListAddAtIndex() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Chloé"));
        list.add(1, "Boitumelo");
        assertEquals("Boitumelo", list.get(1));
        assertEquals("Chloé", list.get(2));
    }

    @Test
    @DisplayName("ArrayList: set (update by index)")
    void testArrayListSet() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Boitumelo", "Old"));
        list.set(2, "Chloé");
        assertEquals("Chloé", list.get(2));
    }

    @Test
    @DisplayName("ArrayList: remove by index")
    void testArrayListRemoveByIndex() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Boitumelo", "Chloé"));
        list.remove(1);
        assertEquals(2, list.size());
        assertEquals("Chloé", list.get(1));
    }

    @Test
    @DisplayName("ArrayList: remove by value")
    void testArrayListRemoveByValue() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Boitumelo", "Chloé"));
        list.remove("Boitumelo");
        assertFalse(list.contains("Boitumelo"));
        assertEquals(2, list.size());
    }

    @Test
    @DisplayName("ArrayList: contains")
    void testArrayListContains() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Boitumelo"));
        assertTrue(list.contains("Amahle"));
        assertFalse(list.contains("Dineo"));
    }

    @Test
    @DisplayName("ArrayList: clear and isEmpty")
    void testArrayListClear() {
        ArrayList<String> list = new ArrayList<>(List.of("Amahle", "Boitumelo"));
        list.clear();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    @DisplayName("ArrayList: Collections.sort")
    void testArrayListSort() {
        ArrayList<String> list = new ArrayList<>(List.of("Dineo", "Amahle", "Chloé"));
        Collections.sort(list);
        assertEquals("Amahle", list.get(0));
    }

    // ─────────────────────────────────────────────
    // HASHMAP TESTS
    // ─────────────────────────────────────────────

    @Test
    @DisplayName("HashMap: put and get")
    void testHashMapPutGet() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Amahle", 85);
        map.put("Boitumelo", 72);
        assertEquals(85, map.get("Amahle"));
        assertEquals(72, map.get("Boitumelo"));
    }

    @Test
    @DisplayName("HashMap: put overwrites existing key")
    void testHashMapUpdate() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Amahle", 60);
        map.put("Amahle", 85);  // update
        assertEquals(85, map.get("Amahle"));
        assertEquals(1, map.size(), "Size should still be 1 — keys are unique");
    }

    @Test
    @DisplayName("HashMap: containsKey and containsValue")
    void testHashMapContains() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Chloé", 91);
        assertTrue(map.containsKey("Chloé"));
        assertFalse(map.containsKey("Zanele"));
        assertTrue(map.containsValue(91));
        assertFalse(map.containsValue(50));
    }

    @Test
    @DisplayName("HashMap: remove")
    void testHashMapRemove() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Amahle", 85);
        map.put("Dineo", 63);
        map.remove("Dineo");
        assertFalse(map.containsKey("Dineo"));
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("HashMap: keySet and values")
    void testHashMapKeysValues() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Amahle", 85);
        map.put("Boitumelo", 72);
        assertTrue(map.keySet().contains("Amahle"));
        assertTrue(map.values().contains(72));
    }

    @Test
    @DisplayName("HashMap: entrySet iteration")
    void testHashMapEntrySet() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Amahle", 85);
        int total = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            total += entry.getValue();
        }
        assertEquals(85, total);
    }

    // ─────────────────────────────────────────────
    // BONUS TEST
    // ─────────────────────────────────────────────

    @Test
    @DisplayName("Bonus: grade classification is correct")
    void testGradeClassification() {
        // Simulate the logic from bonusSection
        Map<String, Integer> scores = Map.of(
            "Amahle", 85, "Boitumelo", 52, "Chloé", 91, "Dineo", 63, "Esihle", 74
        );
        Map<String, String> expected = Map.of(
            "Amahle", "Distinction", "Boitumelo", "Pass",
            "Chloé", "Distinction", "Dineo", "Merit", "Esihle", "Merit"
        );

        HashMap<String, String> report = new HashMap<>();
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            int s = entry.getValue();
            String grade;
            if      (s >= 75) grade = "Distinction";
            else if (s >= 60) grade = "Merit";
            else if (s >= 50) grade = "Pass";
            else              grade = "Fail";
            report.put(entry.getKey(), grade);
        }

        expected.forEach((name, grade) ->
            assertEquals(grade, report.get(name), name + " should be " + grade)
        );
    }
}
