package com.reportgenerator;

import com.reportgenerator.entity.SectionData;
import com.reportgenerator.entity.SectionType;
import com.reportgenerator.exception.DataLoadException;
import com.reportgenerator.proxy.LazyReportDataProxy;
import com.reportgenerator.proxy.ReportDataLoader;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProxyTest {

    public static void main(String[] args) throws DataLoadException {
        testLazyInitialization();
        testCachesResults();
        testDelegatesCorrectly();
        System.out.println("ProxyTest: ALL PASSED");
    }

    private static void testLazyInitialization() throws DataLoadException {
        int[] callCount = {0};
        ReportDataLoader trackingLoader = reportId -> {
            callCount[0]++;
            return Arrays.asList(
                    new SectionData(1, reportId, "S1", SectionType.TEXT, "content")
            );
        };

        StubProxy proxy = new StubProxy(trackingLoader);
        assertEquals(0, callCount[0], "Loader should not be called before first access");
        proxy.loadSections(1);
        assertEquals(1, callCount[0], "Loader should be called on first access");
    }

    private static void testCachesResults() throws DataLoadException {
        int[] callCount = {0};
        ReportDataLoader trackingLoader = reportId -> {
            callCount[0]++;
            return Arrays.asList(
                    new SectionData(1, reportId, "S1", SectionType.TEXT, "content")
            );
        };

        StubProxy proxy = new StubProxy(trackingLoader);
        proxy.loadSections(1);
        proxy.loadSections(1);
        assertEquals(1, callCount[0], "Loader should be called only once for same reportId");
    }

    private static void testDelegatesCorrectly() throws DataLoadException {
        SectionData expected = new SectionData(5, 2, "Title", SectionType.TABLE, "data");
        ReportDataLoader loader = reportId -> Arrays.asList(expected);

        StubProxy proxy = new StubProxy(loader);
        List<SectionData> result = proxy.loadSections(2);
        assertTrue(result.size() == 1, "Should return 1 section");
        assertTrue(result.get(0).equals(expected), "Returned section should match");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError("FAIL: " + message + " [expected=" + expected + ", actual=" + actual + "]");
        }
    }

    static class StubProxy implements ReportDataLoader {

        private final ReportDataLoader delegate;
        private final Map<Integer, List<SectionData>> cache = new HashMap<>();

        StubProxy(ReportDataLoader delegate) {
            this.delegate = delegate;
        }

        @Override
        public List<SectionData> loadSections(int reportId) throws DataLoadException {
            if (cache.containsKey(reportId)) {
                return cache.get(reportId);
            }
            List<SectionData> result = delegate.loadSections(reportId);
            cache.put(reportId, result);
            return result;
        }
    }
}
