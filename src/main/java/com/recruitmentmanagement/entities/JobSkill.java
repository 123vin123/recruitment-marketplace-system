package com.recruitmentmanagement.entities;

import com.recruitmentmanagement.enums.RequiredSkillLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequiredSkillLevel requiredSkillLevel;
    // Relationship to Job
    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    // Relationship to Skill
    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;
}
