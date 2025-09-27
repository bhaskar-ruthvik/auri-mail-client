package com.bhaskarruthvik.mailclient.backend.Utils;

import com.google.api.client.auth.oauth2.BearerToken;
import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class GmailAPIUtils {
    private static final String APPLICATION_NAME = "Gmail API Java Example";
    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    /**
     * Create a Credential object from an access token (and optionally a refresh token).
     */
    public static Credential getCredentialsFromToken(String accessToken, String refreshToken, Long expiryTimeMillis) {
        return new Credential(BearerToken.authorizationHeaderAccessMethod())
                .setAccessToken(accessToken)
                .setRefreshToken(refreshToken)
                .setExpirationTimeMilliseconds(expiryTimeMillis); // optional
    }

    public static List<String> fetchEmails(String accessToken) throws IOException, GeneralSecurityException {
        // Example: you’ll receive this from frontend
        String refreshToken = null; // optional, if frontend sends it
        Long expiryTimeMillis = null; // optional, if frontend sends expiry

        // Build Gmail service
        final var httpTransport = GoogleNetHttpTransport.newTrustedTransport();
        Credential credential = getCredentialsFromToken(accessToken, refreshToken, expiryTimeMillis);

        Gmail service = new Gmail.Builder(httpTransport, JSON_FACTORY, credential)
                .setApplicationName(APPLICATION_NAME)
                .build();
        List<String> subjects = new ArrayList<>();
        // Fetch emails
        ListMessagesResponse messagesResponse = service.users().messages().list("me")
                .setMaxResults(10L)
                .execute();

        List<Message> messages = messagesResponse.getMessages();

        if (messages == null || messages.isEmpty()) {
            System.out.println("No messages found.");
            return Collections.emptyList();
        }else{
            for (Message msg : messages) {
                Message fullMessage = service.users().messages()
                        .get("me", msg.getId())
                        .setFormat("metadata")
                        .execute();

                String subject = fullMessage.getPayload().getHeaders().stream()
                        .filter(h -> h.getName().equalsIgnoreCase("Subject"))
                        .map(MessagePartHeader::getValue)
                        .findFirst().orElse("(no subject)");
                subjects.add(subject);
                System.out.println(" - " + subject);
            }
        }

        return subjects;
    }
}
