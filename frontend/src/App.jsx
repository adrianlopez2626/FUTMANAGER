import { useState } from 'react';
import Navbar from './components/Navbar';
import Dashboard from './pages/Dashboard';
import CartasView from './pages/CartasView';
import JugadoresView from './pages/JugadoresView';
import EquiposView from './pages/EquiposView';
import TestPanel from './pages/TestPanel';
import './App.css';

export default function App() {
  const [page, setPage] = useState('dashboard');

  const renderPage = () => {
    switch (page) {
      case 'dashboard': return <Dashboard onNavigate={setPage} />;
      case 'cartas': return <CartasView />;
      case 'jugadores': return <JugadoresView />;
      case 'equipos': return <EquiposView />;
      case 'tests': return <TestPanel />;
      default: return <Dashboard onNavigate={setPage} />;
    }
  };

  return (
    <>
      <Navbar currentPage={page} onNavigate={setPage} />
      <main className="main-content">
        {renderPage()}
      </main>
      <footer className="app-footer">
        <span>FutManager © 2026 — Proyecto Didáctico Full Stack</span>
      </footer>
    </>
  );
}
