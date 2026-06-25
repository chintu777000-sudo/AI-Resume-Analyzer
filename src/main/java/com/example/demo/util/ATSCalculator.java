package com.example.demo.util;

import java.util.List;

public class ATSCalculator {

    public static int calculateScore(String text, List<String> skills) {

        int score = 0;

        if(text.toLowerCase().contains("education"))
            score += 20;

        if(text.toLowerCase().contains("project"))
            score += 20;

        if(text.toLowerCase().contains("experience"))
            score += 20;

        if(text.toLowerCase().contains("skills"))
            score += 20;

        score += skills.size() * 2;

        if(score > 100)
            score = 100;

        return score;
    }
}