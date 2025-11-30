import React, { useState } from 'react';
import { gameAPI, participantAPI } from '../services/api';
import { FaRandom, FaDice } from 'react-icons/fa';
import './RandomPicker.css';

const RandomPicker = () => {
  const [randomGame, setRandomGame] = useState(null);
  const [loading, setLoading] = useState(false);
  const [spinning, setSpinning] = useState(false);

  const pickRandomGame = async () => {
    setLoading(true);
    setSpinning(true);
    
    // Add a delay for animation effect
    setTimeout(async () => {
      try {
        const response = await gameAPI.getRandomGame();
        setRandomGame(response.data);
      } catch (error) {
        alert('No upcoming games available for random selection');
      } finally {
        setLoading(false);
        setSpinning(false);
      }
    }, 1500);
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

  return (
    <div className="random-picker-container fade-in">
      <div className="page-header">
        <FaRandom className="page-icon" />
        <h1>Random Game Picker</h1>
        <p className="subtitle">Let fate decide your next game to watch!</p>
      </div>

      <div className="picker-section">
        <button 
          className={`pick-button ${spinning ? 'spinning' : ''}`}
          onClick={pickRandomGame}
          disabled={loading}
        >
          <FaDice className="dice-icon" />
          {loading ? 'Picking...' : 'Pick Random Game'}
        </button>

        {randomGame && !spinning && (
          <div className="selected-game-card card-hover">
            <div className="game-type-badge-large">{randomGame.gameType}</div>
            <h2 className="game-name-large">{randomGame.name}</h2>
            
            <div className="game-details">
              <div className="detail-item">
                <span className="detail-label">📅 Date:</span>
                <span className="detail-value">{formatDate(randomGame.scheduledTime)}</span>
              </div>
              
              <div className="detail-item">
                <span className="detail-label">📍 Venue:</span>
                <span className="detail-value">{randomGame.venue}</span>
              </div>
            </div>

            <div className="teams-showcase">
              <div className="showcase-team">
                <div className="showcase-logo">{randomGame.team1?.logo || '🏆'}</div>
                <h3>{randomGame.team1?.name || 'Team 1'}</h3>
                {randomGame.team1?.description && (
                  <p className="team-desc">{randomGame.team1.description}</p>
                )}
              </div>

              <div className="showcase-vs">VS</div>

              <div className="showcase-team">
                <div className="showcase-logo">{randomGame.team2?.logo || '🏆'}</div>
                <h3>{randomGame.team2?.name || 'Team 2'}</h3>
                {randomGame.team2?.description && (
                  <p className="team-desc">{randomGame.team2.description}</p>
                )}
              </div>
            </div>

            {randomGame.description && (
              <div className="game-description-box">
                <h4>About this game:</h4>
                <p>{randomGame.description}</p>
              </div>
            )}

            <div className="game-stats">
              <div className="stat-item">
                <span className="stat-value">{randomGame.participantCount || 0}</span>
                <span className="stat-label">Participants</span>
              </div>
              <div className="stat-item">
                <span className="stat-value">{randomGame.gameType}</span>
                <span className="stat-label">Sport Type</span>
              </div>
            </div>

            <button 
              className="pick-again-button"
              onClick={pickRandomGame}
            >
              <FaRandom /> Pick Another Game
            </button>
          </div>
        )}

        {!randomGame && !loading && (
          <div className="empty-state">
            <FaDice className="empty-icon" />
            <p>Click the button above to randomly select an upcoming game!</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default RandomPicker;
