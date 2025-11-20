//Calvin
//03-04-2025
//Login Functionality Full Coverage - iGaming Regression Suite

package StepDefinitions;

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Properties;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import helperclass.HelperClass;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ExtentManager;
import utils.ExtentTestManager;

public class hooks {
    private static ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();
    private static int testCaseCounter = 1;

    // Define relative paths as constants
    private static final Path reportFilePath = Paths.get("test-output", "Automation_Report.html");
    private static final Path resultsFilePath = Paths.get("test-output", "test-results.properties");
    private static final String cucumberreportDirPath = String.valueOf(Paths.get("target","cucumber-reports"));
    private static final String outputresultsFilePath = String.valueOf(Paths.get("test-output", "final-results.txt"));

    static {
        // Adding a shutdown hook to run extractresultsfromextent at the end
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                extractresultsfromextent();
                generateSummaryReport(cucumberreportDirPath,outputresultsFilePath);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }

    @Before
    public void setUp(Scenario scenario) {
//        // Generate dynamic TC-ID: TC-01, TC-02, etc.
//        String tcId = String.format("IGPD-%02d", testCaseCounter++);
//        String scenarioNameWithTcId = tcId + " - " + scenario.getName();
//
//        // Start the Extent Report test with the new name
//        ExtentTestManager.setTest(ExtentManager.getInstance().createTest(scenarioNameWithTcId));
//
//        // WebDriver setup (unchanged)
//        WebDriver driver = HelperClass.getDriver();
//        webDriver.set(driver);
//        driver.manage().window().maximize();
        ExtentTestManager.setTest(ExtentManager.getInstance().createTest(scenario.getName()));

        WebDriver driver = HelperClass.getDriver();
        webDriver.set(driver);
        driver.manage().window().maximize();
    }

    @After
    public void afterScenario(Scenario scenario) {
        WebDriver driver = webDriver.get();

        if (scenario.isFailed()) {
            System.out.println("Scenario Failed!");
        } else {
            System.out.println("Scenario Passed!");
        }

        ExtentManager.getInstance().flush();
        ExtentTestManager.removeTest();

        if (driver != null) {
           // driver.quit();
            webDriver.remove();
        }
    }

    private static void extractresultsfromextent() throws IOException {
        try {
            // Load the HTML report file
            File input = reportFilePath.toFile();
            Document doc = Jsoup.parse(input, "UTF-8");

            int passCount = 0;
            int failCount = 0;

            // Calculate pass/fail counts for critical scenarios
            Elements testItems = doc.select("li.test-item");
            for (Element testItem : testItems) {
                String status = testItem.attr("status");
                if ("pass".equalsIgnoreCase(status)) {
                    passCount++;
                } else if ("fail".equalsIgnoreCase(status)) {
                    failCount++;
                }
            }

            // Extract `statusGroup` JavaScript object
            Elements scriptTags = doc.getElementsByTag("script");
            String statusGroupJson = null;

            for (Element script : scriptTags) {
                String scriptContent = script.html();
                if (scriptContent.contains("var statusGroup")) {
                    int startIndex = scriptContent.indexOf("var statusGroup = {") + "var statusGroup = ".length();
                    int endIndex = scriptContent.indexOf("};", startIndex) + 1;
                    statusGroupJson = scriptContent.substring(startIndex, endIndex);
                    break;
                }
            }

            if (statusGroupJson != null) {
                // Parse the JSON-like object into a Java Map
                Gson gson = new Gson();
                Map<String, Integer> statusGroup = gson.fromJson(statusGroupJson, new TypeToken<Map<String, Integer>>() {}.getType());

                // Extract relevant event counts
                int passEvents = statusGroup.getOrDefault("passEvents", 0);
                int infoEvents = statusGroup.getOrDefault("infoEvents", 0);
                int failEvents = statusGroup.getOrDefault("failEvents", 0);
                int skipEvents = statusGroup.getOrDefault("skipEvents", 0);

                // Calculate and print summary
                int passedTests = passEvents + infoEvents;
                int failedTests = failEvents;
                int skippedTests = skipEvents;

                System.out.println("Critical Scenario Summary:");
                System.out.println("Critical Scenario Pass Count: " + passCount);
                System.out.println("Critical Scenario Fail Count: " + failCount);

                System.out.println("\nOverall Test Summary:");
                System.out.println("Passed Tests: " + passedTests);
                System.out.println("Failed Tests: " + failedTests);
                System.out.println("Skipped Tests: " + skippedTests);

                // Save results to properties file
                Properties properties = new Properties();
                properties.setProperty("criticalScenarioPassCount", String.valueOf(passCount));
                properties.setProperty("criticalScenarioFailCount", String.valueOf(failCount));
                properties.setProperty("passedTests", String.valueOf(passedTests));
                properties.setProperty("failedTests", String.valueOf(failedTests));
                properties.setProperty("skippedTests", String.valueOf(skippedTests));

                try (FileOutputStream fos = new FileOutputStream(String.valueOf(resultsFilePath))) {
                    properties.store(fos, "Test Results");
                }

            } else {
                System.err.println("Could not find the statusGroup variable in the HTML file.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void generateSummaryReport(String directoryPath, String outputFilePath) throws IOException {
        File folder = new File(directoryPath);
        File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".json")); // Filter JSON files only

        if (listOfFiles == null || listOfFiles.length == 0) {
            // No JSON files found in the directory.
            return;
        }

        Gson gson = new Gson();

        int passed = 0;
        int failed = 0;
        int skipped = 0;
        int totalSteps = 0;
        int totalScenarios = 0;

        // Process each cucumber JSON file in the directory
        for (File jsonFile : listOfFiles) {
            System.out.println("Processing file: " + jsonFile.getName());
            JsonArray featureArray = gson.fromJson(new FileReader(jsonFile), JsonArray.class);

            // Process the JSON content
            for (JsonElement featureElement : featureArray) {
                JsonObject feature = featureElement.getAsJsonObject();
                JsonArray elements = feature.getAsJsonArray("elements");

                totalScenarios += elements.size();  // Track the total number of scenarios

                for (JsonElement scenarioElement : elements) {
                    JsonObject scenario = scenarioElement.getAsJsonObject();
                    JsonArray steps = scenario.getAsJsonArray("steps");
                    totalSteps += steps.size();  // Track the total number of steps

                    for (JsonElement stepElement : steps) {
                        JsonObject step = stepElement.getAsJsonObject();
                        String status = step.getAsJsonObject("result").get("status").getAsString();

                        // Update status counts
                        switch (status) {
                            case "passed":
                                passed++;
                                break;
                            case "failed":
                                failed++;
                                break;
                            case "skipped":
                                skipped++;
                                break;
                        }
                    }
                }
            }
        }

        // Prepare the summary
        String summary = String.format(
                "%d Scenarios (%d failed)\n%d Steps (%d failed, %d skipped, %d passed)\n",
                totalScenarios, failed, totalSteps, failed, skipped, passed
        );

        System.out.println("Summary: ");
        System.out.println(summary);

        // Write the summary to the specified output file
        try (FileWriter summaryWriter = new FileWriter(outputFilePath)) {
            summaryWriter.write(summary);
        }
    }
}
