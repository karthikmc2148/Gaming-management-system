import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Handle 401 responses
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth API
export const authAPI = {
  login: (credentials) => api.post('/auth/login', credentials),
  register: (userData) => api.post('/auth/register', userData),
};

// Game API
export const gameAPI = {
  getAllGames: () => api.get('/games'),
  getGameById: (id) => api.get(`/games/${id}`),
  createGame: (game) => api.post('/games', game),
  updateGame: (id, game) => api.put(`/games/${id}`, game),
  deleteGame: (id) => api.delete(`/games/${id}`),
  getLiveGames: () => api.get('/games/status/LIVE'),
  getUpcomingGames: () => api.get('/games/status/UPCOMING'),
  getCompletedGames: () => api.get('/games/status/COMPLETED'),
  getGamesByType: (type) => api.get(`/games/type/${type}`),
  getRandomGame: () => api.get('/games/random'),
};

// Team API
export const teamAPI = {
  getAllTeams: () => api.get('/teams'),
  getTeamById: (id) => api.get(`/teams/${id}`),
  createTeam: (team) => api.post('/teams', team),
  updateTeam: (id, team) => api.put(`/teams/${id}`, team),
  deleteTeam: (id) => api.delete(`/teams/${id}`),
};

// Employee API
export const employeeAPI = {
  getAllEmployees: () => api.get('/employees'),
  getEmployeeById: (id) => api.get(`/employees/${id}`),
  createEmployee: (employee) => api.post('/employees', employee),
  updateEmployee: (id, employee) => api.put(`/employees/${id}`, employee),
  deleteEmployee: (id) => api.delete(`/employees/${id}`),
};

// Participant API
export const participantAPI = {
  registerParticipant: (data) => api.post('/participants/register', data),
  getParticipantsByGame: (gameId) => api.get(`/participants/game/${gameId}`),
  getParticipantsByEmployee: (employeeId) => api.get(`/participants/employee/${employeeId}`),
  unregisterParticipant: (id) => api.delete(`/participants/${id}`),
};

export default api;
