import React, { useState, useEffect } from 'react';
import { gameAPI } from '../services/api';
import { FaHistory, FaTrophy, FaMedal } from 'react-icons/fa';
import './GameCard.css';

const HistoricalGames = () => {
  const [games, setGames] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchHistoricalGames();
  }, []);

  const fetchHistoricalGames = async () => {
    try {
      const response = await gameAPI.getHistoricalGames();
      setGames(response.data);
      setLoading(false);
    } catch (error) {
      console.error('Error fetching historical games:', error);
      setLoading(false);
    }
  };

  const getWinner = (game) => {
    if (game.team1Score > game.team2Score) {
      return { team: game.team1, score: game.team1Score };
    } else if (game.team2Score > game.team1Score) {
      return { team: game.team2, score: game.team2Score };
    }
    return null;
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

  if (loading) {
    return <div className="loading">Loading historical games...</div>;
  }

  return (
    <div className="games-container fade-in">
      <div className="page-header">
        <FaHistory className="page-icon" />
        <h1>Historical Games</h1>
      </div>

      {games.length === 0 ? (
        <div className="no-games">
          <p>No completed games yet.</p>
        </div>
      ) : (
        <div className="games-grid">
          {games.map((game) => {
            const winner = getWinner(game);
            return (
              <div key={game.id} className="game-card card-hover completed-card">
                <div className="game-type-badge">{game.gameType}</div>
                <div className="completed-badge">✓ COMPLETED</div>
                
                <h2 className="game-name">{game.name}</h2>
                
                <div className="game-date">
                  📅 {formatDate(game.scheduledTime)}
                </div>

                <div className="game-venue">
                  📍 {game.venue}
                </div>

                <div className="teams-container">
                  <div className={`team ${winner?.team?.id === game.team1?.id ? 'winner' : ''}`}>
                    <div className="team-logo">{game.team1?.logo || '🏆'}</div>
                    <div className="team-info">
                      <h3>
                        {game.team1?.name || 'Team 1'}
                        {winner?.team?.id === game.team1?.id && <FaTrophy className="winner-icon" />}
                      </h3>
                      <div className="score">{game.team1Score || 0}</div>
                    </div>
                  </div>

                  <div className="vs-divider">VS</div>

                  <div className={`team ${winner?.team?.id === game.team2?.id ? 'winner' : ''}`}>
                    <div className="team-logo">{game.team2?.logo || '🏆'}</div>
                    <div className="team-info">
                      <h3>
                        {game.team2?.name || 'Team 2'}
                        {winner?.team?.id === game.team2?.id && <FaTrophy className="winner-icon" />}
                      </h3>
                      <div className="score">{game.team2Score || 0}</div>
                    </div>
                  </div>
                </div>

                {winner ? (
                  <div className="winner-announcement">
                    <FaMedal /> Winner: {winner.team.name}
                  </div>
                ) : (
                  <div className="draw-announcement">
                    Game ended in a draw
                  </div>
                )}

                {game.description && (
                  <p className="game-description">{game.description}</p>
                )}
              </div>
            );
          })}
        </div>
      )}
    </div>
  );
};

export default HistoricalGames;
