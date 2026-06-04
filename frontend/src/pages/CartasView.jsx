import { useState, useEffect } from 'react';
import { getCartas, deleteCarta, getJugadores, createCarta } from '../api';
import FutCard from '../components/FutCard';
import './CartasView.css';

const VERSIONS = ['Gold Rare', 'TOTY', 'TOTS', 'Future Stars', 'Icon'];

export default function CartasView() {
    const [cartas, setCartas] = useState([]);
    const [jugadores, setJugadores] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);
    const [filter, setFilter] = useState('all');
    const [form, setForm] = useState({
        jugadorId: '', version: 'Gold Rare', rating: 80,
        pac: 70, sho: 70, pas: 70, dri: 70, def: 50, phy: 60
    });

    useEffect(() => { loadData(); }, []);

    async function loadData() {
        try {
            const [c, j] = await Promise.all([getCartas(), getJugadores()]);
            setCartas(c);
            setJugadores(j);
        } catch (err) {
            console.error(err);
        } finally { setLoading(false); }
    }

    async function handleCreate(e) {
        e.preventDefault();
        try {
            await createCarta({
                ...form,
                jugadorId: Number(form.jugadorId),
                rating: Number(form.rating),
                pac: Number(form.pac), sho: Number(form.sho), pas: Number(form.pas),
                dri: Number(form.dri), def: Number(form.def), phy: Number(form.phy),
            });
            setShowForm(false);
            setForm({ jugadorId: '', version: 'Gold Rare', rating: 80, pac: 70, sho: 70, pas: 70, dri: 70, def: 50, phy: 60 });
            loadData();
        } catch (err) { alert('Error al crear carta: ' + err.message); }
    }

    async function handleDelete(id) {
        if (!confirm('¿Eliminar esta carta?')) return;
        try { await deleteCarta(id); loadData(); } catch (err) { alert('Error: ' + err.message); }
    }

    const filtered = filter === 'all' ? cartas : cartas.filter(c => c.version === filter);

    if (loading) return <div className="page-container"><div className="loading-spinner">Cargando cartas...</div></div>;

    return (
        <div className="page-container fade-in">
            <div className="page-header">
                <h1>Cartas FUT</h1>
                <p>Colección de {cartas.length} cartas</p>
            </div>

            <div className="cartas-toolbar">
                <div className="filter-chips">
                    <button className={`chip ${filter === 'all' ? 'active' : ''}`} onClick={() => setFilter('all')}>Todas</button>
                    {VERSIONS.map(v => (
                        <button key={v} className={`chip ${filter === v ? 'active' : ''}`} onClick={() => setFilter(v)}>{v}</button>
                    ))}
                </div>
                <button className="btn btn-primary" onClick={() => setShowForm(!showForm)}>
                    {showForm ? '✕ Cerrar' : '+ Nueva Carta'}
                </button>
            </div>

            {showForm && (
                <div className="glass-panel form-panel fade-in">
                    <h3>Crear Nueva Carta</h3>
                    <form onSubmit={handleCreate} className="carta-form">
                        <div className="form-row">
                            <div className="form-group">
                                <label>Jugador</label>
                                <select className="input-field" value={form.jugadorId} onChange={e => setForm({ ...form, jugadorId: e.target.value })} required>
                                    <option value="">Seleccionar jugador...</option>
                                    {jugadores.map(j => <option key={j.id} value={j.id}>{j.nombre} ({j.equipoNombre})</option>)}
                                </select>
                            </div>
                            <div className="form-group">
                                <label>Versión</label>
                                <select className="input-field" value={form.version} onChange={e => setForm({ ...form, version: e.target.value })}>
                                    {VERSIONS.map(v => <option key={v} value={v}>{v}</option>)}
                                </select>
                            </div>
                            <div className="form-group">
                                <label>Rating</label>
                                <input type="number" className="input-field" min="1" max="99" value={form.rating} onChange={e => setForm({ ...form, rating: e.target.value })} required />
                            </div>
                        </div>
                        <div className="form-row stats-row">
                            {['pac', 'sho', 'pas', 'dri', 'def', 'phy'].map(s => (
                                <div className="form-group" key={s}>
                                    <label>{s.toUpperCase()}</label>
                                    <input type="number" className="input-field" min="1" max="99" value={form[s]} onChange={e => setForm({ ...form, [s]: e.target.value })} required />
                                </div>
                            ))}
                        </div>
                        <button type="submit" className="btn btn-primary">Crear Carta</button>
                    </form>
                </div>
            )}

            <div className="cartas-grid">
                {filtered.map(c => <FutCard key={c.id} carta={c} onDelete={handleDelete} />)}
                {filtered.length === 0 && <p className="empty-msg">No hay cartas{filter !== 'all' ? ` de tipo "${filter}"` : ''}.</p>}
            </div>
        </div>
    );
}
