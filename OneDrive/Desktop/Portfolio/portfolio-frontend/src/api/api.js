import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api";

// 👇 Debug log to confirm the backend URL
console.log("🔍 Backend API Base URL:", API_BASE_URL);

export const getProjects = async () => {
  const url = `${API_BASE_URL}/projects`;
  console.log("📡 Fetching Projects from:", url);
  return axios.get(url);
};

export const getSkills = async () => {
  const url = `${API_BASE_URL}/skills`;
  console.log("📡 Fetching Skills from:", url);
  return axios.get(url);
};

export const sendMessage = async (data) => {
  const url = `${API_BASE_URL}/contact`;
  console.log("📤 Sending Message to:", url, "with data:", data);
  return axios.post(url, data);
};
