package com.java;

import java.util.*;

public class RoutingEngine {

    public static void decide(ClaimData claim) {

        Map<String, String> fields = claim.extractedFields;

        // Missing fields
        if (!claim.missingFields.isEmpty()) {
            claim.recommendedRoute = "Manual Review";
            claim.reasoning = "Mandatory fields missing: " + claim.missingFields;
            return;
        }

        String desc = fields.get("Description").toLowerCase();
        String claimType = fields.get("Claim Type").toLowerCase();
        int damage = Integer.parseInt(fields.get("Estimated Damage"));

        // Investigation flag
        if (desc.contains("fraud") || desc.contains("staged") || desc.contains("inconsistent")) {
            claim.recommendedRoute = "Investigation Flag";
            claim.reasoning = "Suspicious keywords detected in description.";
            return;
        }

        // Injury specialist
        if (claimType.equals("injury")) {
            claim.recommendedRoute = "Specialist Queue";
            claim.reasoning = "Claim type is injury.";
            return;
        }

        // Fast-track
        if (damage < 25000) {
            claim.recommendedRoute = "Fast-track";
            claim.reasoning = "Low estimated damage (< 25,000).";
            return;
        }

        claim.recommendedRoute = "Standard Processing";
        claim.reasoning = "No special conditions met.";
    }
}