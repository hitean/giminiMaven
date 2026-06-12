package demoapi;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONArray;
import org.json.JSONObject;

public class apiService {

    public static final String api = "APIKey to enter";

    public static String getquestion(String ques) throws IOException, InterruptedException {

        

            HttpClient client = HttpClient.newHttpClient();

            JSONObject jsonObject = new JSONObject();

            String prompt =
                    "Act as a Java coding tutor, "
                    + "Provide response in the following format:\n"
                    + "1. Logic\n"
                    + "2. Pseudocode\n"
                    + "3. Java Code\n"
                    + "4. Time Complexity\n\n"
                    + ques;

            jsonObject.put("text", prompt);

            JSONArray jsonArray = new JSONArray();
            jsonArray.put(jsonObject);

            JSONObject content = new JSONObject();
            content.put("parts", jsonArray);

            JSONArray contents = new JSONArray();
            contents.put(content);

            JSONObject requestBody = new JSONObject();
            requestBody.put("contents", contents);

            HttpRequest request =
                    HttpRequest.newBuilder()
                            .uri(URI.create(
                                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                                            + api))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(
                                    requestBody.toString()))
                            .build();

            HttpResponse<String> response =
                    client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString());

            JSONObject jsonResponse =
                    new JSONObject(response.body());

            String answer =
                    jsonResponse
                            .getJSONArray("candidates")
                            .getJSONObject(0)
                            .getJSONObject("content")
                            .getJSONArray("parts")
                            .getJSONObject(0)
                            .getString("text");

            return answer;

       
    }
}