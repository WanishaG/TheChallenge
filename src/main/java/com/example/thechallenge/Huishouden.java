package com.example.thechallenge;

public record Huishouden(
        String naam,
        double verbruikKwh,
        int besparingProcent,
        int streakDagen,
        String niveau,
        boolean isJij
) {}
