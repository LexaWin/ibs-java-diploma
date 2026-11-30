package ru.ibs.diploma.processor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComputationCacheTest {
    @Test
    void repeatedRequestsForOneKeyUseCachedValue() {
        ComputationCache cache = new ComputationCache();

        assertEquals(42, cache.get("key", () -> 42));

        assertEquals(42, cache.<Integer>get("key", () -> {
            throw new AssertionError("Supplier should not be called again");
        }));
    }
}
