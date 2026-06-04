import { useState } from 'react';
import './Navbar.css';

const NAV_ITEMS = [
    { id: 'dashboard', label: 'Dashboard', icon: '📊' },
    { id: 'cartas', label: 'Cartas FUT', icon: '🃏' },
    { id: 'jugadores', label: 'Jugadores', icon: '⚽' },
    { id: 'equipos', label: 'Equipos', icon: '🏟️' },
    { id: 'tests', label: 'Tests', icon: '🧪' },
];

export default function Navbar({ currentPage, onNavigate }) {
    const [mobileOpen, setMobileOpen] = useState(false);

    return (
        <nav className="navbar">
            <div className="navbar-inner">
                <div className="navbar-brand" onClick={() => onNavigate('dashboard')}>
                    <span className="brand-icon">⚽</span>
                    <span className="brand-text">FutManager</span>
                </div>

                <button className="mobile-toggle" onClick={() => setMobileOpen(!mobileOpen)}>
                    {mobileOpen ? '✕' : '☰'}
                </button>

                <ul className={`navbar-links ${mobileOpen ? 'open' : ''}`}>
                    {NAV_ITEMS.map(item => (
                        <li key={item.id}>
                            <button
                                className={`nav-link ${currentPage === item.id ? 'active' : ''}`}
                                onClick={() => { onNavigate(item.id); setMobileOpen(false); }}
                            >
                                <span className="nav-icon">{item.icon}</span>
                                {item.label}
                            </button>
                        </li>
                    ))}
                </ul>
            </div>
        </nav>
    );
}
