import React, { useEffect, useState } from "react";
import { api } from "../api/api";

const ProjectList = () => {
  const [projects, setProjects] = useState([]);

  useEffect(() => {
    api.get("/projects")
      .then((res) => setProjects(res.data))
      .catch((err) => console.log(err));
  }, []);

  return (
    <div>
      <h2>Projects</h2>
      <div>
        {projects.map((project) => (
          <div key={project.id} style={{ border: "1px solid #ccc", margin: "10px", padding: "10px" }}>
            <h3>{project.title}</h3>
            <p>{project.description}</p>
            {project.link && <a href={project.link} target="_blank" rel="noreferrer">View Project</a>}
            {project.imageUrl && <img src={project.imageUrl} alt={project.title} style={{ maxWidth: "200px" }} />}
          </div>
        ))}
      </div>
    </div>
  );
};

export default ProjectList;
