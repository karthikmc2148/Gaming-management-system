import React, { useState, useEffect } from 'react';
import { gameAPI, employeeAPI, participantAPI } from '../services/api';
import { FaCalendarAlt, FaClock, FaUserPlus } from 'react-icons/fa';
import './GameCard.css';

const UpcomingGames = () => {
  const [games, setGames] = useState([]);
  const [employees, setEmployees] = useState([]);
  const [loading, setLoading] = useState(true);
  const [selectedGame, setSelectedGame] = useState(null);
  const [selectedEmployee, setSelectedEmployee] = useState('');
  const [selectedTeam, setSelectedTeam] = useState('');
  const [showModal, setShowModal] = useState(false);
  const [showParticipantsModal, setShowParticipantsModal] = useState(false);
  const [participants, setParticipants] = useState([]);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      const [gamesResponse, employeesResponse] = await Promise.all([
        gameAPI.getUpcomingGames(),
        employeeAPI.getAllEmployees()
      ]);
      setGames(gamesResponse.data);
      setEmployees(employeesResponse.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching data:', error);
      setLoading(false);
    }
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
      month: 'short',
      day: 'numeric',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  };

  const getTimeUntilGame = (dateString) => {
    const now = new Date();
    const gameDate = new Date(dateString);
    const diffInHours = Math.floor((gameDate - now) / (1000 * 60 * 60));
    
    if (diffInHours < 24) {
      return `${diffInHours} hours`;
    }
    const diffInDays = Math.floor(diffInHours / 24);
    return `${diffInDays} days`;
  };

  const handleRegisterClick = (game) => {
    setSelectedGame(game);
    setShowModal(true);
  };

  const handleViewParticipants = async (gameId) => {
    try {
      const response = await participantAPI.getParticipantsByGame(gameId);
      setParticipants(response.data);
      setShowParticipantsModal(true);
    } catch (error) {
      console.error('Error fetching participants:', error);
      alert('Error loading participants');
    }
  };

  const handleRegister = async () => {
    if (!selectedEmployee) {
      alert('Please select an employee');
      return;
    }

    try {
      await participantAPI.registerParticipant({
        gameId: selectedGame.id,
        employeeId: parseInt(selectedEmployee),
        teamId: selectedTeam ? parseInt(selectedTeam) : null
      });
      alert('Successfully registered for the game!');
      setShowModal(false);
      setSelectedEmployee('');
      setSelectedTeam('');
      fetchData(); // Refresh data
    } catch (error) {
      alert(error.response?.data?.error || 'Registration failed');
    }
  };

  if (loading) {
    return <div className="loading">Loading upcoming games...</div>;
  }

  return (
    <div className="games-container fade-in">
      <div className="page-header">
        <FaCalendarAlt className="page-icon" />
        <h1>Upcoming Games</h1>
      </div>

      {games.length === 0 ? (
        <div className="no-games">
          <p>No upcoming games scheduled.</p>
        </div>
      ) : (
        <div className="games-grid">
          {games.map((game) => (
            <div key={game.id} className="game-card card-hover upcoming-card">
              <div className="game-type-badge">{game.gameType}</div>
              <div className="upcoming-badge">
                <FaClock /> {getTimeUntilGame(game.scheduledTime)}
              </div>
              
              <h2 className="game-name">{game.name}</h2>
              
              <div className="game-date">
                📅 {formatDate(game.scheduledTime)}
              </div>

              <div className="game-venue">
                📍 {game.venue}
              </div>

              <div className="teams-container">
                <div className="team">
                  <div className="team-logo">{game.team1?.logo || '🏆'}</div>
                  <div className="team-info">
                    <h3>{game.team1?.name || 'Team 1'}</h3>
                  </div>
                </div>

                <div className="vs-divider">VS</div>

                <div className="team">
                  <div className="team-logo">{game.team2?.logo || '🏆'}</div>
                  <div className="team-info">
                    <h3>{game.team2?.name || 'Team 2'}</h3>
                  </div>
                </div>
              </div>

              {game.description && (
                <p className="game-description">{game.description}</p>
              )}

              <div className="game-footer">
                <span 
                  className="participants participants-clickable"
                  onClick={() => handleViewParticipants(game.id)}
                  style={{ cursor: 'pointer', textDecoration: 'underline' }}
                >
                  👥 {game.participantCount || 0} registered
                </span>
                <button 
                  className="register-btn"
                  onClick={() => handleRegisterClick(game)}
                >
                  <FaUserPlus /> Register
                </button>
              </div>
            </div>
          ))}
        </div>
      )}

      {showModal && (
        <div className="modal-overlay" onClick={() => setShowModal(false)}>
          <div className="modal-content" onClick={(e) => e.stopPropagation()}>
            <h2>Register for {selectedGame?.name}</h2>
            
            <div className="form-group">
              <label>Select Employee:</label>
              <select 
                value={selectedEmployee} 
                onChange={(e) => setSelectedEmployee(e.target.value)}
                className="form-select"
              >
                <option value="">Choose an employee</option>
                {employees.map(emp => (
                  <option key={emp.id} value={emp.id}>
                    {emp.name} - {emp.department}
                  </option>
                ))}
              </select>
            </div>

            <div className="form-group">
              <label>Select Team (Optional):</label>
              <select 
                value={selectedTeam} 
                onChange={(e) => setSelectedTeam(e.target.value)}
                className="form-select"
              >
                <option value="">No team preference</option>
                {selectedGame?.team1 && (
                  <option value={selectedGame.team1.id}>{selectedGame.team1.name}</option>
                )}
                {selectedGame?.team2 && (
                  <option value={selectedGame.team2.id}>{selectedGame.team2.name}</option>
                )}
              </select>
            </div>

            <div className="modal-actions">
              <button className="btn-primary" onClick={handleRegister}>
                Confirm Registration
              </button>
              <button className="btn-secondary" onClick={() => setShowModal(false)}>
                Cancel
              </button>
            </div>
          </div>
        </div>
      )}

      {showParticipantsModal && (
        <div className="modal-overlay" onClick={() => setShowParticipantsModal(false)}>
          <div className="modal-content" onClick={(e) => e.stopPropagation()}>
            <h2>Registered Participants ({participants.length})</h2>
            
            {participants.length === 0 ? (
              <p className="no-participants">No participants registered yet</p>
            ) : (
              <div className="participants-list">
                {participants.map((participant, index) => (
                  <div key={participant.id} className="participant-item">
                    <div className="participant-number">{index + 1}</div>
                    <div className="participant-details">
                      <h4>{participant.employeeName}</h4>
                      {participant.teamName && (
                        <p className="participant-team">Team: {participant.teamName}</p>
                      )}
                    </div>
                  </div>
                ))}
              </div>
            )}

            <div className="modal-actions">
              <button className="btn-secondary" onClick={() => setShowParticipantsModal(false)}>
                Close
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default UpcomingGames;
