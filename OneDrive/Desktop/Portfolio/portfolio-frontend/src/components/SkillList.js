import React, { useEffect, useState } from "react";
import { api } from "../api/api";

const SkillList = () => {
  const [skills, setSkills] = useState([]);

  useEffect(() => {
    api.get("/skills")
      .then((res) => setSkills(res.data))
      .catch((err) => console.log(err));
  }, []);

  return (
    <div>
      <h2>Skills</h2>
      <ul>
        {skills.map((skill) => (
          <li key={skill.id}>{skill.name} - {skill.proficiency}</li>
        ))}
      </ul>
    </div>
  );
};

export default SkillList;
