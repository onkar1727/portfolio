package com.portfolio.portfolio_backend.controller;

import com.portfolio.portfolio_backend.model.Skill;
import com.portfolio.portfolio_backend.service.SkillsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@CrossOrigin(origins = "*")
public class SkillController {

    private final SkillsService skillService;

    public SkillController(SkillsService skillService) {
        this.skillService = skillService;
    }

    // Get all skills
    @GetMapping
    public List<Skill> getAllSkills() {
        return skillService.getAllSkills();
    }

    // Get a single skill by ID
    @GetMapping("/{id}")
    public Skill getSkillById(@PathVariable Long id) {
        return skillService.getSkillById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found with id " + id));
    }

    // Create a new skill
    @PostMapping
    public Skill createSkill(@RequestBody Skill skill) {
        return skillService.createSkill(skill);
    }

    // Update an existing skill
    @PutMapping("/{id}")
    public Skill updateSkill(@PathVariable Long id, @RequestBody Skill skillDetails) {
        return skillService.updateSkill(id, skillDetails);
    }

    // Delete a skill
    @DeleteMapping("/{id}")
    public String deleteSkill(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return "Skill with id " + id + " deleted successfully!";
    }
}
