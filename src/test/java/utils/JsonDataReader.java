package utils;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

public class JsonDataReader {

    private static final String CONFIG_PATH = "src/test/resources/Config/TenantConfig.json";

    public static JSONObject loadTestData() throws IOException, JSONException {
        String content = new String(Files.readAllBytes(Paths.get(CONFIG_PATH)), StandardCharsets.UTF_8);
        return new JSONObject(new JSONTokener(content)); // Correct way to parse JSON
    }

}
