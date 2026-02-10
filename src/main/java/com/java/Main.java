package com.java;

public class Main {

    public static void main(String[] args) {

        try {

            String text = PDFExtractor.extractText("sampleFNOL.pdf");

            ClaimData claim = new ClaimData();

            claim.extractedFields = FieldExtractor.extract(text);
            claim.missingFields = Validator.findMissing(claim.extractedFields);

            RoutingEngine.decide(claim);

            JsonWriter.print(claim);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}