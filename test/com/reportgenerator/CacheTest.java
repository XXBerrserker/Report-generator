package com.reportgenerator;

import com.reportgenerator.cache.ReportCache;

import java.util.Optional;

public class CacheTest {

    public static void main(String[] args) {
        testPutAndGet();
        testMissingKey();
        testInvalidate();
        testClear();
        testContains();
        System.out.println("CacheTest: ALL PASSED");
    }

    private static void testPutAndGet() {
        ReportCache cache = new ReportCache();
        cache.put("1_HTML", "<html>content</html>");
        Optional<String> result = cache.get("1_HTML");
        assertTrue(result.isPresent(), "Cache should contain inserted key");
        assertEquals("<html>content</html>", result.get());
    }

    private static void testMissingKey() {
        ReportCache cache = new ReportCache();
        Optional<String> result = cache.get("nonexistent");
        assertTrue(!result.isPresent(), "Missing key should return empty");
    }

    private static void testInvalidate() {
        ReportCache cache = new ReportCache();
        cache.put("2_PDF", "pdf content");
        cache.invalidate("2_PDF");
        assertTrue(!cache.get("2_PDF").isPresent(), "Invalidated key should be absent");
    }

    private static void testClear() {
        ReportCache cache = new ReportCache();
        cache.put("1_HTML", "a");
        cache.put("2_PDF", "b");
        cache.clear();
        assertTrue(!cache.contains("1_HTML"), "Cache should be empty after clear");
        assertTrue(!cache.contains("2_PDF"), "Cache should be empty after clear");
    }

    private static void testContains() {
        ReportCache cache = new ReportCache();
        cache.put("key", "value");
        assertTrue(cache.contains("key"), "contains should return true for existing key");
        assertTrue(!cache.contains("other"), "contains should return false for missing key");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }

    private static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("FAIL: expected=" + expected + ", actual=" + actual);
        }
    }
}
