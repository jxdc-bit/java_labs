package edu.course.lab06;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoxTest {
    @Test
    public void boxWorksWithDifferentTypes() {
        Box<String> stringBox = new Box<>("Привет");
        assertEquals("Привет", stringBox.get());
        stringBox.set("Мир");
        assertEquals("Мир", stringBox.get());

        Box<Integer> intBox = new Box<>(123);
        assertEquals(123, intBox.get());

        // Пример некомпилируемой строки:
        // Box<String> errorBox = new Box<>(123);
        // Ошибка компиляции: параметр типа предотвращает попытку положить Integer в Box<String>.
    }
}
