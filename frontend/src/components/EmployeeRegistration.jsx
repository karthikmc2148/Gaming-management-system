import React, { useState, useEffect } from 'react';
import { employeeAPI, gameAPI, participantAPI } from '../services/api';
import { FaUserPlus, FaUsers, FaCheckCircle } from 'react-icons/fa';
import './EmployeeRegistration.css';

const EmployeeRegistration = () => {
  const [employees, setEmployees] = useState([]);
  const [games, setGames] = useState([]);
  const [newEmployee, setNewEmployee] = useState({
    name: '',
    email: '',
    department: '',
    phoneNumber: ''
  });
  const [showAddForm, setShowAddForm] = useState(false);
  const [selectedEmployee, setSelectedEmployee] = useState(null);
  const [myGames, setMyGames] = useState([]);
  const [showGameSelectionModal, setShowGameSelectionModal] = useState(false);
  const [availableGames, setAvailableGames] = useState([]);
  const [selectedGameForRegistration, setSelectedGameForRegistration] = useState('');
  const [selectedTeamForGame, setSelectedTeamForGame] = useState('');

  useEffect(() => {
    fetchData();
  }, []);

  useEffect(() => {
    if (selectedEmployee) {
      fetchMyGames(selectedEmployee.id);
    }
  }, [selectedEmployee]);

  useEffect(() => {
    fetchAvailableGames();
  }, []);

  const fetchData = async () => {
    try {
      const [employeesResponse, gamesResponse] = await Promise.all([
        employeeAPI.getAllEmployees(),
        gameAPI.getUpcomingGames()
      ]);
      setEmployees(employeesResponse.data);
      setGames(gamesResponse.data);
    } catch (error) {
      console.error('Error fetching data:', error);
    }
  };

  const fetchMyGames = async (employeeId) => {
    try {
      const response = await participantAPI.getParticipantsByEmployee(employeeId);
      setMyGames(response.data);
    } catch (error) {
      console.error('Error fetching participant games:', error);
    }
  };

  const fetchAvailableGames = async () => {
    try {
      const response = await gameAPI.getUpcomingGames();
      setAvailableGames(response.data);
    } catch (error) {
      console.error('Error fetching available games:', error);
    }
  };

  const handleRegisterForGame = () => {
    if (!selectedEmployee) {
      alert('Please select a player first');
      return;
    }
    setShowGameSelectionModal(true);
  };

  const handleConfirmGameRegistration = async () => {
    if (!selectedGameForRegistration) {
      alert('Please select a game');
      return;
    }

    try {
      await participantAPI.registerParticipant({
        gameId: parseInt(selectedGameForRegistration),
        employeeId: selectedEmployee.id,
        teamId: selectedTeamForGame ? parseInt(selectedTeamForGame) : null
      });
      alert(`${selectedEmployee.name} successfully registered for the game!`);
      setShowGameSelectionModal(false);
      setSelectedGameForRegistration('');
      setSelectedTeamForGame('');
      fetchMyGames(selectedEmployee.id);
      fetchData();
    } catch (error) {
      alert(error.response?.data?.error || 'Registration failed. Player may already be registered.');
    }
  };

  const handleAddEmployee = async (e) => {
    e.preventDefault();
    try {
      await employeeAPI.createEmployee(newEmployee);
      alert('Player added successfully!');
      setNewEmployee({ name: '', email: '', department: '', phoneNumber: '' });
      setShowAddForm(false);
      fetchData();
    } catch (error) {
      alert('Error adding player');
    }
  };

  const handleInputChange = (e) => {
    setNewEmployee({
      ...newEmployee,
      [e.target.name]: e.target.value
    });
  };

  return (
    <div className="employee-registration-container fade-in">
      <div className="page-header">
        <FaUsers className="page-icon" />
        <h1>Player Management</h1>
      </div>

      <div className="registration-layout">
        <div className="left-panel">
          <div className="panel-header">
            <h2>Player Directory</h2>
            <button 
              className="add-employee-btn"
              onClick={() => setShowAddForm(!showAddForm)}
            >
              <FaUserPlus /> Add New Player
            </button>
          </div>

          {showAddForm && (
            <form className="employee-form" onSubmit={handleAddEmployee}>
              <h3>New Player Details</h3>
              <input
                type="text"
                name="name"
                placeholder="Full Name"
                value={newEmployee.name}
                onChange={handleInputChange}
                required
              />
              <input
                type="email"
                name="email"
                placeholder="Email Address"
                value={newEmployee.email}
                onChange={handleInputChange}
                required
              />
              <input
                type="text"
                name="department"
                placeholder="Department"
                value={newEmployee.department}
                onChange={handleInputChange}
                required
              />
              <input
                type="tel"
                name="phoneNumber"
                placeholder="Phone Number"
                value={newEmployee.phoneNumber}
                onChange={handleInputChange}
              />
              <div className="form-actions">
                <button type="submit" className="btn-primary">
                  <FaCheckCircle /> Add Player
                </button>
                <button 
                  type="button" 
                  className="btn-secondary"
                  onClick={() => setShowAddForm(false)}
                >
                  Cancel
                </button>
              </div>
            </form>
          )}

          <div className="employee-list">
            {employees.map(employee => (
              <div 
                key={employee.id} 
                className={`employee-card ${selectedEmployee?.id === employee.id ? 'selected' : ''}`}
                onClick={() => setSelectedEmployee(employee)}
              >
                <div className="employee-avatar">
                  {employee.name.charAt(0).toUpperCase()}
                </div>
                <div className="employee-info">
                  <h3>{employee.name}</h3>
                  <p>{employee.department}</p>
                  <p className="employee-email">{employee.email}</p>
                </div>
              </div>
            ))}
          </div>
        </div>

        <div className="right-panel">
          {selectedEmployee ? (
            <>
              <div className="selected-employee-details">
                <div className="selected-avatar">
                  {selectedEmployee.name.charAt(0).toUpperCase()}
                </div>
                <h2>{selectedEmployee.name}</h2>
                <p>{selectedEmployee.department}</p>
                <p>{selectedEmployee.email}</p>
                {selectedEmployee.phoneNumber && <p>📱 {selectedEmployee.phoneNumber}</p>}
              </div>

              <div className="my-games-section">
                <div className="games-header">
                  <h3>Registered Games</h3>
                  <button 
                    className="register-game-btn"
                    onClick={handleRegisterForGame}
                  >
                    <FaUserPlus /> Register for Game
                  </button>
                </div>
                {myGames.length === 0 ? (
                  <p className="no-games-text">No games registered yet</p>
                ) : (
                  <div className="my-games-list">
                    {myGames.map(participant => {
                      const game = games.find(g => g.id === participant.gameId);
                      return (
                        <div key={participant.id} className="my-game-card">
                          <h4>Game #{participant.gameId}</h4>
                          {participant.teamName && (
                            <p>Team: {participant.teamName}</p>
                          )}
                        </div>
                      );
                    })}
                  </div>
                )}
              </div>
            </>
          ) : (
            <div className="no-selection">
              <FaUsers className="no-selection-icon" />
              <p>Select a player to view details</p>
            </div>
          )}
        </div>
      </div>

      {showGameSelectionModal && (
        <div className="modal-overlay" onClick={() => setShowGameSelectionModal(false)}>
          <div className="modal-content game-selection-modal" onClick={(e) => e.stopPropagation()}>
            <h2>Register {selectedEmployee?.name} for a Game</h2>
            
            <div className="form-group">
              <label>Select Game:</label>
              <select 
                value={selectedGameForRegistration} 
                onChange={(e) => {
                  setSelectedGameForRegistration(e.target.value);
                  setSelectedTeamForGame('');
                }}
                className="form-select"
              >
                <option value="">Choose a game</option>
                {availableGames.map(game => (
                  <option key={game.id} value={game.id}>
                    {game.name} - {game.gameType} ({new Date(game.scheduledTime).toLocaleDateString()})
                  </option>
                ))}
              </select>
            </div>

            {selectedGameForRegistration && (
              <div className="form-group">
                <label>Select Team (Optional):</label>
                <select 
                  value={selectedTeamForGame} 
                  onChange={(e) => setSelectedTeamForGame(e.target.value)}
                  className="form-select"
                >
                  <option value="">No team preference</option>
                  {availableGames.find(g => g.id === parseInt(selectedGameForRegistration))?.team1 && (
                    <option value={availableGames.find(g => g.id === parseInt(selectedGameForRegistration)).team1.id}>
                      {availableGames.find(g => g.id === parseInt(selectedGameForRegistration)).team1.name}
                    </option>
                  )}
                  {availableGames.find(g => g.id === parseInt(selectedGameForRegistration))?.team2 && (
                    <option value={availableGames.find(g => g.id === parseInt(selectedGameForRegistration)).team2.id}>
                      {availableGames.find(g => g.id === parseInt(selectedGameForRegistration)).team2.name}
                    </option>
                  )}
                </select>
              </div>
            )}

            {selectedGameForRegistration && (
              <div className="game-preview">
                {(() => {
                  const game = availableGames.find(g => g.id === parseInt(selectedGameForRegistration));
                  return game ? (
                    <div className="preview-card">
                      <h4>{game.name}</h4>
                      <div className="preview-details">
                        <p><strong>Type:</strong> {game.gameType}</p>
                        <p><strong>Date:</strong> {new Date(game.scheduledTime).toLocaleString()}</p>
                        <p><strong>Venue:</strong> {game.venue}</p>
                        <div className="preview-teams">
                          <span>{game.team1?.name || 'Team 1'}</span>
                          <span> vs </span>
                          <span>{game.team2?.name || 'Team 2'}</span>
                        </div>
                      </div>
                    </div>
                  ) : null;
                })()}
              </div>
            )}

            <div className="modal-actions">
              <button className="btn-primary" onClick={handleConfirmGameRegistration}>
                Confirm Registration
              </button>
              <button className="btn-secondary" onClick={() => {
                setShowGameSelectionModal(false);
                setSelectedGameForRegistration('');
                setSelectedTeamForGame('');
              }}>
                Cancel
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default EmployeeRegistration;
