// src/pages/SkillsPage.js
import React from 'react';

const skills = [
  {name: "Java", level: 90},
  {name: "React", level: 85},
  {name: "Spring Boot", level: 80},
];

const SkillsPage = () => {
  return (
    <div className="container py-5" id="skills">
      <h2 className="text-center text-primary mb-4">My Skills</h2>
      <div className="row">
        {skills.map((skill, index) => (
          <div className="col-md-4 mb-3" key={index}>
            <h5>{skill.name}</h5>
            <div className="progress">
              <div
                className="progress-bar bg-primary"
                role="progressbar"
                style={{width: `${skill.level}%`}}
                aria-valuenow={skill.level}
                aria-valuemin="0"
                aria-valuemax="100"
              ></div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default SkillsPage;
