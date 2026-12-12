package org.example;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main()  throws IOException,InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

//        String requestBody = """
//    {
//        "contents": [
//            {
//                "parts": [
//                    {
//                        "text": "Explain Java in one sentence"
//                    }
//                ]
//            }
//        ]
//    }
//    """;
//
//        String apikey = System.getenv("GEMINI_API_KEY");
//
//        HttpClient httpClient = HttpClient.newHttpClient();
//
//        HttpRequest request = HttpRequest.newBuilder()
//                .uri(URI.create(
//                        "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent"
//                ))
//                .header("x-goog-api-key", apikey)
//                .header("Content-Type", "application/json")
//                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
//                .build();
//
//        HttpResponse<String> response = httpClient.send(
//                request,
//                HttpResponse.BodyHandlers.ofString()
//        );
//
//        System.out.println(response.body());


        Client client = Client.builder()
                .apiKey(System.getenv("GEMINI_API_KEY"))
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.5-flash-lite",
                        "Explain Java in one sentence",
                        null
                );

        System.out.println(response.text());
    }
}
