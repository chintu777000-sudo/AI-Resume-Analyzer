package com.example.demo.util;

import java.util.ArrayList;
import java.util.List;

public class SuggestionGenerator {

    public static List<String> generateSuggestions(List<String> skills) {

        List<String> suggestions = new ArrayList<>();

        if(!skills.contains("Git"))
            suggestions.add("Learn Git");

        if(!skills.contains("MySQL") && !skills.contains("SQL"))
            suggestions.add("Learn MySQL");

        if(!skills.contains("Spring Boot"))
            suggestions.add("Learn Spring Boot");

        if(!skills.contains("React"))
            suggestions.add("Learn React");

        return suggestions;
    }
}