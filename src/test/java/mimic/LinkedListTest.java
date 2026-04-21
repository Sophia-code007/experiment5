package mimic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void should_return_false_when_remove_null_from_empty_list() {
        LinkedList<String> list = new LinkedList<>();
        boolean result = list.remove(null);
        assertFalse(result);
        assertEquals(0, list.size());
    }

    @Test
    void should_return_false_when_remove_null_but_list_has_no_null_element() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        boolean result = list.remove(null);
        assertFalse(result);
        assertEquals(3, list.size());
    }

    @Test
    void should_remove_first_null_element_when_remove_null() {
        LinkedList<String> list = new LinkedList<>();
        list.add(null);
        list.add("a");
        list.add(null);
        boolean result = list.remove(null);
        assertTrue(result);
        assertEquals(2, list.size());
    }

    @Test
    void should_return_false_when_remove_non_null_from_empty_list() {
        LinkedList<String> list = new LinkedList<>();
        boolean result = list.remove("test");
        assertFalse(result);
        assertEquals(0, list.size());
    }

    @Test
    void should_remove_first_matched_element_when_remove_non_null() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("a");
        boolean result = list.remove("a");
        assertTrue(result);
        assertEquals(2, list.size());
    }

    @Test
    void should_return_false_when_remove_non_null_and_no_matched_element() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        boolean result = list.remove("d");
        assertFalse(result);
        assertEquals(3, list.size());
    }
}