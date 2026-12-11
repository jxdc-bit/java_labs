package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import static org.junit.jupiter.api.Assertions.*;

public class SampleRegistryTest {

    // специальный класс для проверки коллизии (разные объекты, но одинаковый хеш)
    static class CollisionKey {
        private final String name;

        public CollisionKey(String name) {
            this.name = name;
        }

        @Override
        public int hashCode() {
            return 1; // намеренно возвращаю константу для всех ключей
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            CollisionKey that = (CollisionKey) o;
            return Objects.equals(name, that.name);
        }
    }

    @Test
    public void equalKeysFindSameValue() {
        SampleRegistry registry = new SampleRegistry();
        SampleId id1 = new SampleId("setA", 1);
        SampleId id2 = new SampleId("setA", 1); // другой экземпляр, но логически равный

        registry.addOrReplace(id1, new DataSample("data1"));
        assertNotNull(registry.get(id2)); // ищу по id2, нахожу data1
    }

    @Test
    public void replaceValueDoesNotIncreaseSize() {
        SampleRegistry registry = new SampleRegistry();
        registry.addOrReplace(new SampleId("setA", 1), new DataSample("data1"));
        registry.addOrReplace(new SampleId("setA", 1), new DataSample("data2")); // Замена

        assertEquals(1, registry.size());
        assertEquals("data2", registry.get(new SampleId("setA", 1)).getData());
    }

    @Test
    public void collisionKeepsValuesSeparated() {
        Map<CollisionKey, String> map = new HashMap<>();
        CollisionKey key1 = new CollisionKey("setA");
        CollisionKey key2 = new CollisionKey("setB");

        map.put(key1, "value1");
        map.put(key2, "value2");

        // одинаковый hashCode, но они не равны и хранятся отдельно
        assertEquals(2, map.size());
        assertEquals("value1", map.get(key1));
        assertEquals("value2", map.get(key2));
    }

    @Test
    public void equalsHandlesNullAndDifferentTypes() {
        SampleId id = new SampleId("setA", 1);
        assertFalse(id.equals(null));
        assertFalse(id.equals("Строка"));
    }

    @Test
    public void mutableKeyProblemExperiment() {
        // создаю изменяемый ключ
        class MutableKey {
            String name;
            MutableKey(String name) { this.name = name; }
            @Override public int hashCode() { return name.hashCode(); }
            @Override public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                return name.equals(((MutableKey) o).name);
            }
        }

        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("original");
        map.put(key, "data");

        // меняю поле, участвующее в hashCode
        key.name = "changed";

        // поиск не работает, потому что hashCode изменился
        assertNull(map.get(key));
    }
}