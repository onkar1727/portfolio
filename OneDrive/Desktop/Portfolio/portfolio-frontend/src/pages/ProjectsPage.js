// src/pages/ProjectsPage.js
import React, { useEffect, useState } from "react";
import { getProjects } from "../api/api"; // ✅ import backend API call

const ProjectsPage = () => {
  const [projects, setProjects] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchProjects = async () => {
      try {
        const response = await getProjects(); // 🔗 Call backend API
        setProjects(response.data);
      } catch (error) {
        console.error("❌ Error fetching projects:", error);
      } finally {
        setLoading(false);
      }
    };
    fetchProjects();
  }, []);

  if (loading) return <h4 className="text-center mt-5">Loading projects...</h4>;

  return (
    <div className="container py-5" id="projects">
      <h2 className="text-center text-primary mb-4">My Projects</h2>
      <div className="row">
        {projects.map((project) => (
          <div className="col-md-4 mb-4" key={project.id}>
            <div className="card h-100 shadow-sm">
              {project.imageUrl && (
                <img
                  src={project.imageUrl}
                  className="card-img-top"
                  alt={project.title}
                />
              )}
              <div className="card-body d-flex flex-column">
                <h5 className="card-title">{project.title}</h5>
                <p className="card-text text-muted">{project.description}</p>
                <a
                  href={project.link}
                  className="btn btn-primary mt-auto"
                  target="_blank"
                  rel="noreferrer"
                >
                  View
                </a>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};

export default ProjectsPage;
