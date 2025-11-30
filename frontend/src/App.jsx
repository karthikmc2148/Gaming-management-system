import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link, Navigate, useNavigate } from 'react-router-dom';
import { FaTrophy, FaHistory, FaCalendarAlt, FaRandom, FaUsers, FaSignOutAlt } from 'react-icons/fa';
import './App.css';

// Import components
import HistoricalGames from './components/HistoricalGames';
import LiveGames from './components/LiveGames';
import UpcomingGames from './components/UpcomingGames';
import RandomPicker from './components/RandomPicker';
import EmployeeRegistration from './components/EmployeeRegistration';
import Login from './components/Login';
import Register from './components/Register';

const PrivateRoute = ({ children }) => {
  const token = localStorage.getItem('token');
  return token ? children : <Navigate to="/login" />;
};

const NavBar = () => {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem('user') || '{}');

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="nav-container">
        <Link to="/" className="nav-logo">
          <FaTrophy className="logo-icon" />
          <span>Gaming Arena</span>
        </Link>
        <ul className="nav-menu">
          <li className="nav-item">
            <Link to="/live" className="nav-link">
              <FaTrophy /> Live Games
            </Link>
          </li>
          <li className="nav-item">
            <Link to="/upcoming" className="nav-link">
              <FaCalendarAlt /> Upcoming
            </Link>
          </li>
          <li className="nav-item">
            <Link to="/historical" className="nav-link">
              <FaHistory /> History
            </Link>
          </li>
          <li className="nav-item">
            <Link to="/random" className="nav-link">
              <FaRandom /> Random Pick
            </Link>
          </li>
          <li className="nav-item">
            <Link to="/players" className="nav-link">
              <FaUsers /> Players
            </Link>
          </li>
          <li className="nav-item nav-user">
            <span className="user-name">👤 {user.name || user.username}</span>
            <button onClick={handleLogout} className="logout-btn">
              <FaSignOutAlt /> Logout
            </button>
          </li>
        </ul>
      </div>
    </nav>
  );
};

const MainLayout = () => (
  <>
    <NavBar />
    <main className="main-content">
      <Routes>
        <Route path="/" element={<Navigate to="/live" replace />} />
        <Route path="/live" element={<LiveGames />} />
        <Route path="/upcoming" element={<UpcomingGames />} />
        <Route path="/historical" element={<HistoricalGames />} />
        <Route path="/random" element={<RandomPicker />} />
        <Route path="/players" element={<EmployeeRegistration />} />
      </Routes>
    </main>
    <footer className="footer">
      <p>&copy; 2025 Gaming Arena. All rights reserved.</p>
    </footer>
  </>
);

function App() {
  return (
    <Router>
      <div className="app">
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/register" element={<Register />} />
          <Route
            path="/*"
            element={
              <PrivateRoute>
                <MainLayout />
              </PrivateRoute>
            }
          />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
