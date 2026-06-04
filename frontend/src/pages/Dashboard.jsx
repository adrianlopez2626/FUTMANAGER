import { useState, useEffect } from 'react';
import { getCartas, getJugadores, getEquipos } from '../api';
import './Dashboard.css';

export default function Dashboard({ onNavigate }) {
    const [stats, setStats] = useState({ cartas: 0, jugadores: 0, equipos: 0 });
    const [topCartas, setTopCartas] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        async function load() {
            try {
                const [cartas, jugadores, equipos] = await Promise.all([
                    getCartas(), getJugadores(), getEquipos()
                ]);
                setStats({ cartas: cartas.length, jugadores: jugadores.length, equipos: equipos.length });
                setTopCartas(cartas.sort((a, b) => b.rating - a.rating).slice(0, 5));
            } catch (err) {
                console.error('Dashboard load error:', err);
            } finally {
                setLoading(false);
            }
        }
        load();
    }, []);

    if (loading) return <div className="page-container"><div className="loading-spinner">Cargando...</div></div>;

    return (
        <div className="page-container fade-in">
            <div className="page-header">
                <h1>Dashboard</h1>
                <p>Vista general de tu gestor FUT</p>
            </div>

            <div className="stats-grid">
                <div className="stat-card" onClick={() => onNavigate('cartas')}>
                    <div className="stat-card-icon">🃏</div>
                    <div className="stat-card-info">
                        <div className="stat-card-number">{stats.cartas}</div>
                        <div className="stat-card-label">Cartas FUT</div>
                    </div>
                </div>
                <div className="stat-card" onClick={() => onNavigate('jugadores')}>
                    <div className="stat-card-icon">⚽</div>
                    <div className="stat-card-info">
                        <div className="stat-card-number">{stats.jugadores}</div>
                        <div className="stat-card-label">Jugadores</div>
                    </div>
                </div>
                <div className="stat-card" onClick={() => onNavigate('equipos')}>
                    <div className="stat-card-icon">🏟️</div>
                    <div className="stat-card-info">
                        <div className="stat-card-number">{stats.equipos}</div>
                        <div className="stat-card-label">Equipos</div>
                    </div>
                </div>
                <div className="stat-card" onClick={() => onNavigate('tests')}>
                    <div className="stat-card-icon">🧪</div>
                    <div className="stat-card-info">
                        <div className="stat-card-number">JUnit</div>
                        <div className="stat-card-label">Panel Tests</div>
                    </div>
                </div>
            </div>

            {topCartas.length > 0 && (
                <div className="top-section">
                    <h2 className="section-title">🏆 Top 5 Cartas por Rating</h2>
                    <div className="top-table-wrapper glass-panel">
                        <table className="top-table">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>Jugador</th>
                                    <th>Versión</th>
                                    <th>Equipo</th>
                                    <th>Rating</th>
                                </tr>
                            </thead>
                            <tbody>
                                {topCartas.map((c, i) => (
                                    <tr key={c.id}>
                                        <td className="rank">{i + 1}</td>
                                        <td className="player-name">{c.jugadorNombre}</td>
                                        <td><span className={`version-tag version-${c.version?.replace(/\s/g, '-').toLowerCase()}`}>{c.version}</span></td>
                                        <td>{c.equipoNombre}</td>
                                        <td className="rating-cell">{c.rating}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                </div>
            )}
        </div>
    );
}
