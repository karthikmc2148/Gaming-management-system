import React, { useState, useEffect } from 'react';
import { gameAPI } from '../services/api';
import { FaFire, FaTrophy } from 'react-icons/fa';
import './GameCard.css';

const LiveGames = () => {
  const [games, setGames] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchLiveGames();
    const interval = setInterval(fetchLiveGames, 5000); // Refresh every 5 seconds
    return () => clearInterval(interval);
  }, []);

  const fetchLiveGames = async () => {
    try {
      const response = await gameAPI.getLiveGames();
      setGames(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching live games:', error);
      setLoading(false);
    }
  };

  if (loading) {
    return <div className="loading">Loading live games...</div>;
  }

  return (
    <div className="games-container fade-in">
      <div className="page-header">
        <FaFire className="page-icon live-indicator" />
        <h1>Live Games</h1>
        <span className="live-badge">● LIVE</span>
      </div>

      {games.length === 0 ? (
        <div className="no-games">
          <p>No live games at the moment. Check back soon!</p>
        </div>
      ) : (
        <div className="games-grid">
          {games.map((game) => (
            <div key={game.id} className="game-card card-hover live-card">
              <div className="live-indicator-badge">● LIVE</div>
              <div className="game-type-badge">{game.gameType}</div>
              
              <h2 className="game-name">{game.name}</h2>
              
              <div className="game-venue">
                <span>📍 {game.venue}</span>
              </div>

              <div className="teams-container">
                <div className="team">
                  <div className="team-logo">{game.team1?.logo || '🏆'}</div>
                  <div className="team-info">
                    <h3>{game.team1?.name || 'Team 1'}</h3>
                    <div className="score">{game.team1Score || 0}</div>
                  </div>
                </div>

                <div className="vs-divider">VS</div>

                <div className="team">
                  <div className="team-logo">{game.team2?.logo || '🏆'}</div>
                  <div className="team-info">
                    <h3>{game.team2?.name || 'Team 2'}</h3>
                    <div className="score">{game.team2Score || 0}</div>
                  </div>
                </div>
              </div>

              {game.description && (
                <p className="game-description">{game.description}</p>
              )}

              <div className="game-footer">
                <span className="participants">
                  👥 {game.participantCount || 0} watching
                </span>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default LiveGames;
