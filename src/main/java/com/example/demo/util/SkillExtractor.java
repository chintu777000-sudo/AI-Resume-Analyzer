package com.example.demo.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class SkillExtractor {

    public static List<String> extractSkills(String text) {

        List<String> foundSkills = new ArrayList<>();

        try {

            InputStream input =
                    SkillExtractor.class.getClassLoader()
                            .getResourceAsStream("skills.txt");

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(input));

            String skill;

            while((skill = reader.readLine()) != null)
            {
            	String lowerText = text.toLowerCase();

            	String pattern = "\\b" +
            	        skill.toLowerCase()
            	             .replace(" ", "\\s+") +
            	        "\\b";

            	if(lowerText.matches("(?s).*" + pattern + ".*"))
            	{
            	    foundSkills.add(skill);
            	}	
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return foundSkills;
    }
}