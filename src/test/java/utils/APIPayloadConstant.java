package utils;

import org.json.JSONObject;

public class APIPayloadConstant {


    public static String createEmployeePayload(){

        return "{\n" +
                "  \"firstName\": \"John\",\n" +
                "  \"lastName\": \"Cena\",\n" +
                "  \"middleName\": \"Felix\",\n" +
                "  \"gender\": \"M\",\n" +
                "  \"birthday\": \"1990-01-15\",\n" +
                "  \"job_title\": \"SDET\"\n" +
                "}";
    }

    public static String jsonPayload(){

        return """
            {
              "firstName": "John",
              "lastName": "Cena",
              "middleName": "Felix",
              "gender": "M",
              "birthday": "1990-01-15",
              "job_title": "SDET"
            }
            """;

    }

    public static String jsonPayloadMoreDynamic(
            String firstname,
            String lastname,
            String middleName,
            String gender,
            String birthday,
            String jobTitle
    ) {

        JSONObject obj = new JSONObject();

        obj.put("firstName", firstname);
        obj.put("lastName", lastname);
        obj.put("middleName", middleName);
        obj.put("gender", gender);
        obj.put("birthday", birthday);
        obj.put("job_title", jobTitle);   // ⚠ Keep underscore (important)

        return obj.toString();
    }



}
