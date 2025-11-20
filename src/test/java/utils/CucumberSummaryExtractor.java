package utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

import java.io.*;
import java.util.*;

public class CucumberSummaryExtractor {

    public static void generateSummaryReport(String directoryPath, String outputFilePath) throws IOException {
        File folder = new File(directoryPath);
        File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".json")); // Filter JSON files only

        if (listOfFiles == null || listOfFiles.length == 0) {
            //System.out.println("No JSON files found in the directory.");
            return;
        }

        Gson gson = new Gson();
        JsonArray allFeatures = new JsonArray();  // Store all feature data from all files

        int passed = 0;
        int failed = 0;
        int skipped = 0;
        int totalSteps = 0;
        int totalScenarios = 0;

        // Process each cucumber JSON file in the directory
        for (File jsonFile : listOfFiles) {
           // System.out.println("Processing file: " + jsonFile.getName());
            JsonArray featureArray = gson.fromJson(new FileReader(jsonFile), JsonArray.class);

            // Process the JSON content
            for (JsonElement featureElement : featureArray) {
                JsonObject feature = featureElement.getAsJsonObject();
                JsonArray elements = feature.getAsJsonArray("elements");

                //System.out.println("  Processing feature: " + feature.get("name").getAsString());
                totalScenarios += elements.size();
                allFeatures.add(featureElement);  // Add feature data to the merged list

                for (JsonElement scenarioElement : elements) {
                    JsonObject scenario = scenarioElement.getAsJsonObject();
                    JsonArray steps = scenario.getAsJsonArray("steps");
                    //System.out.println("    Scenario: " + scenario.get("name").getAsString());
                    totalSteps += steps.size();

                    for (JsonElement stepElement : steps) {
                        JsonObject step = stepElement.getAsJsonObject();
                        String status = step.getAsJsonObject("result").get("status").getAsString();
                        //System.out.println("      Step: " + step.get("name").getAsString() + " - Status: " + status);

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

//        System.out.println("Summary: ");
//        System.out.println(summary);

        // Write the merged results to a single cucumber.json file
        try (FileWriter writer = new FileWriter(directoryPath + "\\cucumber-merged.json")) {
            gson.toJson(allFeatures, writer);
        }

        // Write the summary to the specified output file
        try (FileWriter summaryWriter = new FileWriter(outputFilePath)) {
            summaryWriter.write(summary);
        }
    }

    public static void main(String[] args) throws IOException {
        // Specify the directory containing your cucumber JSON files
        String directoryPath = "D:\\wl_qa_script\\RitzSlots_Platform\\target\\cucumber-reports";
        String outputFilePath = "D:\\wl_qa_script\\RitzSlots_Platform\\output.txt";

        // Call the method to generate the summary report from all JSON files in the directory
        generateSummaryReport(directoryPath, outputFilePath);
    }
}
