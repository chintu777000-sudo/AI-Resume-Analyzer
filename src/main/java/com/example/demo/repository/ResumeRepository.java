package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

	boolean existsByNameAndAtsScore(String name, int atsScore);
}