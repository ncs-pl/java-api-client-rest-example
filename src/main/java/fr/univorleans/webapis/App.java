package fr.univorleans.webapis;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import org.json.JSONArray;
import org.json.JSONObject;

public class App {
    public static void main(String[] args) {
        try {
            HttpClient httpClient = HttpClient.newBuilder()
                    .version(HttpClient.Version.HTTP_1_1)
                    .build();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8000/api/people"))
                    .GET()
                    .build();

            HttpResponse<String> response = 
                httpClient.send(request, BodyHandlers.ofString());

            if (response.statusCode() != 200)
                throw(new Exception());

            JSONObject json = new JSONObject(response.body());
            JSONArray array = json.getJSONArray("member");
            for (int i = 0; i < array.length(); i++) {
                JSONObject person = array.getJSONObject(i);
                Number age = person.getNumber("age");

                System.out.println(person.getString("lastname")
                        + ", " + person.getString("firstname")
                        + ", age: " + person.getNumber("age"));

                JSONObject old = new JSONObject()
                        .put("age", age.intValue() + 1);

                request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8000/api/people/1"))
                        .method("PATCH", HttpRequest.BodyPublishers.ofString(old.toString()))
                        .header("Content-Type", "application/merge-patch+json")
                        .build();
                response = httpClient.send(request, BodyHandlers.ofString());
                person = new JSONObject(response.body());
                System.out.println(person.getString("lastname")
                        + ", " + person.getString("firstname")
                        + ", age: " + person.getNumber("age"));
            }
        } catch (Exception e) {
            System.out.println("The server did not respond OK.");
        }
    }
}

