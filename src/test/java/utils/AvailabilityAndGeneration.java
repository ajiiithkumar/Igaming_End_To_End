package utils;

import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class AvailabilityAndGeneration {

    //Unique mobile numbers Header Declarations
    private static Set<String> usedNumbers = new HashSet<>();
    private static Random random = new Random();
    private static final String[] prefixes = {"6", "7", "8", "9"};

    //unique email Header declarations
    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz1234567890"; // Allowed characters
    private static final String[] DOMAINS = {"gmail", "testmail", "yahoo", "hmail"}; // Random domains
    private static final String[] TLD = {".com", ".net", ".org", ".in"}; // Top-level domains
    private static Set<String> emailSet = new HashSet<>();

    //Document No Generator

    private static final int MAX_NUMBER = 9999999; // 7 digits max
    private static final String ALPHABETS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final Set<String> generatedIdentifiers = new HashSet<>();

    //Username Generator

    private static final Random user = new Random();
    private static final String LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";


    //Unique Mobile generator Body
    public static String generateUniqueNumber() {
        while (true) {
            String prefix = prefixes[random.nextInt(prefixes.length)];
            StringBuilder number = new StringBuilder(prefix);
            for (int i = 0; i < 9; i++) {
                number.append(random.nextInt(10));
            }
            String mobileNumber = number.toString();
            if (!usedNumbers.contains(mobileNumber)) {
                usedNumbers.add(mobileNumber);
                return mobileNumber;
            }
        }
    }

    //unique email generator body
    public static String generateEmail() {
        StringBuilder email = new StringBuilder();

        // Generate random local part (before the '@')
        int localPartLength = random.nextInt(5) + 5; // Length between 5 and 10
        for (int i = 0; i < localPartLength; i++) {
            email.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }

        // Add '@' symbol
        email.append('@');

        // Add a random domain name (after '@')
        email.append(DOMAINS[random.nextInt(DOMAINS.length)]);

        // Add a random top-level domain (TLD)
        email.append(TLD[random.nextInt(TLD.length)]);

        // Check if the email is unique
        if (emailSet.contains(email.toString())) {
            return generateEmail(); // If duplicate, generate again
        } else {
            emailSet.add(email.toString()); // Add to the set to track uniqueness
            return email.toString();
        }
    }

    //Generate Document Number

    private static String generateRandomDocid() {
        int number = random.nextInt(MAX_NUMBER + 1); // Generate a random number from 0000000 to 9999999
        char randomLetter = ALPHABETS.charAt(random.nextInt(ALPHABETS.length())); // Pick a random letter
        return String.format("%07d", number) + randomLetter; // Format the number to be 7 digits and append the letter
    }

    private static boolean isUnique(String identifier) {
        return generatedIdentifiers.add(identifier); // Add identifier to the set and return true if it was unique
    }

    public static String generateDocumentid() {
        String identifier;
        do {
            identifier = generateRandomDocid(); // Generate an identifier
        } while (!isUnique(identifier)); // Check if it's unique, otherwise regenerate
        return identifier;
    }

    public static String generateUsername() {
        int letterCount = user.nextBoolean() ? 7 : 8; // Randomly pick 7 or 8 letters
        int numberLength = user.nextInt(5) + 1; // 1 to 5 digits

        StringBuilder username = new StringBuilder();

        // Add letters
        for (int i = 0; i < letterCount; i++) {
            username.append(LETTERS.charAt(user.nextInt(LETTERS.length())));
        }

        // Add numbers
        for (int i = 0; i < numberLength; i++) {
            username.append(user.nextInt(10)); // 0-9
        }

        return username.toString();
    }

    public static String getAvailableUsername() throws Throwable {
        String baseUrl = TestResultStore.checkdetailsavailurl;
        int maxRetries = 10;

        for (int i = 0; i < maxRetries; i++) {
            String username = generateUsername(); // Generates a new username for each attempt

            String payload = "{"
                    + "\"ucid\":\"stringucid\","
                    + "\"channel\":\"1\","
                    + "\"device_type\":\"DESKTOP\","
                    + "\"app_type\":\"WEB\","
                    + "\"checkUserDetailsType\":1,"
                    + "\"username\":\"" + username + "\""
                    + "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl))
                    .header("Content-Type", "application/json")
                    .header("apikey", "ChCETzHM0tvy7sij9fNsAto3fo6by7j9Cr931cdgr52AfYm1yF")
                    .header("apiid", "1004")
                    .header("hashkey", "cc594f39c3d5c9d523e1658ce7ac6816")
                    .header("authorization", "Bearer")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

//            // Print for debugging
//            System.out.println("Attempt " + (i + 1) + " - Username: " + username);
//            System.out.println("Response: " + response.body());

            JSONObject json = new JSONObject(response.body());
            boolean success = json.getBoolean("success");

            if (success) {
                //System.out.println("✅ Username available: " + username);
                return username;
            } else {
                System.out.println("Username not available. Retrying...");
            }
        }

        throw new RuntimeException("Failed to find an available username after " + maxRetries + " attempts.");
    }

    public static String getAvailableMobileNumber() throws Throwable {
        String baseUrl = TestResultStore.checkdetailsavailurl;  // Should be: https://apigatewayqa.digient.co/apigateway/public/api/accounts/checkUserDetails
        int maxRetries = 10;

        for (int i = 0; i < maxRetries; i++) {
            String mobileNo = generateUniqueNumber(); // You need to define this method to return a new number each time

            String payload = "{"
                    + "\"ucid\":\"stringucid\","
                    + "\"channel\":\"1\","
                    + "\"device_type\":\"DESKTOP\","
                    + "\"app_type\":\"WEB\","
                    + "\"checkUserDetailsType\":3,"
                    + "\"mobile_no\":\"" + mobileNo + "\""
                    + "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl))
                    .header("Content-Type", "application/json")
                    .header("apikey", "ChCETzHM0tvy7sij9fNsAto3fo6by7j9Cr931cdgr52AfYm1yF")
                    .header("apiid", "1004")
                    .header("hashkey", "cc594f39c3d5c9d523e1658ce7ac6816")
                    .header("authorization", "Bearer")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

//            System.out.println("Attempt " + (i + 1) + " - Mobile No: " + mobileNo);
//            System.out.println("Response: " + response.body());

            JSONObject json = new JSONObject(response.body());
            boolean success = json.getBoolean("success");

            if (success) {
             //   System.out.println("✅ Mobile number available: " + mobileNo);
                return mobileNo;
            } else {
                System.out.println("❌ Mobile number not available. Retrying...");
            }
        }

        throw new RuntimeException("❗ Failed to find an available mobile number after " + maxRetries + " attempts.");
    }

    public static String getAvailableEmail() throws Throwable {
        String baseUrl = TestResultStore.checkdetailsavailurl;  // Should be: https://apigatewayqa.digient.co/apigateway/public/api/accounts/checkUserDetails
        int maxRetries = 10;

        for (int i = 0; i < maxRetries; i++) {
            String email = generateEmail(); // You need to define this method

            String payload = "{"
                    + "\"ucid\":\"stringucid\","
                    + "\"channel\":\"1\","
                    + "\"device_type\":\"DESKTOP\","
                    + "\"app_type\":\"WEB\","
                    + "\"checkUserDetailsType\":2,"
                    + "\"email_address\":\"" + email + "\""
                    + "}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl))
                    .header("Content-Type", "application/json")
                    .header("apikey", "ChCETzHM0tvy7sij9fNsAto3fo6by7j9Cr931cdgr52AfYm1yF")
                    .header("apiid", "1004")
                    .header("hashkey", "cc594f39c3d5c9d523e1658ce7ac6816")
                    .header("authorization", "Bearer")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();

            HttpResponse<String> response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());

//            System.out.println("Attempt " + (i + 1) + " - Email: " + email);
//            System.out.println("Response: " + response.body());

            JSONObject json = new JSONObject(response.body());
            boolean success = json.getBoolean("success");

            if (success) {
                //System.out.println("✅ Email available: " + email);
                return email;
            } else {
                System.out.println("❌ Email not available. Retrying...");
            }
        }

        throw new RuntimeException("❗ Failed to find an available email after " + maxRetries + " attempts.");
    }


    public static void main(String[] args) throws Throwable {

        String availableUsername = getAvailableEmail();
        System.out.println("Final Available Username: " + availableUsername);
    }

}

