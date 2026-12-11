package edu.course.lab04;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
public class BookTest {
    @Test
    public void equalBooksHaveSameHashCodeAndAreEqual() {
        Book book1 = new Book("123", "Война и мир");
        Book book2 = new Book("123", "Совсем другое название");

        assertEquals(book1, book2); // они равны, т.к. ISBN одинаковый
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    public void differentBooksAreNotEqual() {
        Book book1 = new Book("123", "Книга 1");
        Book book2 = new Book("456", "Книга 2");

        assertNotEquals(book1, book2);
    }

    @Test
    public void hashMapFindsValueByDifferentInstanceWithSameIsbn() {
        Map<Book, String> map = new HashMap<>();
        Book book1 = new Book("123", "Книга 1");
        map.put(book1, "Полка А");

        // создаю новый объект с тем же ISBN и ищу по нему
        Book book2 = new Book("123", "Книга 1");
        assertEquals("Полка А", map.get(book2)); // Должно найтись!
    }
}
