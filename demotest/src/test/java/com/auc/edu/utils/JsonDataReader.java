package com.auc.edu.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Reads test data from a JSON file and returns a list of TestData objects.
 * Usage:
 *   List<TestData> dataList = JsonDataReader.getTestData("src/test/resources/testdata.json");
 */
public class JsonDataReader {

    private static final Logger log = LoggerUtil.getLogger(JsonDataReader.class);

    // Private constructor - utility class
    private JsonDataReader() {}

    /**
     * Reads the JSON file at the given path and returns a list of TestData objects.
     * @param filePath relative or absolute path to the JSON file
     * @return list of TestData objects
     */
    public static List<TestData> getTestData(String filePath) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            // Build absolute path to avoid working directory issues
            String projectDir  = System.getProperty("user.dir");
            String absolutePath = projectDir + "/" + filePath;

            log.info("📂 Loading test data from: {}", absolutePath);

            // Read JSON array into TestData array, then convert to List
            TestData[] dataArray = mapper.readValue(new File(absolutePath), TestData[].class);
            List<TestData> dataList = Arrays.asList(dataArray);

            log.info("✅ Loaded {} test data records", dataList.size());
            return dataList;

        } catch (IOException e) {
            log.error("❌ Failed to read test data from '{}': {}", filePath, e.getMessage());
            throw new RuntimeException("Failed to load test data: " + e.getMessage());
        }
    }
}