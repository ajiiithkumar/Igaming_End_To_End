package utils;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.extensions.java6.auth.oauth2.AuthorizationCodeInstalledApp;
import com.google.api.client.extensions.jetty.auth.oauth2.LocalServerReceiver;
import com.google.api.client.googleapis.auth.oauth2.GoogleAuthorizationCodeFlow;
import com.google.api.client.googleapis.auth.oauth2.GoogleClientSecrets;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.GmailScopes;
import com.google.api.services.gmail.model.*;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.*;

public class GmailAPIReader {

    private static final String APPLICATION_NAME = "Gmail API Java Quickstart";
    private static final JsonFactory JSON_FACTORY = JacksonFactory.getDefaultInstance();
    private static final Path CREDENTIALS_FILE_PATH = Paths.get("src", "test", "resources", "Cred", "credentials1.json"); // Path to your service account .json file
    private static final List<String> SCOPES = Arrays.asList(GmailScopes.GMAIL_READONLY);

    public static void main(String[] args) throws Exception {
        // Step 1: Set up the Gmail API service
        Gmail service = getGmailService();

        // Step 2: List the user's Gmail messages and return the reset link
        String resetLink = listMessages(service);

        // Print the reset link if found
        if (resetLink != null) {
            System.out.println("Reset link: " + resetLink);
        } else {
            System.out.println("No reset link found.");
        }
    }

    public static Gmail getGmailService() throws Exception {
        // Use FileInputStream for local files
        FileInputStream in = new FileInputStream(CREDENTIALS_FILE_PATH.toFile());
        if (in == null) {
            throw new FileNotFoundException("File not found: " + CREDENTIALS_FILE_PATH);
        }

        GoogleClientSecrets clientSecrets = GoogleClientSecrets.load(JSON_FACTORY, new InputStreamReader(in));

        // Define the original tokens folder path
        Path originalTokensPath = Paths.get("src", "test", "resources", "Cred", "tokens");

        // Create a temporary directory for the cloned tokens
        Path tempTokensPath = Files.createTempDirectory("cloned_tokens");

        // Copy tokens from the original folder to the temporary folder
        if (Files.exists(originalTokensPath)) {
            copyFolder(originalTokensPath, tempTokensPath);
        }

        // Set up authorization code flow using the cloned tokens folder
        GoogleAuthorizationCodeFlow flow = new GoogleAuthorizationCodeFlow.Builder(
                GoogleNetHttpTransport.newTrustedTransport(), JSON_FACTORY, clientSecrets,
                SCOPES)
                .setDataStoreFactory(new FileDataStoreFactory(tempTokensPath.toFile()))
                .setAccessType("offline")
                .build();

        // Create the LocalServerReceiver and bind it to a fixed port (64800)
        LocalServerReceiver receiver = new LocalServerReceiver.Builder().setPort(64800).build();

        // Authorize
        Credential credential = new AuthorizationCodeInstalledApp(flow, receiver).authorize("user");

        // Save tokens back to the original folder after authorization
        if (!Files.exists(originalTokensPath)) {
            Files.createDirectories(originalTokensPath);
        }
        copyFolder(tempTokensPath, originalTokensPath);

        // Build the Gmail service
        return new Gmail.Builder(GoogleNetHttpTransport.newTrustedTransport(), JSON_FACTORY, credential)
                .setApplicationName(APPLICATION_NAME)
                .build();
    }

    public static void copyFolder(Path source, Path destination) throws IOException {
        Files.walk(source).forEach(path -> {
            try {
                Path targetPath = destination.resolve(source.relativize(path));
                if (Files.isDirectory(path)) {
                    Files.createDirectories(targetPath);
                } else {
                    Files.copy(path, targetPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING); // Overwrite existing files
                }
            } catch (IOException e) {
                throw new RuntimeException("Error copying folder: " + e.getMessage(), e);
            }
        });
    }


    public static String listMessages(Gmail service) throws IOException {
        // List the first 10 messages
        ListMessagesResponse response = service.users().messages().list("me").setMaxResults(10L).execute();
        List<Message> messages = response.getMessages();

        if (messages != null) {
            for (Message message : messages) {
                // Fetch the message details
                Message msg = service.users().messages().get("me", message.getId()).execute();

                // Extract the subject header
                String subject = getHeader(msg, "Subject");

                // Only process messages with the subject "Forgot Password" (case-insensitive and trimmed)
                if (subject != null && subject.trim().equalsIgnoreCase("Forgot Password")) {

                    // Extract the email body
                    String emailBody = getEmailBody(msg);

                    // Extract the reset password link if available
                    if (emailBody != null) {
                        String resetLink = extractResetLink(emailBody);
                        if (resetLink != null) {
                            return resetLink; // Return the first found reset link
                        }
                    }
                }
            }
        }
        return null; // Return null if no reset link is found
    }

    // Helper method to extract a header value from the message
    public static String getHeader(Message message, String headerName) {
        for (MessagePartHeader header : message.getPayload().getHeaders()) {
            if (header.getName().equals(headerName)) {
                return header.getValue();
            }
        }
        return null;
    }

    // Helper method to extract the email body content
    public static String getEmailBody(Message message) throws IOException {
        String body = "";
        if (message.getPayload().getBody() != null && message.getPayload().getBody().getData() != null) {
            // If body is base64 encoded (common case)
            body = new String(Base64.getUrlDecoder().decode(message.getPayload().getBody().getData()));
        } else if (message.getPayload().getParts() != null) {
            // If the email has multiple parts (e.g., HTML or plain text)
            for (MessagePart part : message.getPayload().getParts()) {
                if (part.getMimeType().equals("text/plain") || part.getMimeType().equals("text/html")) {
                    // Decode the text part
                    body = new String(Base64.getUrlDecoder().decode(part.getBody().getData()));
                    break;
                }
            }
        }
        return body;
    }

    // Helper method to extract the reset password link from the email body using regex
    public static String extractResetLink(String body) {
        // Regular expression to find the URL pattern in the email body
        String regex = "(https://rsdev\\.digient\\.co/onlineresetlink/\\S+)(?=<|$)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(body);
        if (matcher.find()) {
            return matcher.group(0); // Return the first matching link
        }
        return null;
    }
}
