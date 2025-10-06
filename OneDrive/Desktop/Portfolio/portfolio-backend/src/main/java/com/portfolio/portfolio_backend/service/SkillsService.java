package com.portfolio.portfolio_backend.service;

import com.portfolio.portfolio_backend.model.Skill;

import com.portfolio.portfolio_backend.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SkillsService
{
    private final SkillRepository skillRepository;

    public SkillsService(SkillRepository skillRepository)
    {
        this.skillRepository=skillRepository;
    }

    public List<Skill> getAllSkills()
    {
       return skillRepository.findAll();
    }

    public Optional<Skill> getSkillById(Long id)
    {
        return skillRepository.findById(id);
    }

    public Skill createSkill(Skill skill)
    {
        return skillRepository.save(skill);
    }

    public Skill updateSkill(Long id, Skill skillDetails)
    {
        Skill skill=skillRepository.findById(id)
                . orElseThrow(() -> new RuntimeException("Skill not found"));
        skill.setName(skillDetails.getName());
        skill.setProficiency(skillDetails.getProficiency());
        return skillRepository.save(skill);
    }

    public void deleteSkill(Long id)
    {
        skillRepository.deleteById(id);
    }
}
