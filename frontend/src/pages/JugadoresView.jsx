import { useState, useEffect } from 'react';
import { getJugadores, createJugador, deleteJugador, getEquipos } from '../api';
import './JugadoresView.css';

export default function JugadoresView() {
    const [jugadores, setJugadores] = useState([]);
    const [equipos, setEquipos] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);
    const [form, setForm] = useState({ nombre: '', posicion: '', nacionalidad: '', equipoId: '' });
    const [search, setSearch] = useState('');

    useEffect(() => { loadData(); }, []);

    async function loadData() {
        try {
            const [j, e] = await Promise.all([getJugadores(), getEquipos()]);
            setJugadores(j);
            setEquipos(e);
        } catch (err) { console.error(err); } finally { setLoading(false); }
    }

    async function handleCreate(e) {
        e.preventDefault();
        try {
            await createJugador({ ...form, equipoId: Number(form.equipoId) });
            setShowForm(false);
            setForm({ nombre: '', posicion: '', nacionalidad: '', equipoId: '' });
            loadData();
        } catch (err) { alert('Error: ' + err.message); }
    }

    async function handleDelete(id) {
        if (!confirm('¿Eliminar este jugador?')) return;
        try { await deleteJugador(id); loadData(); } catch (err) { alert('Error: ' + err.message); }
    }

    const filtered = jugadores.filter(j =>
        j.nombre.toLowerCase().includes(search.toLowerCase()) ||
        j.posicion.toLowerCase().includes(search.toLowerCase()) ||
        j.equipoNombre.toLowerCase().includes(search.toLowerCase())
    );

    if (loading) return <div className="page-container"><div className="loading-spinner">Cargando jugadores...</div></div>;

    return (
        <div className="page-container fade-in">
            <div className="page-header">
                <h1>Jugadores</h1>
                <p>{jugadores.length} jugadores registrados</p>
            </div>

            <div className="jugadores-toolbar">
                <input
                    type="text"
                    className="input-field search-input"
                    placeholder="🔍 Buscar por nombre, posición o equipo..."
                    value={search}
                    onChange={e => setSearch(e.target.value)}
                />
                <button className="btn btn-primary" onClick={() => setShowForm(!showForm)}>
                    {showForm ? '✕ Cerrar' : '+ Nuevo Jugador'}
                </button>
            </div>

            {showForm && (
                <div className="glass-panel form-panel fade-in">
                    <h3>Registrar Nuevo Jugador</h3>
                    <form onSubmit={handleCreate} className="jugador-form">
                        <div className="form-row">
                            <div className="form-group">
                                <label>Nombre</label>
                                <input type="text" className="input-field" value={form.nombre} onChange={e => setForm({ ...form, nombre: e.target.value })} placeholder="Ej: Lionel Messi" required />
                            </div>
                            <div className="form-group">
                                <label>Posición</label>
                                <select className="input-field" value={form.posicion} onChange={e => setForm({ ...form, posicion: e.target.value })} required>
                                    <option value="">Seleccionar...</option>
                                    {['PO', 'DFC', 'LD', 'LI', 'MCD', 'MC', 'MCO', 'ED', 'EI', 'SD', 'DC'].map(p =>
                                        <option key={p} value={p}>{p}</option>
                                    )}
                                </select>
                            </div>
                            <div className="form-group">
                                <label>Nacionalidad</label>
                                <input type="text" className="input-field" value={form.nacionalidad} onChange={e => setForm({ ...form, nacionalidad: e.target.value })} placeholder="Ej: Argentina" required />
                            </div>
                            <div className="form-group">
                                <label>Equipo</label>
                                <select className="input-field" value={form.equipoId} onChange={e => setForm({ ...form, equipoId: e.target.value })} required>
                                    <option value="">Seleccionar equipo...</option>
                                    {equipos.map(eq => <option key={eq.id} value={eq.id}>{eq.nombre}</option>)}
                                </select>
                            </div>
                        </div>
                        <button type="submit" className="btn btn-primary">Crear Jugador</button>
                    </form>
                </div>
            )}

            <div className="jugadores-table-wrapper glass-panel">
                <table className="jugadores-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nombre</th>
                            <th>Posición</th>
                            <th>Nacionalidad</th>
                            <th>Equipo</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        {filtered.map(j => (
                            <tr key={j.id}>
                                <td className="id-cell">{j.id}</td>
                                <td className="name-cell">{j.nombre}</td>
                                <td><span className="pos-badge">{j.posicion}</span></td>
                                <td>{j.nacionalidad}</td>
                                <td>{j.equipoNombre}</td>
                                <td>
                                    <button className="btn btn-danger btn-sm" onClick={() => handleDelete(j.id)}>Eliminar</button>
                                </td>
                            </tr>
                        ))}
                        {filtered.length === 0 && (
                            <tr><td colSpan="6" className="empty-msg">No se encontraron jugadores.</td></tr>
                        )}
                    </tbody>
                </table>
            </div>
        </div>
    );
}
