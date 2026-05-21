package com.quiz.mailaiwriter;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONArray;
import org.json.JSONObject;

public class GeminiService {

    public static String generateEmail(String prompt) {

        String apiKey =
                "pasteAPIKEY";

        String endpoint =

                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="

                        + apiKey;

        try {

            URL url =
                    new URL(endpoint);

            HttpURLConnection conn =
                    (HttpURLConnection)
                            url.openConnection();

            conn.setRequestMethod("POST");

            conn.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            conn.setDoOutput(true);

            JSONObject textPart =
                    new JSONObject();

            textPart.put(
                    "text",
                    prompt
            );

            JSONArray partsArray =
                    new JSONArray();

            partsArray.put(textPart);

            JSONObject content =
                    new JSONObject();

            content.put(
                    "parts",
                    partsArray
            );

            JSONArray contentsArray =
                    new JSONArray();

            contentsArray.put(content);

            JSONObject requestBody =
                    new JSONObject();

            requestBody.put(
                    "contents",
                    contentsArray
            );

            String jsonInput =
                    requestBody.toString();

            OutputStream os =
                    conn.getOutputStream();

            os.write(
                    jsonInput.getBytes()
            );

            os.flush();

            os.close();

            int responseCode =
                    conn.getResponseCode();

            BufferedReader br;

            if(responseCode == 200) {

                br = new BufferedReader(

                        new InputStreamReader(
                                conn.getInputStream()
                        )
                );

            }

            else {

                br = new BufferedReader(

                        new InputStreamReader(
                                conn.getErrorStream()
                        )
                );

            }

            StringBuilder response =
                    new StringBuilder();

            String line;

            while((line = br.readLine()) != null) {

                response.append(line);

            }

            br.close();

            System.out.println(
                    response.toString()
            );

            if(responseCode != 200) {

                return "API Error : "
                        + response.toString();

            }

            JSONObject jsonResponse =
                    new JSONObject(
                            response.toString()
                    );

            JSONArray candidates =
                    jsonResponse.getJSONArray(
                            "candidates"
                    );

            JSONObject candidate =
                    candidates.getJSONObject(0);

            JSONObject responseContent =
                    candidate.getJSONObject(
                            "content"
                    );

            JSONArray responseParts =
                    responseContent.getJSONArray(
                            "parts"
                    );

            JSONObject part =
                    responseParts.getJSONObject(0);

            String text =
                    part.getString("text");

            return text;

        }

        catch (Exception e) {

            e.printStackTrace();

            return "Error : "
                    + e.getMessage();

        }

    }
}