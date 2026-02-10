package com.java;

import java.util.regex.*;
import java.util.*;

public class FieldExtractor {

    public static Map<String, String> extract(String text) {

        Map<String, String> fields = new HashMap<>();

        fields.put("Policy Number", find(text, "Policy Number[:\\s]+(\\w+)"));
        fields.put("Policyholder Name", find(text, "Name[:\\s]+([A-Za-z ]+)"));
        fields.put("Date", find(text, "Date[:\\s]+([0-9/\\-]+)"));
        fields.put("Time", find(text, "Time[:\\s]+([0-9:APMapm ]+)"));
        fields.put("Location", find(text, "Location[:\\s]+(.+)"));
        fields.put("Description", find(text, "Description[:\\s]+(.+)"));
        fields.put("Claim Type", find(text, "Claim Type[:\\s]+(\\w+)"));
        fields.put("Estimated Damage", find(text, "Estimated Damage[:\\s]+([0-9]+)"));
        fields.put("Initial Estimate", find(text, "Initial Estimate[:\\s]+([0-9]+)"));

        return fields;
    }

    private static String find(String text, String patternStr) {
        Pattern pattern = Pattern.compile(patternStr, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) return matcher.group(1).trim();
        return "";
    }
}