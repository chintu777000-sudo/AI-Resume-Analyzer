package com.example.demo.controller;

import java.util.List;

import com.example.demo.entity.Resume;
import com.example.demo.repository.ResumeRepository;
import com.example.demo.util.ATSCalculator;
import com.example.demo.util.PdfExtractor;
import com.example.demo.util.SkillExtractor;
import com.example.demo.util.SuggestionGenerator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class ResumeController {

    private final ResumeRepository resumeRepository;

    public ResumeController(ResumeRepository resumeRepository) {
        this.resumeRepository = resumeRepository;
    }

    @PostMapping("/upload")
    public String uploadResume(
            @RequestParam("file") MultipartFile file,
            Model model) {

        try {

            String text = PdfExtractor.extractText(file);

            String lowerText = text.toLowerCase();

            int sections = 0;

            if (lowerText.contains("skills"))
                sections++;

            if (lowerText.contains("education"))
                sections++;

            if (lowerText.contains("experience"))
                sections++;

            if (lowerText.contains("project"))
                sections++;

            if (sections < 2) {
                model.addAttribute("error",
                        "Sorry! This does not appear to be a valid Resume/CV.");
                return "result";
            }

            String[] lines = text.split("\n");
            String name = lines[0];

            List<String> skills = SkillExtractor.extractSkills(text);

            int score = ATSCalculator.calculateScore(text, skills);

            List<String> suggestions =
                    SuggestionGenerator.generateSuggestions(skills);

            boolean exists =
                    resumeRepository.existsByNameAndAtsScore(name, score);

            if (exists) {

                model.addAttribute("name", name);
                model.addAttribute("score", score);
                model.addAttribute("skills", skills);
                model.addAttribute("suggestions",
                        "Resume already exists in database");

                return "result";
            }

            Resume resume = new Resume(
                    name,
                    score,
                    skills.toString(),
                    suggestions.toString());

            resumeRepository.save(resume);

            model.addAttribute("name", name);
            model.addAttribute("score", score);
            model.addAttribute("skills", skills);
            model.addAttribute("suggestions", suggestions);

            return "result";

        } catch (Exception e) {

            model.addAttribute("error", e.getMessage());
            return "result";
        }
    }

    @GetMapping("/resume")
    public String showResumes(Model model) {

        List<Resume> resumes = resumeRepository.findAll();

        model.addAttribute("resumes", resumes);

        return "resume";
    }

}