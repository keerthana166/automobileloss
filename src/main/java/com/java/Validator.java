package com.java;

import java.util.*;

public class Validator {

    static String[] mandatory = {
            "Policy Number",
            "Policyholder Name",
            "Date",
            "Location",
            "Claim Type",
            "Estimated Damage"
    };

    public static List<String> findMissing(Map<String, String> fields) {

        List<String> missing = new ArrayList<>();

        for (String m : mandatory) {
            if (!fields.containsKey(m) || fields.get(m).isEmpty()) {
                missing.add(m);
            }
        }
        return missing;
    }
}