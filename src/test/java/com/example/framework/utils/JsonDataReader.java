
package com.example.framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class JsonDataReader {
    private static final String DATA_PATH = "/testdata/customers.json";

    public static Map<String,String> getCustomerById(String custId) {
        try (InputStream is = JsonDataReader.class.getResourceAsStream(DATA_PATH)) {
            ObjectMapper mapper = new ObjectMapper();
            List<Map<String,String>> data = mapper.readValue(is,
                    new TypeReference<List<Map<String,String>>>() {});
            return data.stream()
                       .filter(m -> custId.equals(m.get("CustId")))
                       .findFirst()
                       .orElseThrow(() -> new RuntimeException("CustId not found: " + custId));
        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON test data", e);
        }
    }
}
